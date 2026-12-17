package com.example.data.repository

import android.content.Context
import com.example.data.local.BookmarkDao
import com.example.data.local.BookmarkEntity
import com.example.data.local.CachedSurahDao
import com.example.data.local.CachedSurahEntity
import com.example.data.local.QuranDatabase
import com.example.data.local.ReadingProgressDao
import com.example.data.local.ReadingProgressEntity
import com.example.data.local.TasbihDao
import com.example.data.local.TasbihSessionEntity
import com.example.data.model.Ayah
import com.example.data.model.AyahTafsir
import com.example.data.model.BookmarkItem
import com.example.data.model.QuranSearchResult
import com.example.data.model.Surah
import com.example.data.model.UserReadingProgress
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.sync.Semaphore
import kotlinx.coroutines.sync.withPermit
import kotlinx.coroutines.withContext
import okhttp3.ConnectionPool
import okhttp3.OkHttpClient
import okhttp3.Request
import org.json.JSONArray
import org.json.JSONObject
import java.net.URLEncoder
import java.util.concurrent.ConcurrentHashMap
import java.util.concurrent.TimeUnit
import java.util.concurrent.atomic.AtomicInteger

class QuranRepository(private val context: Context) {

    private val db = QuranDatabase.getDatabase(context)
    private val bookmarkDao: BookmarkDao = db.bookmarkDao()
    private val progressDao: ReadingProgressDao = db.readingProgressDao()
    private val tasbihDao: TasbihDao = db.tasbihDao()
    private val cachedSurahDao: CachedSurahDao = db.cachedSurahDao()

    private val okHttpClient = OkHttpClient.Builder()
        .connectTimeout(10, TimeUnit.SECONDS)
        .readTimeout(15, TimeUnit.SECONDS)
        .connectionPool(ConnectionPool(8, 5, TimeUnit.MINUTES))
        .build()

    // Thread-safe in-memory caches for instant zero-flicker access
    private val ayahMemoryCache = ConcurrentHashMap<String, List<Ayah>>()
    private val tafsirMemoryCache = ConcurrentHashMap<String, AyahTafsir>()

    fun getAllSurahs(): List<Surah> = QuranData.surahs

    fun getSurah(surahNumber: Int): Surah? = QuranData.surahs.find { it.number == surahNumber }

    val cachedSurahsCountFlow: Flow<Int> = cachedSurahDao.getCachedCount()

    fun getInstantCachedAyahs(
        surahNumber: Int,
        editionId: String = "en.sahih",
        reciterId: String = "ar.alafasy"
    ): List<Ayah>? {
        val cacheKey = "$surahNumber-$editionId-v2"
        val memKey = "$cacheKey-$reciterId"
        return ayahMemoryCache[memKey]
    }

    suspend fun getAyahsForSurah(
        surahNumber: Int,
        editionId: String = "en.sahih",
        reciterId: String = "ar.alafasy"
    ): List<Ayah> = withContext(Dispatchers.IO) {
        val cacheKey = "$surahNumber-$editionId-v2"
        val memKey = "$cacheKey-$reciterId"
        ayahMemoryCache[memKey]?.let { return@withContext it }

        // Check persistent Room offline cache first
        val dbCached = cachedSurahDao.getCachedSurah(cacheKey)
        if (dbCached != null) {
            val parsed = deserializeAyahs(dbCached.jsonPayload, surahNumber, reciterId)
            if (parsed.isNotEmpty()) {
                ayahMemoryCache[memKey] = parsed
                return@withContext parsed
            }
        }

        // Fetch from network API
        val networkAyahs = fetchSurahFromApi(surahNumber, editionId, reciterId)
        val result = if (networkAyahs.isNotEmpty()) {
            cachedSurahDao.insertCachedSurah(
                CachedSurahEntity(
                    cacheKey = cacheKey,
                    surahNumber = surahNumber,
                    jsonPayload = serializeAyahs(networkAyahs),
                    timestamp = System.currentTimeMillis()
                )
            )
            networkAyahs
        } else {
            QuranData.getBuiltinSurahAyahs(surahNumber).map { ayah ->
                ayah.copy(
                    audioUrl = HadithData.reciterAudioUrl(reciterId, ayah.globalNumber)
                )
            }
        }

        if (result.isNotEmpty()) {
            ayahMemoryCache[memKey] = result
        }
        result
    }

    suspend fun prefetchSurahs(
        surahNumbers: List<Int>,
        editionId: String,
        reciterId: String,
        onProgress: (completed: Int, total: Int) -> Unit = { _, _ -> }
    ): Int = withContext(Dispatchers.IO) {
        val total = surahNumbers.size
        if (total == 0) return@withContext 0
        val completedCount = AtomicInteger(0)
        val semaphore = Semaphore(6)

        coroutineScope {
            surahNumbers.map { sNum ->
                async {
                    semaphore.withPermit {
                        val cacheKey = "$sNum-$editionId-v2"
                        val existing = cachedSurahDao.getCachedSurah(cacheKey)
                        if (existing != null) {
                            val memKey = "$cacheKey-$reciterId"
                            if (!ayahMemoryCache.containsKey(memKey)) {
                                val parsed = deserializeAyahs(existing.jsonPayload, sNum, reciterId)
                                if (parsed.isNotEmpty()) ayahMemoryCache[memKey] = parsed
                            }
                            completedCount.incrementAndGet()
                        } else {
                            val fetched = fetchSurahFromApi(sNum, editionId, reciterId)
                            if (fetched.isNotEmpty()) {
                                cachedSurahDao.insertCachedSurah(
                                    CachedSurahEntity(
                                        cacheKey = cacheKey,
                                        surahNumber = sNum,
                                        jsonPayload = serializeAyahs(fetched),
                                        timestamp = System.currentTimeMillis()
                                    )
                                )
                                ayahMemoryCache["$cacheKey-$reciterId"] = fetched
                                completedCount.incrementAndGet()
                            } else {
                                0
                            }
                        }
                        onProgress(completedCount.get(), total)
                    }
                }
            }.awaitAll()
        }
        completedCount.get()
    }

    suspend fun warmAudioConnection(audioUrl: String) = withContext(Dispatchers.IO) {
        try {
            val request = Request.Builder()
                .url(audioUrl)
                .header("Range", "bytes=0-16383")
                .build()
            okHttpClient.newCall(request).execute().use { _ -> }
        } catch (_: Exception) {
        }
    }

    suspend fun clearAllCache() = withContext(Dispatchers.IO) {
        ayahMemoryCache.clear()
        tafsirMemoryCache.clear()
        cachedSurahDao.clearCache()
    }

    fun clearAyahCache() {
        ayahMemoryCache.clear()
    }

    suspend fun getAyahTafsir(surahNumber: Int, ayahNumber: Int): AyahTafsir = withContext(Dispatchers.IO) {
        val key = "${surahNumber}:${ayahNumber}"
        tafsirMemoryCache[key]?.let { return@withContext it }

        val networkTafsir = try {
            val url = "https://api.alquran.cloud/v1/ayah/$surahNumber:$ayahNumber/editions/en.jalalayn,ar.muyassar"
            val request = Request.Builder().url(url).build()
            okHttpClient.newCall(request).execute().use { response ->
                if (response.isSuccessful) {
                    val body = response.body?.string()
                    if (!body.isNullOrBlank()) {
                        val json = JSONObject(body)
                        val data = json.getJSONArray("data")
                        var enText = ""
                        var arText = ""
                        for (i in 0 until data.length()) {
                            val obj = data.getJSONObject(i)
                            val edition = obj.optJSONObject("edition")?.optString("identifier").orEmpty()
                            val text = obj.optString("text")
                            if (edition.startsWith("en")) enText = text
                            if (edition.startsWith("ar")) arText = text
                        }
                        if (enText.isNotEmpty() || arText.isNotEmpty()) {
                            AyahTafsir(
                                surahNumber = surahNumber,
                                ayahNumber = ayahNumber,
                                arabicTafsir = arText,
                                englishTafsir = enText,
                                sourceName = "Tafsir Al-Jalalayn & Al-Muyassar"
                            )
                        } else null
                    } else null
                } else null
            }
        } catch (e: Exception) {
            null
        }

        val resolved = networkTafsir ?: buildOfflineTafsirFallback(surahNumber, ayahNumber)
        tafsirMemoryCache[key] = resolved
        resolved
    }

    private fun buildOfflineTafsirFallback(surahNumber: Int, ayahNumber: Int): AyahTafsir {
        val surah = getSurah(surahNumber)
        val surahName = surah?.nameEnglish ?: "Surah $surahNumber"
        val meaning = surah?.englishTranslation ?: ""
        return AyahTafsir(
            surahNumber = surahNumber,
            ayahNumber = ayahNumber,
            arabicTafsir = "التفسير الميسر — سورة ${surah?.nameArabic ?: surahNumber} (الآية $ayahNumber): تتناول الآية الكريمة معاني التوحيد والهداية والرحمة والعمل الصالح.",
            englishTafsir = "Surah $surahName ($meaning), Ayah $ayahNumber — Revealed in ${surah?.revelationType ?: "Makkah"}. Reflect upon Allah's guidance, mercy, and call to mindfulness (Taqwa). Connect to the internet to load the full line-by-line Tafsir Al-Jalalayn commentary.",
            sourceName = "Offline Summary Commentary"
        )
    }

    suspend fun searchQuranVerses(
        query: String,
        editionId: String = "en.sahih"
    ): List<QuranSearchResult> = withContext(Dispatchers.IO) {
        val trimmed = query.trim()
        if (trimmed.length < 2) return@withContext emptyList()

        val results = mutableListOf<QuranSearchResult>()

        // 1. Try online global verse keyword search across all 6,236 ayahs in active edition
        try {
            val encoded = URLEncoder.encode(trimmed, "UTF-8")
            val activeEdition = editionId.ifBlank { "en.sahih" }
            val url = "https://api.alquran.cloud/v1/search/$encoded/all/$activeEdition"
            val request = Request.Builder().url(url).build()
            okHttpClient.newCall(request).execute().use { response ->
                if (response.isSuccessful) {
                    val body = response.body?.string()
                    if (!body.isNullOrBlank()) {
                        val json = JSONObject(body)
                        val data = json.optJSONObject("data")
                        val matches = data?.optJSONArray("matches")
                        if (matches != null) {
                            val limit = minOf(matches.length(), 30)
                            for (i in 0 until limit) {
                                val item = matches.getJSONObject(i)
                                val surahObj = item.optJSONObject("surah")
                                val surahNum = surahObj?.optInt("number") ?: 1
                                val surahName = surahObj?.optString("englishName") ?: "Surah $surahNum"
                                val ayahNum = item.optInt("numberInSurah", 1)
                                val text = item.optString("text", "")
                                results.add(
                                    QuranSearchResult(
                                        surahNumber = surahNum,
                                        surahName = surahName,
                                        ayahNumber = ayahNum,
                                        arabicText = "",
                                        translationText = text
                                    )
                                )
                            }
                        }
                    }
                }
            }
        } catch (_: Exception) {
            // Fall through to local search
        }

        // 2. Always include/merge offline built-in surah ayahs if offline or empty
        if (results.isEmpty()) {
            for (surah in QuranData.surahs) {
                val ayahs = QuranData.getBuiltinSurahAyahs(surah.number)
                for (ayah in ayahs) {
                    if (ayah.textEnglish.contains(trimmed, ignoreCase = true) ||
                        ayah.textArabic.contains(trimmed) ||
                        ayah.transliteration.contains(trimmed, ignoreCase = true)
                    ) {
                        results.add(
                            QuranSearchResult(
                                surahNumber = surah.number,
                                surahName = surah.nameEnglish,
                                ayahNumber = ayah.numberInSurah,
                                arabicText = ayah.textArabic,
                                translationText = ayah.textEnglish
                            )
                        )
                    }
                }
            }
        }
        results.distinctBy { "${it.surahNumber}:${it.ayahNumber}" }
    }

    private fun serializeAyahs(ayahs: List<Ayah>): String {
        val array = JSONArray()
        ayahs.forEach { ayah ->
            array.put(JSONObject().apply {
                put("n", ayah.numberInSurah)
                put("s", ayah.surahNumber)
                put("g", ayah.globalNumber)
                put("ar", ayah.textArabic)
                put("en", ayah.textEnglish)
                put("tr", ayah.transliteration)
            })
        }
        return array.toString()
    }

    private fun deserializeAyahs(payload: String, surahNumber: Int, reciterId: String): List<Ayah> {
        return try {
            val array = JSONArray(payload)
            (0 until array.length()).map { i ->
                val obj = array.getJSONObject(i)
                val numInSurah = obj.getInt("n")
                val resolvedSurahNum = obj.optInt("s", surahNumber)
                val globalNum = obj.getInt("g")
                val cleanedArabic = QuranData.stripLeadingBismillah(
                    surahNumber = resolvedSurahNum,
                    ayahInSurah = numInSurah,
                    arabicText = obj.getString("ar")
                )
                Ayah(
                    numberInSurah = numInSurah,
                    surahNumber = resolvedSurahNum,
                    globalNumber = globalNum,
                    textArabic = cleanedArabic,
                    textEnglish = obj.getString("en"),
                    transliteration = obj.optString("tr", ""),
                    audioUrl = HadithData.reciterAudioUrl(reciterId, globalNum)
                )
            }
        } catch (e: Exception) {
            emptyList()
        }
    }

    private fun fetchSurahFromApi(
        surahNumber: Int,
        editionId: String,
        reciterId: String
    ): List<Ayah> {
        val withTranslit = fetchEditionsArray(surahNumber, "quran-uthmani,$editionId,en.transliteration")
        val dataArray = withTranslit ?: fetchEditionsArray(surahNumber, "quran-uthmani,$editionId")
        if (dataArray == null || dataArray.length() < 2) return emptyList()

        return try {
            val arabicData = dataArray.getJSONObject(0)
            val translationData = dataArray.getJSONObject(1)
            val translitData = if (dataArray.length() >= 3) dataArray.getJSONObject(2) else null

            val arabicAyahs = arabicData.getJSONArray("ayahs")
            val translationAyahs = translationData.getJSONArray("ayahs")
            val translitAyahs = translitData?.optJSONArray("ayahs")

            val list = mutableListOf<Ayah>()
            for (i in 0 until arabicAyahs.length()) {
                val arObj = arabicAyahs.getJSONObject(i)
                val trObj = translationAyahs.optJSONObject(i)
                val tlObj = translitAyahs?.optJSONObject(i)

                val numInSurah = arObj.getInt("numberInSurah")
                val globalNum = arObj.getInt("number")
                val arText = QuranData.stripLeadingBismillah(
                    surahNumber = surahNumber,
                    ayahInSurah = numInSurah,
                    arabicText = arObj.getString("text")
                )
                val trText = trObj?.optString("text", "").orEmpty()
                val translitText = tlObj?.optString("text", "").orEmpty()
                val audioUrl = HadithData.reciterAudioUrl(reciterId, globalNum)

                list.add(
                    Ayah(
                        numberInSurah = numInSurah,
                        surahNumber = surahNumber,
                        globalNumber = globalNum,
                        textArabic = arText,
                        textEnglish = trText,
                        transliteration = translitText,
                        audioUrl = audioUrl
                    )
                )
            }
            list
        } catch (e: Exception) {
            emptyList()
        }
    }

    private fun fetchEditionsArray(surahNumber: Int, editionsCsv: String): JSONArray? {
        return try {
            val url = "https://api.alquran.cloud/v1/surah/$surahNumber/editions/$editionsCsv"
            val request = Request.Builder().url(url).build()
            okHttpClient.newCall(request).execute().use { response ->
                if (!response.isSuccessful) return null
                val body = response.body?.string() ?: return null
                val json = JSONObject(body)
                json.optJSONArray("data")
            }
        } catch (_: Exception) {
            null
        }
    }

    // Bookmarks & Notes
    val bookmarksFlow: Flow<List<BookmarkItem>> = bookmarkDao.getAllBookmarks().map { list ->
        list.map {
            BookmarkItem(
                id = it.id,
                surahNumber = it.surahNumber,
                surahName = it.surahName,
                ayahNumber = it.ayahNumber,
                arabicSnippet = it.arabicSnippet,
                translationSnippet = it.translationSnippet,
                note = it.note,
                timestamp = it.timestamp
            )
        }
    }

    suspend fun toggleBookmark(ayah: Ayah, surahName: String, note: String = ""): Boolean = withContext(Dispatchers.IO) {
        val id = "s${ayah.surahNumber}_a${ayah.numberInSurah}"
        val existing = bookmarkDao.getBookmarkById(id)
        if (existing != null) {
            bookmarkDao.deleteBookmarkById(id)
            false
        } else {
            val entity = BookmarkEntity(
                id = id,
                surahNumber = ayah.surahNumber,
                surahName = surahName,
                ayahNumber = ayah.numberInSurah,
                arabicSnippet = ayah.textArabic.take(90),
                translationSnippet = ayah.textEnglish.take(120),
                note = note,
                timestamp = System.currentTimeMillis()
            )
            bookmarkDao.insertBookmark(entity)
            true
        }
    }

    suspend fun saveBookmarkNote(ayah: Ayah, surahName: String, note: String) = withContext(Dispatchers.IO) {
        val id = "s${ayah.surahNumber}_a${ayah.numberInSurah}"
        val existing = bookmarkDao.getBookmarkById(id)
        if (existing != null) {
            bookmarkDao.updateBookmarkNote(id, note)
        } else {
            bookmarkDao.insertBookmark(
                BookmarkEntity(
                    id = id,
                    surahNumber = ayah.surahNumber,
                    surahName = surahName,
                    ayahNumber = ayah.numberInSurah,
                    arabicSnippet = ayah.textArabic.take(90),
                    translationSnippet = ayah.textEnglish.take(120),
                    note = note,
                    timestamp = System.currentTimeMillis()
                )
            )
        }
    }

    suspend fun updateBookmarkNoteById(id: String, note: String) = withContext(Dispatchers.IO) {
        bookmarkDao.updateBookmarkNote(id, note)
    }

    suspend fun removeBookmark(id: String) = withContext(Dispatchers.IO) {
        bookmarkDao.deleteBookmarkById(id)
    }

    suspend fun clearAllBookmarks() = withContext(Dispatchers.IO) {
        bookmarkDao.clearAll()
    }

    // Reading Progress
    val readingProgressFlow: Flow<UserReadingProgress> = progressDao.getProgress().map { entity ->
        if (entity != null) {
            UserReadingProgress(
                surahNumber = entity.surahNumber,
                ayahNumber = entity.ayahNumber,
                surahName = entity.surahName,
                lastReadTimestamp = entity.timestamp,
                totalAyahsRead = entity.totalAyahsRead,
                dailyStreak = entity.streakDays
            )
        } else {
            UserReadingProgress()
        }
    }

    suspend fun saveReadingProgress(surahNumber: Int, ayahNumber: Int, surahName: String) = withContext(Dispatchers.IO) {
        val prev = progressDao.getProgressOnce()
        val now = System.currentTimeMillis()
        val prevAyahs = prev?.totalAyahsRead ?: 0
        val surahVersesIncrement = if (prev?.surahNumber == surahNumber) 1 else 5
        val dayMillis = 24L * 60 * 60 * 1000
        val newStreak = when {
            prev == null -> 1
            now - prev.timestamp > 2 * dayMillis -> 1
            now - prev.timestamp > dayMillis -> prev.streakDays + 1
            else -> prev.streakDays.coerceAtLeast(1)
        }
        progressDao.saveProgress(
            ReadingProgressEntity(
                id = 1,
                surahNumber = surahNumber,
                ayahNumber = ayahNumber,
                surahName = surahName,
                timestamp = now,
                totalAyahsRead = prevAyahs + surahVersesIncrement,
                streakDays = newStreak
            )
        )
    }

    // Tasbih
    val totalTasbihCountFlow: Flow<Int> = tasbihDao.getTotalCount().map { it ?: 0 }

    suspend fun logTasbihCount(dhikrId: String, count: Int) = withContext(Dispatchers.IO) {
        tasbihDao.logSession(
            TasbihSessionEntity(
                dhikrId = dhikrId,
                count = count,
                timestamp = System.currentTimeMillis()
            )
        )
    }
}
