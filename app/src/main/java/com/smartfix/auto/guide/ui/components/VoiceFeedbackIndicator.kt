package com.smartfix.auto.guide.ui.components

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.MicOff
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.unit.dp
import com.smartfix.auto.guide.ui.theme.SmartFixPrimary
import com.smartfix.auto.guide.ui.theme.SmartFixSecondary
import com.smartfix.auto.guide.ui.theme.SmartFixWhite

/**
 * Voice input state indicator:
 * - Listening: pulsing blue circle with mic icon
 * - Processing: loading spinner
 * - Idle: dim mic icon
 */
@Composable
fun VoiceFeedbackIndicator(
    isListening: Boolean,
    isProcessing: Boolean,
    modifier: Modifier = Modifier
) {
    val infiniteTransition = rememberInfiniteTransition(label = "voicePulse")
    val pulseScale by infiniteTransition.animateFloat(
        initialValue = 1.0f,
        targetValue = 1.3f,
        animationSpec = infiniteRepeatable(
            animation = tween(600, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "micPulse"
    )

    Box(
        contentAlignment = Alignment.Center,
        modifier = modifier.size(56.dp)
    ) {
        when {
            isListening -> {
                // Pulsing blue circle background
                Box(
                    modifier = Modifier
                        .size(56.dp)
                        .scale(pulseScale)
                        .background(
                            color = SmartFixPrimary.copy(alpha = 0.3f),
                            shape = CircleShape
                        )
                )
                Box(
                    modifier = Modifier
                        .size(44.dp)
                        .background(
                            color = SmartFixPrimary,
                            shape = CircleShape
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Mic,
                        contentDescription = "Listening",
                        tint = SmartFixWhite,
                        modifier = Modifier.size(24.dp)
                    )
                }
            }
            isProcessing -> {
                CircularProgressIndicator(
                    color = SmartFixSecondary,
                    strokeWidth = 3.dp,
                    modifier = Modifier.size(40.dp)
                )
            }
            else -> {
                // Idle: dim mic icon
                Icon(
                    imageVector = Icons.Default.MicOff,
                    contentDescription = "Voice idle",
                    tint = SmartFixWhite.copy(alpha = 0.35f),
                    modifier = Modifier.size(28.dp)
                )
            }
        }
    }
}
