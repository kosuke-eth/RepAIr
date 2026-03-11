package com.smartfix.auto.guide.ui.overlay

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Warning
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.smartfix.auto.guide.domain.model.DangerLevel
import com.smartfix.auto.guide.ui.components.ProgressBar
import com.smartfix.auto.guide.ui.theme.SmartFixDangerRed
import com.smartfix.auto.guide.ui.theme.SmartFixOrange
import com.smartfix.auto.guide.ui.theme.SmartFixPrimary
import com.smartfix.auto.guide.ui.theme.SmartFixSurface
import com.smartfix.auto.guide.ui.theme.SmartFixWarningAmber
import com.smartfix.auto.guide.ui.theme.SmartFixWhite

/**
 * HUD-style step instruction panel displayed at the bottom of the AR view.
 * Shows the current instruction, step progress, and cautions.
 */
@Composable
fun StepInstructionPanel(
    instruction: String,
    stepNumber: Int,
    totalSteps: Int,
    cautions: List<String>,
    dangerLevel: DangerLevel,
    modifier: Modifier = Modifier
) {
    val borderColor = when (dangerLevel) {
        DangerLevel.DANGER -> SmartFixDangerRed
        DangerLevel.WARNING -> SmartFixWarningAmber
        DangerLevel.CAUTION -> SmartFixOrange
        DangerLevel.NONE -> Color.Transparent
    }

    val panelShape = RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp)

    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(panelShape)
            .border(
                width = if (dangerLevel != DangerLevel.NONE) 2.dp else 1.dp,
                color = if (dangerLevel != DangerLevel.NONE) borderColor else SmartFixSurface,
                shape = panelShape
            )
            .background(SmartFixSurface.copy(alpha = 0.9f))
            .padding(16.dp)
    ) {
        // Progress bar
        ProgressBar(
            currentStep = stepNumber,
            totalSteps = totalSteps,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(12.dp))

        // Step number label
        Text(
            text = "Step $stepNumber / $totalSteps",
            color = SmartFixPrimary,
            fontSize = 14.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(8.dp))

        // Main instruction text
        Text(
            text = instruction,
            color = SmartFixWhite,
            fontSize = 18.sp,
            fontWeight = FontWeight.Medium,
            lineHeight = 24.sp
        )

        // Caution items
        if (cautions.isNotEmpty()) {
            Spacer(modifier = Modifier.height(12.dp))
            cautions.forEach { caution ->
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.padding(vertical = 2.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Warning,
                        contentDescription = null,
                        tint = SmartFixWarningAmber,
                        modifier = Modifier.height(16.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = caution,
                        color = SmartFixWarningAmber,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Normal
                    )
                }
            }
        }
    }
}
