package com.kanraeh.app.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.offset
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
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import com.kanraeh.app.pain.HeadRegion
import kotlin.math.roundToInt

private data class HeadNode(val region: HeadRegion, val xFrac: Float, val yFrac: Float, val shortTag: String)

private val headNodes = listOf(
    HeadNode(HeadRegion.TOP, 0.50f, 0.13f, "Top"),
    HeadNode(HeadRegion.FOREHEAD, 0.50f, 0.32f, "Brow"),
    HeadNode(HeadRegion.LEFT_SIDE, 0.17f, 0.45f, "L"),
    HeadNode(HeadRegion.RIGHT_SIDE, 0.83f, 0.45f, "R"),
    HeadNode(HeadRegion.BEHIND_LEFT_EYE, 0.36f, 0.49f, "Eye"),
    HeadNode(HeadRegion.BEHIND_RIGHT_EYE, 0.64f, 0.49f, "Eye"),
    HeadNode(HeadRegion.JAW, 0.50f, 0.67f, "Jaw"),
    HeadNode(HeadRegion.NECK, 0.50f, 0.87f, "Neck")
)

/**
 * Calm, low-glare interactive head outline for Attack Mode.
 * Supports direct tapping on the head diagram as well as large 52dp+ region tiles below.
 */
@Composable
fun HeadOutlineSelector(
    onRegion: (HeadRegion) -> Unit,
    modifier: Modifier = Modifier
) {
    var recent by remember { mutableStateOf<HeadRegion?>(null) }

    val lineColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.34f)
    val fillColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f)
    val accentColor = MaterialTheme.colorScheme.primary
    val textColor = MaterialTheme.colorScheme.onSurface
    val cardColor = MaterialTheme.colorScheme.surface

    Column(
        modifier = modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(24.dp),
            color = cardColor,
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
        ) {
            Column(
                modifier = Modifier.padding(vertical = 16.dp, horizontal = 12.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                BoxWithConstraints(
                    modifier = Modifier
                        .width(300.dp)
                        .height(250.dp)
                ) {
                    val wPx = constraints.maxWidth.toFloat()
                    val hPx = constraints.maxHeight.toFloat()

                    Canvas(modifier = Modifier.fillMaxSize()) {
                        val w = size.width
                        val h = size.height
                        val sw = 2.4.dp.toPx()
                        val stroke = Stroke(width = sw, cap = StrokeCap.Round, join = StrokeJoin.Round)

                        // Soft head oval
                        val headW = w * 0.46f
                        val headH = h * 0.58f
                        val headLeft = (w - headW) / 2f
                        val headTop = h * 0.12f
                        drawOval(
                            color = fillColor,
                            topLeft = Offset(headLeft, headTop),
                            size = Size(headW, headH)
                        )
                        drawOval(
                            color = lineColor,
                            topLeft = Offset(headLeft, headTop),
                            size = Size(headW, headH),
                            style = stroke
                        )

                        // Subtle ears (left/right)
                        val earW = w * 0.055f
                        val earH = h * 0.14f
                        val earY = headTop + headH * 0.40f
                        drawArc(
                            color = lineColor,
                            startAngle = 90f,
                            sweepAngle = 180f,
                            useCenter = false,
                            topLeft = Offset(headLeft - earW * 0.7f, earY),
                            size = Size(earW, earH),
                            style = stroke
                        )
                        drawArc(
                            color = lineColor,
                            startAngle = -90f,
                            sweepAngle = 180f,
                            useCenter = false,
                            topLeft = Offset(headLeft + headW - earW * 0.3f, earY),
                            size = Size(earW, earH),
                            style = stroke
                        )

                        // Gentle neck & shoulders curve
                        val neckPath = Path().apply {
                            moveTo(w * 0.41f, headTop + headH * 0.89f)
                            quadraticBezierTo(w * 0.41f, h * 0.83f, w * 0.25f, h * 0.94f)
                            moveTo(w * 0.59f, headTop + headH * 0.89f)
                            quadraticBezierTo(w * 0.59f, h * 0.83f, w * 0.75f, h * 0.94f)
                        }
                        drawPath(neckPath, color = lineColor, style = stroke)

                        // Gentle closed eyes / brow arcs for calm orientation
                        val eyeY = h * 0.47f
                        drawArc(
                            color = lineColor.copy(alpha = 0.45f),
                            startAngle = 20f,
                            sweepAngle = 140f,
                            useCenter = false,
                            topLeft = Offset(w * 0.33f, eyeY),
                            size = Size(w * 0.08f, h * 0.04f),
                            style = Stroke(width = 1.6.dp.toPx(), cap = StrokeCap.Round)
                        )
                        drawArc(
                            color = lineColor.copy(alpha = 0.45f),
                            startAngle = 20f,
                            sweepAngle = 140f,
                            useCenter = false,
                            topLeft = Offset(w * 0.59f, eyeY),
                            size = Size(w * 0.08f, h * 0.04f),
                            style = Stroke(width = 1.6.dp.toPx(), cap = StrokeCap.Round)
                        )

                        // Both-sides highlight halo if BOTH_SIDES selected
                        if (recent == HeadRegion.BOTH_SIDES) {
                            drawCircle(
                                color = accentColor.copy(alpha = 0.22f),
                                radius = w * 0.10f,
                                center = Offset(w * 0.24f, h * 0.45f)
                            )
                            drawCircle(
                                color = accentColor.copy(alpha = 0.22f),
                                radius = w * 0.10f,
                                center = Offset(w * 0.76f, h * 0.45f)
                            )
                        }
                    }

                    // 52dp+ tappable nodes placed over the head outline
                    val touchSize = 52.dp
                    val touchPx = with(androidx.compose.ui.platform.LocalDensity.current) { touchSize.toPx() }
                    headNodes.forEach { node ->
                        val selected = recent == node.region ||
                            (recent == HeadRegion.BOTH_SIDES && (node.region == HeadRegion.LEFT_SIDE || node.region == HeadRegion.RIGHT_SIDE))
                        val nodeBg by animateColorAsState(
                            targetValue = if (selected) accentColor.copy(alpha = 0.34f) else cardColor.copy(alpha = 0.72f),
                            animationSpec = tween(260, easing = FastOutSlowInEasing),
                            label = "headNodeBg"
                        )
                        val nodeBorder by animateColorAsState(
                            targetValue = if (selected) accentColor else lineColor,
                            animationSpec = tween(260, easing = FastOutSlowInEasing),
                            label = "headNodeBorder"
                        )
                        Box(
                            modifier = Modifier
                                .offset {
                                    IntOffset(
                                        (node.xFrac * wPx - touchPx / 2f).roundToInt(),
                                        (node.yFrac * hPx - touchPx / 2f).roundToInt()
                                    )
                                }
                                .size(touchSize)
                                .clip(CircleShape)
                                .clickable(
                                    interactionSource = remember { MutableInteractionSource() },
                                    indication = null,
                                    role = Role.Button,
                                    onClickLabel = node.region.label
                                ) {
                                    recent = node.region
                                    onRegion(node.region)
                                }
                                .semantics { contentDescription = "Pain area: ${node.region.label}" },
                            contentAlignment = Alignment.Center
                        ) {
                            Surface(
                                modifier = Modifier.size(32.dp),
                                shape = CircleShape,
                                color = nodeBg,
                                border = BorderStroke(if (selected) 2.dp else 1.2.dp, nodeBorder)
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Text(
                                        text = node.shortTag,
                                        style = MaterialTheme.typography.labelSmall,
                                        color = textColor,
                                        textAlign = TextAlign.Center
                                    )
                                }
                            }
                        }
                    }
                }

                Spacer(Modifier.height(6.dp))
                Text(
                    text = recent?.let { "Marked: ${it.label}" } ?: "Tap the head or a button below",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        // Full 10-region calm tap grid (always 52dp+ tall, covers Back of head & Both sides too)
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            HeadRegion.values().toList().chunked(2).forEach { row ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    row.forEach { region ->
                        val selected = recent == region
                        val container by animateColorAsState(
                            targetValue = if (selected) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surface,
                            animationSpec = tween(250, easing = FastOutSlowInEasing),
                            label = "regionTileBg"
                        )
                        Surface(
                            onClick = {
                                recent = region
                                onRegion(region)
                            },
                            modifier = Modifier
                                .weight(1f)
                                .heightIn(min = 52.dp),
                            shape = RoundedCornerShape(18.dp),
                            color = container,
                            border = BorderStroke(
                                width = if (selected) 1.5.dp else 1.dp,
                                color = if (selected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outlineVariant
                            )
                        ) {
                            Box(
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 12.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = region.label,
                                    style = MaterialTheme.typography.labelLarge,
                                    color = MaterialTheme.colorScheme.onSurface,
                                    textAlign = TextAlign.Center
                                )
                            }
                        }
                    }
                    if (row.size == 1) Spacer(Modifier.weight(1f))
                }
            }
        }
    }
}
