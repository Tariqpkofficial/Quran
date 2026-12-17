package com.example.data.local

import android.content.Context
import androidx.room.Dao
import androidx.room.Database
import androidx.room.Entity
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.PrimaryKey
import androidx.room.Query
import androidx.room.Room
import androidx.room.RoomDatabase
import kotlinx.coroutines.flow.Flow

@Entity(tableName = "bookmarks")
data class BookmarkEntity(
    @PrimaryKey val id: String, // e.g. "s1_a2"
    val surahNumber: Int,
    val surahName: String,
    val ayahNumber: Int,
    val arabicSnippet: String,
    val translationSnippet: String,
    val note: String,
    val timestamp: Long
)

@Entity(tableName = "reading_progress")
data class ReadingProgressEntity(
    @PrimaryKey val id: Int = 1,
    val surahNumber: Int,
    val ayahNumber: Int,
    val surahName: String,
    val timestamp: Long,
    val totalAyahsRead: Int,
    val streakDays: Int
)

@Entity(tableName = "tasbih_logs")
data class TasbihSessionEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val dhikrId: String,
    val count: Int,
    val timestamp: Long
)

@Entity(tableName = "cached_surahs")
data class CachedSurahEntity(
    @PrimaryKey val cacheKey: String, // e.g. "1-en.sahih-ar.alafasy"
    val surahNumber: Int,
    val jsonPayload: String,
    val timestamp: Long
)

@Dao
interface BookmarkDao {
    @Query("SELECT * FROM bookmarks ORDER BY timestamp DESC")
    fun getAllBookmarks(): Flow<List<BookmarkEntity>>

    @Query("SELECT * FROM bookmarks WHERE id = :id LIMIT 1")
    suspend fun getBookmarkById(id: String): BookmarkEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertBookmark(bookmark: BookmarkEntity)

    @Query("UPDATE bookmarks SET note = :note, timestamp = :timestamp WHERE id = :id")
    suspend fun updateBookmarkNote(id: String, note: String, timestamp: Long = System.currentTimeMillis())

    @Query("DELETE FROM bookmarks WHERE id = :id")
    suspend fun deleteBookmarkById(id: String)

    @Query("SELECT EXISTS(SELECT 1 FROM bookmarks WHERE id = :id)")
    fun isBookmarked(id: String): Flow<Boolean>

    @Query("DELETE FROM bookmarks")
    suspend fun clearAll()
}

@Dao
interface ReadingProgressDao {
    @Query("SELECT * FROM reading_progress WHERE id = 1")
    fun getProgress(): Flow<ReadingProgressEntity?>

    @Query("SELECT * FROM reading_progress WHERE id = 1 LIMIT 1")
    suspend fun getProgressOnce(): ReadingProgressEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun saveProgress(progress: ReadingProgressEntity)
}

@Dao
interface TasbihDao {
    @Query("SELECT SUM(count) FROM tasbih_logs")
    fun getTotalCount(): Flow<Int?>

    @Query("SELECT SUM(count) FROM tasbih_logs WHERE dhikrId = :dhikrId")
    fun getCountForDhikr(dhikrId: String): Flow<Int?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun logSession(session: TasbihSessionEntity)
}

@Dao
interface CachedSurahDao {
    @Query("SELECT * FROM cached_surahs WHERE cacheKey = :cacheKey LIMIT 1")
    suspend fun getCachedSurah(cacheKey: String): CachedSurahEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCachedSurah(entity: CachedSurahEntity)

    @Query("SELECT COUNT(*) FROM cached_surahs")
    fun getCachedCount(): Flow<Int>

    @Query("DELETE FROM cached_surahs")
    suspend fun clearCache()
}

@Database(
    entities = [
        BookmarkEntity::class,
        ReadingProgressEntity::class,
        TasbihSessionEntity::class,
        CachedSurahEntity::class
    ],
    version = 2,
    exportSchema = false
)
abstract class QuranDatabase : RoomDatabase() {
    abstract fun bookmarkDao(): BookmarkDao
    abstract fun readingProgressDao(): ReadingProgressDao
    abstract fun tasbihDao(): TasbihDao
    abstract fun cachedSurahDao(): CachedSurahDao

    companion object {
        @Volatile
        private var INSTANCE: QuranDatabase? = null

        fun getDatabase(context: Context): QuranDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    QuranDatabase::class.java,
                    "quran_local.db"
                ).fallbackToDestructiveMigration().build()
                INSTANCE = instance
                instance
            }
        }
    }
}
