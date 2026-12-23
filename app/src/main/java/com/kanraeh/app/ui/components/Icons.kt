package com.kanraeh.app.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.size
import androidx.compose.material3.LocalContentColor
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.kanraeh.app.core.Mood
import com.kanraeh.app.pain.PainLevel

/**
 * Consistent, calm rounded-stroke vector icons and gentle face illustrations.
 * Built with pure Compose graphics (zero network or external icon dependencies).
 */
object KanraehIcons {
    private val stroke = SolidColor(Color.Black)

    private fun icon(name: String, block: androidx.compose.ui.graphics.vector.PathBuilder.() -> Unit): ImageVector =
        ImageVector.Builder(
            name = name,
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f
        ).apply {
            path(
                fill = null,
                stroke = stroke,
                strokeLineWidth = 1.8f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
                pathBuilder = block
            )
        }.build()

    val Sun: ImageVector by lazy {
        icon("Sun") {
            // Soft circle
            moveTo(12f, 7.5f)
            arcTo(4.5f, 4.5f, 0f, true, true, 11.99f, 7.5f)
            // Gentle rays
            moveTo(12f, 2.5f); lineTo(12f, 4.2f)
            moveTo(12f, 19.8f); lineTo(12f, 21.5f)
            moveTo(4.2f, 12f); lineTo(2.5f, 12f)
            moveTo(21.5f, 12f); lineTo(19.8f, 12f)
            moveTo(5.3f, 5.3f); lineTo(6.6f, 6.6f)
            moveTo(17.4f, 17.4f); lineTo(18.7f, 18.7f)
            moveTo(18.7f, 5.3f); lineTo(17.4f, 6.6f)
            moveTo(6.6f, 17.4f); lineTo(5.3f, 18.7f)
        }
    }

    val BodyRipple: ImageVector by lazy {
        icon("BodyRipple") {
            // Soft pulse / timeline wave inside a gentle circle
            moveTo(12f, 3f)
            arcTo(9f, 9f, 0f, true, true, 11.99f, 3f)
            moveTo(6.5f, 12.5f)
            lineTo(9.2f, 12.5f)
            lineTo(10.8f, 9.2f)
            lineTo(13.2f, 15.2f)
            lineTo(14.8f, 12.5f)
            lineTo(17.5f, 12.5f)
        }
    }

    val Patterns: ImageVector by lazy {
        icon("Patterns") {
            // Four-point soft star + two gentle companion stars
            moveTo(11f, 4f)
            quadTo(11f, 11f, 18f, 11f)
            quadTo(11f, 11f, 11f, 18f)
            quadTo(11f, 11f, 4f, 11f)
            quadTo(11f, 11f, 11f, 4f)
            moveTo(18.5f, 15.5f); lineTo(18.5f, 19.5f)
            moveTo(16.5f, 17.5f); lineTo(20.5f, 17.5f)
        }
    }

    val Me: ImageVector by lazy {
        icon("Me") {
            moveTo(12f, 5f)
            arcTo(3.5f, 3.5f, 0f, true, true, 11.99f, 5f)
            moveTo(5.5f, 20f)
            curveTo(5.5f, 16f, 8.3f, 14.2f, 12f, 14.2f)
            curveTo(15.7f, 14.2f, 18.5f, 16f, 18.5f, 20f)
        }
    }

    val MigraineCloud: ImageVector by lazy {
        icon("MigraineCloud") {
            // Gentle head silhouette with soft wave
            moveTo(12f, 4f)
            arcTo(7.5f, 7.5f, 0f, true, true, 11.99f, 4f)
            moveTo(7.5f, 12f)
            curveTo(9f, 10.4f, 10.5f, 13.6f, 12f, 12f)
            curveTo(13.5f, 10.4f, 15f, 13.6f, 16.5f, 12f)
        }
    }

    val Water: ImageVector by lazy {
        icon("Water") {
            moveTo(12f, 3.5f)
            curveTo(12f, 3.5f, 6.2f, 10.2f, 6.2f, 14.4f)
            arcTo(5.8f, 5.8f, 0f, true, false, 17.8f, 14.4f)
            curveTo(17.8f, 10.2f, 12f, 3.5f, 12f, 3.5f)
        }
    }

    val Food: ImageVector by lazy {
        icon("Food") {
            // Warm bowl with gentle steam
            moveTo(4.5f, 12.5f)
            lineTo(19.5f, 12.5f)
            curveTo(19.5f, 17f, 16.2f, 19.5f, 12f, 19.5f)
            curveTo(7.8f, 19.5f, 4.5f, 17f, 4.5f, 12.5f)
            moveTo(9f, 6.5f); curveTo(8.3f, 7.8f, 9.7f, 8.8f, 9f, 10f)
            moveTo(12.5f, 5.5f); curveTo(11.8f, 6.8f, 13.2f, 8.2f, 12.5f, 9.8f)
            moveTo(16f, 6.5f); curveTo(15.3f, 7.8f, 16.7f, 8.8f, 16f, 10f)
        }
    }

    val MoodFace: ImageVector by lazy {
        icon("MoodFace") {
            moveTo(12f, 3.5f)
            arcTo(8.5f, 8.5f, 0f, true, true, 11.99f, 3.5f)
            moveTo(9f, 10f); lineTo(9.1f, 10f)
            moveTo(15f, 10f); lineTo(15.1f, 10f)
            moveTo(8.8f, 14.2f)
            curveTo(10f, 16f, 14f, 16f, 15.2f, 14.2f)
        }
    }

    val Sleep: ImageVector by lazy {
        icon("Sleep") {
            moveTo(18.5f, 14.2f)
            arcTo(7.2f, 7.2f, 0f, true, true, 9.8f, 5.5f)
            arcTo(5.8f, 5.8f, 0f, false, false, 18.5f, 14.2f)
        }
    }

    val Medicine: ImageVector by lazy {
        icon("Medicine") {
            moveTo(10.5f, 18.5f)
            lineTo(18.5f, 10.5f)
            arcTo(3.6f, 3.6f, 0f, false, false, 13.4f, 5.4f)
            lineTo(5.4f, 13.4f)
            arcTo(3.6f, 3.6f, 0f, false, false, 10.5f, 18.5f)
            moveTo(9.4f, 9.4f); lineTo(14.5f, 14.5f)
        }
    }

    val Alert: ImageVector by lazy {
        icon("Alert") {
            moveTo(12f, 4f)
            lineTo(20.2f, 18.5f)
            lineTo(3.8f, 18.5f)
            close()
            moveTo(12f, 10f); lineTo(12f, 13.5f)
            moveTo(12f, 16.2f); lineTo(12.05f, 16.2f)
        }
    }

    val Undo: ImageVector by lazy {
        icon("Undo") {
            moveTo(8f, 7.5f); lineTo(4.5f, 11f); lineTo(8f, 14.5f)
            moveTo(4.8f, 11f); lineTo(14f, 11f)
            arcTo(4.5f, 4.5f, 0f, true, true, 14f, 20f)
            lineTo(11f, 20f)
        }
    }

    val Lock: ImageVector by lazy {
        icon("Lock") {
            moveTo(6.5f, 11f); lineTo(17.5f, 11f); lineTo(17.5f, 19.5f); lineTo(6.5f, 19.5f); close()
            moveTo(8.5f, 11f); lineTo(8.5f, 8f)
            arcTo(3.5f, 3.5f, 0f, false, true, 15.5f, 8f)
            lineTo(15.5f, 11f)
            moveTo(12f, 14.5f); lineTo(12f, 16.2f)
        }
    }

    val Check: ImageVector by lazy {
        icon("Check") {
            moveTo(5.5f, 12.5f); lineTo(10f, 17f); lineTo(18.5f, 7.5f)
        }
    }

    val CircleOutline: ImageVector by lazy {
        icon("CircleOutline") {
            moveTo(12f, 4.5f)
            arcTo(7.5f, 7.5f, 0f, true, true, 11.99f, 4.5f)
        }
    }

    val ChevronDown: ImageVector by lazy {
        icon("ChevronDown") {
            moveTo(6.5f, 9.5f); lineTo(12f, 15f); lineTo(17.5f, 9.5f)
        }
    }

    val ChevronUp: ImageVector by lazy {
        icon("ChevronUp") {
            moveTo(6.5f, 14.5f); lineTo(12f, 9f); lineTo(17.5f, 14.5f)
        }
    }

    val Music: ImageVector by lazy {
        icon("Music") {
            moveTo(9.5f, 17.5f)
            arcTo(2.2f, 2.2f, 0f, true, true, 9.49f, 17.5f)
            moveTo(11.7f, 17.5f); lineTo(11.7f, 6.2f); lineTo(18.5f, 5f); lineTo(18.5f, 15.5f)
            moveTo(16.3f, 15.5f)
            arcTo(2.2f, 2.2f, 0f, true, true, 16.29f, 15.5f)
        }
    }

    val Shield: ImageVector by lazy {
        icon("Shield") {
            moveTo(12f, 3.5f)
            lineTo(18.5f, 6.2f)
            lineTo(18.5f, 11.8f)
            curveTo(18.5f, 16f, 15.6f, 19.2f, 12f, 20.5f)
            curveTo(8.4f, 19.2f, 5.5f, 16f, 5.5f, 11.8f)
            lineTo(5.5f, 6.2f)
            close()
        }
    }

    val Calendar: ImageVector by lazy {
        icon("Calendar") {
            moveTo(4.5f, 6.5f); lineTo(19.5f, 6.5f); lineTo(19.5f, 19.5f); lineTo(4.5f, 19.5f); close()
            moveTo(8.5f, 4f); lineTo(8.5f, 7f)
            moveTo(15.5f, 4f); lineTo(15.5f, 7f)
            moveTo(4.5f, 10.5f); lineTo(19.5f, 10.5f)
        }
    }

    val Book: ImageVector by lazy {
        icon("Book") {
            moveTo(5f, 5.5f); lineTo(11.5f, 5.5f); lineTo(11.5f, 19f); lineTo(5f, 19f); close()
            moveTo(12.5f, 5.5f); lineTo(19f, 5.5f); lineTo(19f, 19f); lineTo(12.5f, 19f); close()
        }
    }

    val Document: ImageVector by lazy {
        icon("Document") {
            moveTo(6.5f, 4f); lineTo(14.5f, 4f); lineTo(18f, 7.5f); lineTo(18f, 20f); lineTo(6.5f, 20f); close()
            moveTo(9.5f, 11.5f); lineTo(15f, 11.5f)
            moveTo(9.5f, 15f); lineTo(15f, 15f)
        }
    }

    val Plus: ImageVector by lazy {
        icon("Plus") {
            moveTo(12f, 6f); lineTo(12f, 18f)
            moveTo(6f, 12f); lineTo(18f, 12f)
        }
    }

    val Minus: ImageVector by lazy {
        icon("Minus") {
            moveTo(6f, 12f); lineTo(18f, 12f)
        }
    }
}

/** Gentle face icon for each of the 7 migraine pain levels, optimised for low-glare dark attack mode. */
@Composable
fun PainFaceIcon(
    level: PainLevel,
    modifier: Modifier = Modifier,
    size: Dp = 32.dp,
    tint: Color = LocalContentColor.current
) {
    Canvas(
        modifier = modifier
            .size(size)
            .semantics { contentDescription = level.label }
    ) {
        val r = this.size.minDimension / 2f
        val cx = this.size.width / 2f
        val cy = this.size.height / 2f
        val sw = this.size.minDimension * 0.08f
        val strokeStyle = Stroke(width = sw, cap = StrokeCap.Round, join = StrokeJoin.Round)

        // Outer soft face ring
        drawCircle(color = tint, radius = r - sw, center = Offset(cx, cy), style = strokeStyle)

        val eyeY = cy - r * 0.16f
        val eyeX = r * 0.32f
        when (level) {
            PainLevel.STARTING -> {
                // Soft open eyes + subtle horizontal mouth + tiny ripple dot
                drawCircle(tint, radius = sw * 0.75f, center = Offset(cx - eyeX, eyeY))
                drawCircle(tint, radius = sw * 0.75f, center = Offset(cx + eyeX, eyeY))
                drawLine(tint, Offset(cx - r * 0.22f, cy + r * 0.28f), Offset(cx + r * 0.22f, cy + r * 0.28f), sw, StrokeCap.Round)
            }
            PainLevel.MANAGEABLE -> {
                // Calm steady eyes + gentle neutral curve
                drawCircle(tint, radius = sw * 0.7f, center = Offset(cx - eyeX, eyeY))
                drawCircle(tint, radius = sw * 0.7f, center = Offset(cx + eyeX, eyeY))
                drawArc(
                    color = tint,
                    startAngle = 15f,
                    sweepAngle = 150f,
                    useCenter = false,
                    topLeft = Offset(cx - r * 0.28f, cy + r * 0.08f),
                    size = Size(r * 0.56f, r * 0.28f),
                    style = strokeStyle
                )
            }
            PainLevel.HURTING -> {
                // Wincing curved eyes + gentle frown
                drawArc(tint, 200f, 140f, false, Offset(cx - eyeX - r * 0.14f, eyeY - r * 0.06f), Size(r * 0.28f, r * 0.2f), style = strokeStyle)
                drawArc(tint, 200f, 140f, false, Offset(cx + eyeX - r * 0.14f, eyeY - r * 0.06f), Size(r * 0.28f, r * 0.2f), style = strokeStyle)
                drawArc(tint, 200f, 140f, false, Offset(cx - r * 0.28f, cy + r * 0.22f), Size(r * 0.56f, r * 0.30f), style = strokeStyle)
            }
            PainLevel.VERY_HARD -> {
                // Tightly shut eyes (> <) + wavy tense mouth
                drawLine(tint, Offset(cx - eyeX - r * 0.1f, eyeY - r * 0.1f), Offset(cx - eyeX + r * 0.08f, eyeY), sw, StrokeCap.Round)
                drawLine(tint, Offset(cx - eyeX - r * 0.1f, eyeY + r * 0.1f), Offset(cx - eyeX + r * 0.08f, eyeY), sw, StrokeCap.Round)
                drawLine(tint, Offset(cx + eyeX + r * 0.1f, eyeY - r * 0.1f), Offset(cx + eyeX - r * 0.08f, eyeY), sw, StrokeCap.Round)
                drawLine(tint, Offset(cx + eyeX + r * 0.1f, eyeY + r * 0.1f), Offset(cx + eyeX - r * 0.08f, eyeY), sw, StrokeCap.Round)
                val mouth = Path().apply {
                    moveTo(cx - r * 0.30f, cy + r * 0.30f)
                    quadraticBezierTo(cx - r * 0.15f, cy + r * 0.16f, cx, cy + r * 0.30f)
                    quadraticBezierTo(cx + r * 0.15f, cy + r * 0.44f, cx + r * 0.30f, cy + r * 0.30f)
                }
                drawPath(mouth, tint, style = strokeStyle)
            }
            PainLevel.UNBEARABLE -> {
                // Tightly shut eyes + deep open sad arc + brow lines
                drawLine(tint, Offset(cx - eyeX - r * 0.12f, eyeY - r * 0.16f), Offset(cx - eyeX + r * 0.1f, eyeY - r * 0.04f), sw, StrokeCap.Round)
                drawLine(tint, Offset(cx - eyeX - r * 0.12f, eyeY + r * 0.08f), Offset(cx - eyeX + r * 0.1f, eyeY - r * 0.04f), sw, StrokeCap.Round)
                drawLine(tint, Offset(cx + eyeX + r * 0.12f, eyeY - r * 0.16f), Offset(cx + eyeX - r * 0.1f, eyeY - r * 0.04f), sw, StrokeCap.Round)
                drawLine(tint, Offset(cx + eyeX + r * 0.12f, eyeY + r * 0.08f), Offset(cx + eyeX - r * 0.1f, eyeY - r * 0.04f), sw, StrokeCap.Round)
                drawOval(
                    color = tint,
                    topLeft = Offset(cx - r * 0.22f, cy + r * 0.16f),
                    size = Size(r * 0.44f, r * 0.34f),
                    style = strokeStyle
                )
            }
            PainLevel.EASING -> {
                // Soft resting closed eyes + calm mild smile
                drawArc(tint, 20f, 140f, false, Offset(cx - eyeX - r * 0.14f, eyeY - r * 0.1f), Size(r * 0.28f, r * 0.18f), style = strokeStyle)
                drawArc(tint, 20f, 140f, false, Offset(cx + eyeX - r * 0.14f, eyeY - r * 0.1f), Size(r * 0.28f, r * 0.18f), style = strokeStyle)
                drawArc(tint, 20f, 140f, false, Offset(cx - r * 0.28f, cy + r * 0.08f), Size(r * 0.56f, r * 0.28f), style = strokeStyle)
            }
            PainLevel.GONE -> {
                // Happy peaceful arcs + warm smile
                drawArc(tint, 200f, 140f, false, Offset(cx - eyeX - r * 0.14f, eyeY - r * 0.06f), Size(r * 0.28f, r * 0.22f), style = strokeStyle)
                drawArc(tint, 200f, 140f, false, Offset(cx + eyeX - r * 0.14f, eyeY - r * 0.06f), Size(r * 0.28f, r * 0.22f), style = strokeStyle)
                drawArc(tint, 15f, 150f, false, Offset(cx - r * 0.32f, cy + r * 0.04f), Size(r * 0.64f, r * 0.40f), style = strokeStyle)
            }
        }
    }
}

/** Gentle face icon for MoodDialog, replacing emoji placeholders with the app's unified stroke style. */
@Composable
fun MoodFaceIcon(
    mood: Mood,
    modifier: Modifier = Modifier,
    size: Dp = 26.dp,
    tint: Color = LocalContentColor.current
) {
    Canvas(
        modifier = modifier
            .size(size)
            .semantics { contentDescription = mood.label }
    ) {
        val r = this.size.minDimension / 2f
        val cx = this.size.width / 2f
        val cy = this.size.height / 2f
        val sw = this.size.minDimension * 0.08f
        val strokeStyle = Stroke(width = sw, cap = StrokeCap.Round, join = StrokeJoin.Round)
        drawCircle(color = tint, radius = r - sw, center = Offset(cx, cy), style = strokeStyle)

        val eyeY = cy - r * 0.16f
        val eyeX = r * 0.30f
        when (mood) {
            Mood.CALM -> {
                drawArc(tint, 20f, 140f, false, Offset(cx - eyeX - r * 0.13f, eyeY - r * 0.08f), Size(r * 0.26f, r * 0.16f), style = strokeStyle)
                drawArc(tint, 20f, 140f, false, Offset(cx + eyeX - r * 0.13f, eyeY - r * 0.08f), Size(r * 0.26f, r * 0.16f), style = strokeStyle)
                drawArc(tint, 15f, 150f, false, Offset(cx - r * 0.26f, cy + r * 0.06f), Size(r * 0.52f, r * 0.30f), style = strokeStyle)
            }
            Mood.ENERGETIC -> {
                drawCircle(tint, sw * 0.75f, Offset(cx - eyeX, eyeY))
                drawCircle(tint, sw * 0.75f, Offset(cx + eyeX, eyeY))
                drawArc(tint, 15f, 150f, false, Offset(cx - r * 0.32f, cy + r * 0.02f), Size(r * 0.64f, r * 0.42f), style = strokeStyle)
            }
            Mood.LOW -> {
                drawCircle(tint, sw * 0.7f, Offset(cx - eyeX, eyeY))
                drawCircle(tint, sw * 0.7f, Offset(cx + eyeX, eyeY))
                drawArc(tint, 200f, 140f, false, Offset(cx - r * 0.28f, cy + r * 0.22f), Size(r * 0.56f, r * 0.28f), style = strokeStyle)
            }
            Mood.IRRITABLE -> {
                drawLine(tint, Offset(cx - eyeX - r * 0.12f, eyeY - r * 0.14f), Offset(cx - eyeX + r * 0.10f, eyeY - r * 0.04f), sw, StrokeCap.Round)
                drawLine(tint, Offset(cx + eyeX + r * 0.12f, eyeY - r * 0.14f), Offset(cx + eyeX - r * 0.10f, eyeY - r * 0.04f), sw, StrokeCap.Round)
                drawCircle(tint, sw * 0.65f, Offset(cx - eyeX, eyeY + r * 0.06f))
                drawCircle(tint, sw * 0.65f, Offset(cx + eyeX, eyeY + r * 0.06f))
                drawLine(tint, Offset(cx - r * 0.24f, cy + r * 0.30f), Offset(cx + r * 0.24f, cy + r * 0.30f), sw, StrokeCap.Round)
            }
            Mood.ANXIOUS -> {
                drawCircle(tint, sw * 0.85f, Offset(cx - eyeX, eyeY))
                drawCircle(tint, sw * 0.85f, Offset(cx + eyeX, eyeY))
                val wavy = Path().apply {
                    moveTo(cx - r * 0.28f, cy + r * 0.28f)
                    quadraticBezierTo(cx - r * 0.14f, cy + r * 0.16f, cx, cy + r * 0.28f)
                    quadraticBezierTo(cx + r * 0.14f, cy + r * 0.40f, cx + r * 0.28f, cy + r * 0.28f)
                }
                drawPath(wavy, tint, style = strokeStyle)
            }
            Mood.TEARFUL -> {
                drawCircle(tint, sw * 0.7f, Offset(cx - eyeX, eyeY))
                drawCircle(tint, sw * 0.7f, Offset(cx + eyeX, eyeY))
                // Small soft tear dot below left eye
                drawCircle(tint, sw * 0.55f, Offset(cx - eyeX - r * 0.05f, eyeY + r * 0.26f))
                drawArc(tint, 200f, 140f, false, Offset(cx - r * 0.28f, cy + r * 0.22f), Size(r * 0.56f, r * 0.28f), style = strokeStyle)
            }
        }
    }
}

/** Serene emblem used on the LockScreen and companion hero header. */
@Composable
fun KanraehEmblem(modifier: Modifier = Modifier, size: Dp = 76.dp, accent: Color, softSurface: Color) {
    Canvas(
        modifier = modifier
            .size(size)
            .semantics { contentDescription = "Kanraeh calm emblem" }
    ) {
        val cx = this.size.width / 2f
        val cy = this.size.height / 2f
        val r = this.size.minDimension / 2f
        drawCircle(color = softSurface, radius = r, center = Offset(cx, cy))
        drawCircle(
            color = accent.copy(alpha = 0.35f),
            radius = r * 0.74f,
            center = Offset(cx, cy),
            style = Stroke(width = r * 0.06f)
        )
        // Soft crescent + gentle pulse arc
        drawArc(
            color = accent,
            startAngle = 140f,
            sweepAngle = 220f,
            useCenter = false,
            topLeft = Offset(cx - r * 0.44f, cy - r * 0.44f),
            size = Size(r * 0.88f, r * 0.88f),
            style = Stroke(width = r * 0.09f, cap = StrokeCap.Round)
        )
        drawCircle(color = accent, radius = r * 0.11f, center = Offset(cx + r * 0.16f, cy - r * 0.16f))
    }
}
