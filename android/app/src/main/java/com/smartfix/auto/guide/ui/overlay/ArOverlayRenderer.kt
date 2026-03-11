package com.smartfix.auto.guide.ui.overlay

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.smartfix.auto.guide.domain.model.ProcedureStep
import com.smartfix.auto.guide.domain.model.SafetyRule

/**
 * Main AR overlay composable that composites all overlay elements
 * on top of the camera preview.
 */
@Composable
fun ArOverlayRenderer(
    currentStep: ProcedureStep,
    totalSteps: Int,
    safetyAlerts: List<SafetyRule>,
    zoomLevel: Float,
    showDiagram: Boolean,
    onDismissAlert: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier.fillMaxSize()
    ) {
        // Layer 1: Part highlighters drawn on the AR canvas
        if (currentStep.overlayAnchors.isNotEmpty()) {
            PartHighlighter(
                overlayAnchors = currentStep.overlayAnchors,
                modifier = Modifier.fillMaxSize()
            )
        }

        // Layer 2: Torque display (bottom-center area)
        TorqueDisplayOverlay(
            torqueSpec = currentStep.torqueSpec,
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 140.dp)
        )

        // Layer 3: Step instruction panel (bottom of screen)
        StepInstructionPanel(
            instruction = currentStep.instruction,
            stepNumber = currentStep.stepNumber,
            totalSteps = totalSteps,
            cautions = currentStep.cautions,
            dangerLevel = currentStep.dangerLevel,
            modifier = Modifier.align(Alignment.BottomCenter)
        )

        // Layer 4: Diagram viewer (centered, shown on demand)
        DiagramViewer(
            mediaAssets = currentStep.mediaAssets,
            isVisible = showDiagram,
            zoomLevel = zoomLevel,
            modifier = Modifier.align(Alignment.Center)
        )

        // Layer 5: Danger alerts (topmost, modal-like)
        if (safetyAlerts.isNotEmpty()) {
            DangerAlertOverlay(
                alerts = safetyAlerts,
                onDismiss = onDismissAlert,
                modifier = Modifier.fillMaxSize()
            )
        }
    }
}
