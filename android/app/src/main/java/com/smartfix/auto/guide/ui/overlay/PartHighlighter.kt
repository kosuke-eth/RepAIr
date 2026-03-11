package com.smartfix.auto.guide.ui.overlay

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.text.TextMeasurer
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.drawText
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.rememberTextMeasurer
import androidx.compose.ui.unit.sp
import com.smartfix.auto.guide.domain.model.AnchorType
import com.smartfix.auto.guide.domain.model.AnimationType
import com.smartfix.auto.guide.domain.model.OverlayAnchor
import com.smartfix.auto.guide.domain.model.OverlayColor
import com.smartfix.auto.guide.ui.theme.SmartFixDangerRed
import com.smartfix.auto.guide.ui.theme.SmartFixPrimary
import com.smartfix.auto.guide.ui.theme.SmartFixWhite

/**
 * Draws overlay highlights on parts using Canvas.
 * Supports circles, arrows, labels and area outlines with animations.
 */
@Composable
fun PartHighlighter(
    overlayAnchors: List<OverlayAnchor>,
    modifier: Modifier = Modifier
) {
    val infiniteTransition = rememberInfiniteTransition(label = "partHighlight")

    // Pulse animation: scale oscillation
    val pulseScale by infiniteTransition.animateFloat(
        initialValue = 0.85f,
        targetValue = 1.15f,
        animationSpec = infiniteRepeatable(
            animation = tween(800, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "pulseScale"
    )

    // Blink animation: alpha oscillation
    val blinkAlpha by infiniteTransition.animateFloat(
        initialValue = 0.2f,
        targetValue = 1.0f,
        animationSpec = infiniteRepeatable(
            animation = tween(500, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "blinkAlpha"
    )

    // Rotate animation: continuous rotation
    val rotationDegrees by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            animation = tween(2000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "rotation"
    )

    val textMeasurer = rememberTextMeasurer()

    Canvas(modifier = modifier) {
        val canvasWidth = size.width
        val canvasHeight = size.height

        for (anchor in overlayAnchors) {
            val color = anchor.color.toComposeColor()
            val posX = anchor.relativePosition.x * canvasWidth
            val posY = anchor.relativePosition.y * canvasHeight

            // Compute effective alpha and scale based on animation type
            val effectiveAlpha = when (anchor.animationType) {
                AnimationType.BLINK -> blinkAlpha
                else -> 1f
            }
            val effectiveScale = when (anchor.animationType) {
                AnimationType.PULSE -> pulseScale
                else -> 1f
            }
            val effectiveRotation = when (anchor.animationType) {
                AnimationType.ROTATE_ARROW -> rotationDegrees
                else -> 0f
            }

            val drawColor = color.copy(alpha = effectiveAlpha)

            when (anchor.anchorType) {
                AnchorType.HIGHLIGHT_CIRCLE -> {
                    drawHighlightCircle(
                        center = Offset(posX, posY),
                        radius = 48f * effectiveScale,
                        color = drawColor
                    )
                }
                AnchorType.ARROW -> {
                    drawArrow(
                        tip = Offset(posX, posY),
                        color = drawColor,
                        rotation = effectiveRotation
                    )
                }
                AnchorType.LABEL -> {
                    drawLabelOverlay(
                        position = Offset(posX, posY),
                        label = anchor.label.orEmpty(),
                        color = drawColor,
                        textMeasurer = textMeasurer
                    )
                }
                AnchorType.AREA_OUTLINE -> {
                    drawAreaOutline(
                        center = Offset(posX, posY),
                        color = drawColor,
                        scale = effectiveScale
                    )
                }
            }
        }
    }
}

private fun OverlayColor.toComposeColor(): Color = when (this) {
    OverlayColor.ORANGE -> SmartFixPrimary
    OverlayColor.WHITE -> SmartFixWhite
    OverlayColor.RED -> SmartFixDangerRed
}

private fun DrawScope.drawHighlightCircle(
    center: Offset,
    radius: Float,
    color: Color
) {
    // Outer ring
    drawCircle(
        color = color,
        radius = radius,
        center = center,
        style = Stroke(width = 4f)
    )
    // Inner glow fill
    drawCircle(
        color = color.copy(alpha = color.alpha * 0.25f),
        radius = radius * 0.8f,
        center = center
    )
}

private fun DrawScope.drawArrow(
    tip: Offset,
    color: Color,
    rotation: Float
) {
    rotate(degrees = rotation, pivot = tip) {
        val arrowPath = Path().apply {
            // Arrow shaft from above pointing down to tip
            moveTo(tip.x, tip.y)
            lineTo(tip.x - 16f, tip.y - 48f)
            moveTo(tip.x, tip.y)
            lineTo(tip.x + 16f, tip.y - 48f)
            // Shaft line
            moveTo(tip.x, tip.y)
            lineTo(tip.x, tip.y - 64f)
        }
        drawPath(
            path = arrowPath,
            color = color,
            style = Stroke(width = 4f)
        )
    }
}

private fun DrawScope.drawLabelOverlay(
    position: Offset,
    label: String,
    color: Color,
    textMeasurer: TextMeasurer
) {
    if (label.isEmpty()) return

    val textLayoutResult = textMeasurer.measure(
        text = label,
        style = TextStyle(
            fontSize = 14.sp,
            fontWeight = FontWeight.Bold,
            color = color
        )
    )

    val padding = 8f
    val bgWidth = textLayoutResult.size.width + padding * 2
    val bgHeight = textLayoutResult.size.height + padding * 2

    // Background rectangle
    drawRect(
        color = Color(0xFF111827).copy(alpha = 0.85f),
        topLeft = Offset(position.x - padding, position.y - padding),
        size = Size(bgWidth, bgHeight)
    )

    drawText(
        textLayoutResult = textLayoutResult,
        topLeft = position
    )
}

private fun DrawScope.drawAreaOutline(
    center: Offset,
    color: Color,
    scale: Float
) {
    val halfWidth = 80f * scale
    val halfHeight = 60f * scale
    drawRect(
        color = color,
        topLeft = Offset(center.x - halfWidth, center.y - halfHeight),
        size = Size(halfWidth * 2, halfHeight * 2),
        style = Stroke(width = 3f)
    )
}
