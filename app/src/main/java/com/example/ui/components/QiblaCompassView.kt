package com.example.ui.components

import android.content.Context
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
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
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Sensors
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.ui.theme.IslamicGold
import kotlin.math.abs
import kotlin.math.cos
import kotlin.math.sin

@Composable
fun QiblaCompassView(
    qiblaBearing: Float,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val primaryColor = MaterialTheme.colorScheme.primary
    val secondaryColor = MaterialTheme.colorScheme.secondary
    val surfaceVariantColor = MaterialTheme.colorScheme.surfaceVariant

    var deviceAzimuth by remember { mutableFloatStateOf(0f) }
    var hasLiveSensor by remember { mutableStateOf(false) }

    DisposableEffect(context) {
        val sensorManager = context.getSystemService(Context.SENSOR_SERVICE) as? SensorManager
        val rotationSensor = sensorManager?.getDefaultSensor(Sensor.TYPE_ROTATION_VECTOR)

        val listener = object : SensorEventListener {
            private val rotationMatrix = FloatArray(9)
            private val orientationAngles = FloatArray(3)

            override fun onSensorChanged(event: SensorEvent) {
                if (event.sensor.type == Sensor.TYPE_ROTATION_VECTOR) {
                    SensorManager.getRotationMatrixFromVector(rotationMatrix, event.values)
                    SensorManager.getOrientation(rotationMatrix, orientationAngles)
                    val azimuthDeg = ((Math.toDegrees(orientationAngles[0].toDouble()) + 360.0) % 360.0).toFloat()
                    deviceAzimuth = azimuthDeg
                    hasLiveSensor = true
                }
            }

            override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) {}
        }

        if (rotationSensor != null) {
            sensorManager.registerListener(listener, rotationSensor, SensorManager.SENSOR_DELAY_UI)
        }

        onDispose {
            sensorManager?.unregisterListener(listener)
        }
    }

    // Relative bearing from device heading when live sensor is active; else absolute bearing
    val relativeQibla = if (hasLiveSensor) {
        ((qiblaBearing - deviceAzimuth + 360f) % 360f)
    } else {
        qiblaBearing
    }

    val isAligned = hasLiveSensor && (relativeQibla <= 6f || relativeQibla >= 354f)

    val animatedAngle by animateFloatAsState(
        targetValue = relativeQibla,
        animationSpec = spring(dampingRatio = 0.8f, stiffness = 180f),
        label = "qibla_compass_angle"
    )

    Column(
        modifier = modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Sensor status badge
        Surface(
            shape = RoundedCornerShape(10.dp),
            color = if (isAligned) Color(0xFF2E7D32).copy(alpha = 0.16f)
            else MaterialTheme.colorScheme.primary.copy(alpha = 0.1f)
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Icon(
                    imageVector = if (isAligned) Icons.Filled.CheckCircle else Icons.Filled.Sensors,
                    contentDescription = null,
                    tint = if (isAligned) Color(0xFF2E7D32) else MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(15.dp)
                )
                Text(
                    text = when {
                        isAligned -> "Aligned with Kaaba (Qibla) ✓"
                        hasLiveSensor -> "Live Compass • Rotate ${relativeQibla.toInt()}°"
                        else -> "True North Reference • ${qiblaBearing.toInt()}° from North"
                    },
                    style = MaterialTheme.typography.labelSmall,
                    fontWeight = FontWeight.Bold,
                    color = if (isAligned) Color(0xFF2E7D32) else MaterialTheme.colorScheme.primary
                )
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        Box(
            modifier = Modifier
                .size(240.dp)
                .clip(CircleShape)
                .background(
                    if (isAligned) Color(0xFF2E7D32).copy(alpha = 0.12f)
                    else surfaceVariantColor.copy(alpha = 0.5f)
                ),
            contentAlignment = Alignment.Center
        ) {
            Canvas(modifier = Modifier.size(220.dp)) {
                val center = Offset(size.width / 2f, size.height / 2f)
                val radius = size.width / 2f

                // Outer decorative circle
                drawCircle(
                    color = if (isAligned) IslamicGold else primaryColor,
                    radius = radius - 8.dp.toPx(),
                    style = Stroke(width = if (isAligned) 3.dp.toPx() else 2.dp.toPx())
                )

                // Compass ticks rotated by -deviceAzimuth so North stays accurate
                val dialRotation = if (hasLiveSensor) -deviceAzimuth else 0f
                rotate(degrees = dialRotation, pivot = center) {
                    for (angle in 0 until 360 step 30) {
                        val angleRad = Math.toRadians(angle.toDouble())
                        val innerR = if (angle % 90 == 0) radius - 24.dp.toPx() else radius - 16.dp.toPx()
                        val outerR = radius - 10.dp.toPx()

                        val startX = center.x + innerR * sin(angleRad).toFloat()
                        val startY = center.y - innerR * cos(angleRad).toFloat()
                        val endX = center.x + outerR * sin(angleRad).toFloat()
                        val endY = center.y - outerR * cos(angleRad).toFloat()

                        drawLine(
                            color = when {
                                angle == 0 -> Color(0xFFDC2626) // Magnetic/True North tick
                                angle % 90 == 0 -> primaryColor
                                else -> Color.Gray.copy(alpha = 0.35f)
                            },
                            start = Offset(startX, startY),
                            end = Offset(endX, endY),
                            strokeWidth = if (angle % 90 == 0) 3.dp.toPx() else 1.5.dp.toPx()
                        )
                    }
                }

                // Draw Qibla Arrow Pointer pointing to animatedAngle
                rotate(degrees = animatedAngle, pivot = center) {
                    val arrowPath = Path().apply {
                        moveTo(center.x, center.y - radius + 20.dp.toPx())
                        lineTo(center.x - 14.dp.toPx(), center.y)
                        lineTo(center.x + 14.dp.toPx(), center.y)
                        close()
                    }
                    drawPath(path = arrowPath, color = if (isAligned) Color(0xFF2E7D32) else primaryColor)

                    val southPath = Path().apply {
                        moveTo(center.x, center.y + radius - 20.dp.toPx())
                        lineTo(center.x - 12.dp.toPx(), center.y)
                        lineTo(center.x + 12.dp.toPx(), center.y)
                        close()
                    }
                    drawPath(path = southPath, color = secondaryColor.copy(alpha = 0.8f))

                    drawCircle(color = IslamicGold, radius = 10.dp.toPx(), center = center)
                    drawCircle(color = Color.White, radius = 4.dp.toPx(), center = center)
                }
            }

            // Degree indicator in bottom overlay
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.align(Alignment.BottomCenter)
            ) {
                Text(
                    text = "${qiblaBearing.toInt()}° Kaaba",
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )
                Spacer(modifier = Modifier.height(18.dp))
            }
        }
    }
}
