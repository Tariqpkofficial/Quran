package com.example.ui.components

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.AmiriFontFamily
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

/**
 * Authentic 8-Pointed Star (Rub el Hizb / Khatam an-Nabuwwah) badge for Surah & Ayah numbers.
 * Drawn with geometric precision using vector Canvas math.
 */
@Composable
fun RubElHizbBadge(
    number: String,
    modifier: Modifier = Modifier,
    size: Dp = 42.dp,
    primaryColor: Color = MaterialTheme.colorScheme.primary,
    accentColor: Color = Color(0xFFD4AF37),
    isHighlighted: Boolean = false
) {
    val infiniteTransition = rememberInfiniteTransition(label = "badge_glow")
    val pulseAlpha by infiniteTransition.animateFloat(
        initialValue = 0.4f,
        targetValue = 0.95f,
        animationSpec = infiniteRepeatable(
            animation = tween(1400, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "pulse_alpha"
    )

    Box(
        modifier = modifier.size(size),
        contentAlignment = Alignment.Center
    ) {
        Canvas(modifier = Modifier.size(size)) {
            val center = Offset(this.size.width / 2f, this.size.height / 2f)
            val outerRadius = (this.size.minDimension / 2f) - 2.dp.toPx()
            val innerRadius = outerRadius * 0.76f

            // Background fill
            val fillPath = Path()
            val points = 16
            for (i in 0 until points) {
                val angle = (i * 2 * PI / points) - (PI / 2)
                val radius = if (i % 2 == 0) outerRadius else innerRadius
                val x = center.x + (radius * cos(angle)).toFloat()
                val y = center.y + (radius * sin(angle)).toFloat()
                if (i == 0) fillPath.moveTo(x, y) else fillPath.lineTo(x, y)
            }
            fillPath.close()

            // Fill with subtle luxury tint
            drawPath(
                path = fillPath,
                color = if (isHighlighted) {
                    primaryColor.copy(alpha = 0.22f)
                } else {
                    primaryColor.copy(alpha = 0.08f)
                }
            )

            // Outer decorative star stroke
            drawPath(
                path = fillPath,
                color = if (isHighlighted) accentColor.copy(alpha = pulseAlpha) else primaryColor.copy(alpha = 0.45f),
                style = Stroke(
                    width = if (isHighlighted) 2.2.dp.toPx() else 1.3.dp.toPx(),
                    cap = StrokeCap.Round
                )
            )

            // Inner ornamental circle
            drawCircle(
                color = if (isHighlighted) accentColor.copy(alpha = 0.6f) else primaryColor.copy(alpha = 0.25f),
                radius = innerRadius * 0.70f,
                style = Stroke(width = 1.dp.toPx())
            )
        }

        // Center number
        Text(
            text = number,
            style = MaterialTheme.typography.labelMedium.copy(
                fontSize = if (number.length > 2) 11.sp else 13.sp,
                fontWeight = FontWeight.ExtraBold
            ),
            color = if (isHighlighted) primaryColor else MaterialTheme.colorScheme.onSurface,
            textAlign = TextAlign.Center
        )
    }
}

/**
 * Islamic Ornamental Divider with a central 8-point diamond motif and gilded gradient wings.
 */
@Composable
fun IslamicOrnamentalDivider(
    modifier: Modifier = Modifier,
    color: Color = Color(0xFFD4AF37).copy(alpha = 0.6f)
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Center
    ) {
        // Left gradient line
        Box(
            modifier = Modifier
                .weight(1f)
                .height(1.dp)
                .background(
                    Brush.horizontalGradient(
                        colors = listOf(Color.Transparent, color)
                    )
                )
        )

        Spacer(modifier = Modifier.width(8.dp))

        // Center Islamic diamond motif
        Canvas(modifier = Modifier.size(16.dp)) {
            val center = Offset(size.width / 2f, size.height / 2f)
            val d = size.width / 2.2f

            // Rotated diamond
            val path = Path().apply {
                moveTo(center.x, center.y - d)
                lineTo(center.x + d, center.y)
                lineTo(center.x, center.y + d)
                lineTo(center.x - d, center.y)
                close()
            }
            drawPath(path = path, color = color, style = Stroke(width = 1.5.dp.toPx()))

            // Center mini dot
            drawCircle(
                color = color,
                radius = 2.dp.toPx(),
                center = center
            )
        }

        Spacer(modifier = Modifier.width(8.dp))

        // Right gradient line
        Box(
            modifier = Modifier
                .weight(1f)
                .height(1.dp)
                .background(
                    Brush.horizontalGradient(
                        colors = listOf(color, Color.Transparent)
                    )
                )
        )
    }
}

/**
 * Makki / Madani Revelation Emblem with traditional iconography and verse counts.
 */
@Composable
fun MakkiMadaniBadge(
    revelationType: String,
    versesCount: Int,
    modifier: Modifier = Modifier
) {
    val isMakki = revelationType.contains("Meccan", ignoreCase = true) || revelationType.contains("Makki", ignoreCase = true)
    val badgeIcon = if (isMakki) "🕋" else "🕌"
    val label = if (isMakki) "Makki" else "Madani"

    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(12.dp),
        color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.45f),
        border = androidx.compose.foundation.BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.2f))
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Text(text = badgeIcon, fontSize = 12.sp)
            Text(
                text = "$label • $versesCount Verses",
                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.SemiBold),
                color = MaterialTheme.colorScheme.onPrimaryContainer
            )
        }
    }
}

/**
 * Illuminated Quran Header Frame ("Unwan") for Surah beginnings and Bismillah.
 */
@Composable
fun IslamicUnwanHeader(
    surahNameArabic: String,
    surahNameEnglish: String,
    revelationType: String,
    totalVerses: Int,
    surahNumber: Int,
    startJuz: Int,
    modifier: Modifier = Modifier
) {
    val gold = Color(0xFFD4AF37)
    val goldLight = Color(0xFFFDE68A)

    Surface(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        shape = RoundedCornerShape(24.dp),
        color = MaterialTheme.colorScheme.surface,
        tonalElevation = 3.dp,
        border = androidx.compose.foundation.BorderStroke(
            width = 1.2.dp,
            brush = Brush.horizontalGradient(
                listOf(
                    gold.copy(alpha = 0.2f),
                    gold.copy(alpha = 0.7f),
                    goldLight.copy(alpha = 0.9f),
                    gold.copy(alpha = 0.7f),
                    gold.copy(alpha = 0.2f)
                )
            )
        )
    ) {
        Box(modifier = Modifier.fillMaxWidth()) {
            // Subtle ornamental corner arches
            Canvas(modifier = Modifier.matchParentSize()) {
                val cornerSize = 28.dp.toPx()
                val stroke = Stroke(width = 1.5.dp.toPx(), cap = StrokeCap.Round)
                val cornerColor = gold.copy(alpha = 0.35f)

                // Top-Left
                drawArc(
                    color = cornerColor,
                    startAngle = 180f,
                    sweepAngle = 90f,
                    useCenter = false,
                    topLeft = Offset(8.dp.toPx(), 8.dp.toPx()),
                    size = androidx.compose.ui.geometry.Size(cornerSize, cornerSize),
                    style = stroke
                )
                // Top-Right
                drawArc(
                    color = cornerColor,
                    startAngle = 270f,
                    sweepAngle = 90f,
                    useCenter = false,
                    topLeft = Offset(size.width - cornerSize - 8.dp.toPx(), 8.dp.toPx()),
                    size = androidx.compose.ui.geometry.Size(cornerSize, cornerSize),
                    style = stroke
                )
                // Bottom-Left
                drawArc(
                    color = cornerColor,
                    startAngle = 90f,
                    sweepAngle = 90f,
                    useCenter = false,
                    topLeft = Offset(8.dp.toPx(), size.height - cornerSize - 8.dp.toPx()),
                    size = androidx.compose.ui.geometry.Size(cornerSize, cornerSize),
                    style = stroke
                )
                // Bottom-Right
                drawArc(
                    color = cornerColor,
                    startAngle = 0f,
                    sweepAngle = 90f,
                    useCenter = false,
                    topLeft = Offset(size.width - cornerSize - 8.dp.toPx(), size.height - cornerSize - 8.dp.toPx()),
                    size = androidx.compose.ui.geometry.Size(cornerSize, cornerSize),
                    style = stroke
                )
            }

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 18.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Surah Number & Juz location pills
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    RubElHizbBadge(
                        number = "$surahNumber",
                        size = 32.dp,
                        primaryColor = MaterialTheme.colorScheme.primary,
                        accentColor = gold
                    )
                    MakkiMadaniBadge(
                        revelationType = revelationType,
                        versesCount = totalVerses
                    )
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = gold.copy(alpha = 0.12f),
                        border = androidx.compose.foundation.BorderStroke(1.dp, gold.copy(alpha = 0.25f))
                    ) {
                        Text(
                            text = "Juz $startJuz",
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                            color = gold.copy(alpha = 0.95f)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))

                // Arabic Calligraphy Display
                Text(
                    text = surahNameArabic,
                    style = MaterialTheme.typography.headlineLarge.copy(
                        fontFamily = AmiriFontFamily,
                        fontSize = 34.sp,
                        fontWeight = FontWeight.Bold
                    ),
                    color = MaterialTheme.colorScheme.primary,
                    textAlign = TextAlign.Center
                )

                Text(
                    text = surahNameEnglish,
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.onSurface,
                    textAlign = TextAlign.Center
                )

                IslamicOrnamentalDivider(
                    color = gold.copy(alpha = 0.5f),
                    modifier = Modifier.padding(horizontal = 32.dp, vertical = 4.dp)
                )
            }
        }
    }
}
