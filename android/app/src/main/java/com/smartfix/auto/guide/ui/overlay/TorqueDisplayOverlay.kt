package com.smartfix.auto.guide.ui.overlay

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.smartfix.auto.guide.domain.model.RotationDirection
import com.smartfix.auto.guide.domain.model.TorqueSpec
import com.smartfix.auto.guide.ui.theme.SmartFixPrimary
import com.smartfix.auto.guide.ui.theme.SmartFixSecondary
import com.smartfix.auto.guide.ui.theme.SmartFixSurface
import com.smartfix.auto.guide.ui.theme.SmartFixWhite
import androidx.compose.ui.text.font.FontWeight

/**
 * Displays torque specification overlay including value, tolerance,
 * rotation direction and optional angular instruction.
 */
@Composable
fun TorqueDisplayOverlay(
    torqueSpec: TorqueSpec?,
    modifier: Modifier = Modifier
) {
    if (torqueSpec == null) return

    val directionSymbol = when (torqueSpec.direction) {
        RotationDirection.CLOCKWISE -> "\u21BB"         // ↻
        RotationDirection.COUNTER_CLOCKWISE -> "\u21BA" // ↺
    }

    val directionLabel = when (torqueSpec.direction) {
        RotationDirection.CLOCKWISE -> "\u6642\u8A08\u56DE\u308A"
        RotationDirection.COUNTER_CLOCKWISE -> "\u53CD\u6642\u8A08\u56DE\u308A"
    }

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier
            .clip(RoundedCornerShape(12.dp))
            .background(SmartFixSurface.copy(alpha = 0.9f))
            .padding(horizontal = 20.dp, vertical = 12.dp)
    ) {
        // Torque value
        Row(
            verticalAlignment = Alignment.Bottom,
            horizontalArrangement = Arrangement.Center
        ) {
            Text(
                text = String.format("%.1f", torqueSpec.valueNm),
                color = SmartFixPrimary,
                fontSize = 36.sp,
                fontWeight = FontWeight.ExtraBold
            )
            Spacer(modifier = Modifier.width(4.dp))
            Text(
                text = "Nm",
                color = SmartFixSecondary,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(bottom = 4.dp)
            )
        }

        // Tolerance range
        if (torqueSpec.toleranceNm > 0f) {
            val low = torqueSpec.valueNm - torqueSpec.toleranceNm
            val high = torqueSpec.valueNm + torqueSpec.toleranceNm
            Text(
                text = "\u8A31\u5BB9\u7BC4\u56F2: ${String.format("%.1f", low)} \u2013 ${String.format("%.1f", high)} Nm",
                color = SmartFixWhite.copy(alpha = 0.8f),
                fontSize = 13.sp
            )
            Spacer(modifier = Modifier.height(4.dp))
        }

        // Rotation direction
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            Text(
                text = directionSymbol,
                color = SmartFixPrimary,
                fontSize = 24.sp
            )
            Spacer(modifier = Modifier.width(6.dp))
            Text(
                text = directionLabel,
                color = SmartFixWhite,
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium
            )
        }

        // Angular instruction (if provided)
        if (!torqueSpec.angularInstruction.isNullOrBlank()) {
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = torqueSpec.angularInstruction,
                color = SmartFixSecondary,
                fontSize = 14.sp,
                fontWeight = FontWeight.Normal
            )
        }
    }
}
