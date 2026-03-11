package com.smartfix.auto.guide.ui.overlay

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.smartfix.auto.guide.domain.model.DangerLevel
import com.smartfix.auto.guide.domain.model.SafetyRule
import com.smartfix.auto.guide.ui.theme.SmartFixDangerRed
import com.smartfix.auto.guide.ui.theme.SmartFixOrange
import com.smartfix.auto.guide.ui.theme.SmartFixWarningAmber
import com.smartfix.auto.guide.ui.theme.SmartFixWhite

/**
 * Full-screen danger alert overlay with blinking animation.
 * Displays safety alerts categorized by severity.
 */
@Composable
fun DangerAlertOverlay(
    alerts: List<SafetyRule>,
    onDismiss: () -> Unit,
    modifier: Modifier = Modifier
) {
    val infiniteTransition = rememberInfiniteTransition(label = "dangerBlink")
    val blinkAlpha by infiniteTransition.animateFloat(
        initialValue = 0.6f,
        targetValue = 1.0f,
        animationSpec = infiniteRepeatable(
            animation = tween(400, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "alertBlink"
    )

    // Determine the highest severity for the background
    val maxSeverity = alerts.maxOfOrNull { it.severity } ?: DangerLevel.CAUTION
    val backgroundColor = when (maxSeverity) {
        DangerLevel.DANGER -> SmartFixDangerRed.copy(alpha = 0.85f)
        DangerLevel.WARNING -> SmartFixWarningAmber.copy(alpha = 0.85f)
        DangerLevel.CAUTION -> SmartFixOrange.copy(alpha = 0.85f)
        DangerLevel.NONE -> Color.Black.copy(alpha = 0.7f)
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(backgroundColor.copy(alpha = backgroundColor.alpha * blinkAlpha)),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier
                .fillMaxWidth()
                .padding(24.dp)
                .verticalScroll(rememberScrollState())
        ) {
            // Warning icon text
            Text(
                text = "\u26A0",
                fontSize = 64.sp,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Title
            Text(
                text = when (maxSeverity) {
                    DangerLevel.DANGER -> "DANGER / \u5371\u967A"
                    DangerLevel.WARNING -> "WARNING / \u8B66\u544A"
                    DangerLevel.CAUTION -> "CAUTION / \u6CE8\u610F"
                    DangerLevel.NONE -> ""
                },
                color = SmartFixWhite,
                fontSize = 32.sp,
                fontWeight = FontWeight.ExtraBold,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(24.dp))

            // Alert messages
            alerts.forEach { alert ->
                val alertBgColor = when (alert.severity) {
                    DangerLevel.DANGER -> SmartFixDangerRed.copy(alpha = 0.3f)
                    DangerLevel.WARNING -> SmartFixWarningAmber.copy(alpha = 0.3f)
                    DangerLevel.CAUTION -> SmartFixOrange.copy(alpha = 0.3f)
                    DangerLevel.NONE -> Color.Transparent
                }
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp)
                        .background(alertBgColor, RoundedCornerShape(8.dp))
                        .padding(12.dp)
                ) {
                    Text(
                        text = alert.alertMessage,
                        color = SmartFixWhite,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }

            Spacer(modifier = Modifier.height(32.dp))

            // Dismiss button (also dismissable by voice command "\u78BA\u8A8D")
            Button(
                onClick = onDismiss,
                colors = ButtonDefaults.buttonColors(
                    containerColor = SmartFixWhite,
                    contentColor = Color.Black
                ),
                shape = RoundedCornerShape(8.dp),
                modifier = Modifier
                    .fillMaxWidth(0.6f)
                    .height(48.dp)
            ) {
                Text(
                    text = "\u78BA\u8A8D / Dismiss",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "\u97F3\u58F0\u3067\u300C\u78BA\u8A8D\u300D\u3068\u8A00\u3046\u3068\u9589\u3058\u307E\u3059",
                color = SmartFixWhite.copy(alpha = 0.7f),
                fontSize = 12.sp,
                textAlign = TextAlign.Center
            )
        }
    }
}
