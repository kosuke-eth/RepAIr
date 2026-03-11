package com.smartfix.auto.guide

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.lifecycleScope
import com.smartfix.auto.guide.voice.VoiceCommand
import kotlinx.coroutines.launch
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.smartfix.auto.guide.agent.AgentMessage
import com.smartfix.auto.guide.agent.AgentOrchestrator
import com.smartfix.auto.guide.agent.AgentStateHolder
import com.smartfix.auto.guide.data.repository.ProcedureRepository
import com.smartfix.auto.guide.ui.components.VoiceFeedbackIndicator
import com.smartfix.auto.guide.ui.overlay.ArOverlayRenderer
import com.smartfix.auto.guide.ui.overlay.rememberZoomController
import com.smartfix.auto.guide.ui.theme.SmartFixBackground
import com.smartfix.auto.guide.ui.theme.SmartFixTheme
import com.smartfix.auto.guide.voice.VoiceCommandRecognizer
import com.smartfix.auto.guide.voice.VoiceFeedbackSpeaker
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    @Inject lateinit var orchestrator: AgentOrchestrator
    @Inject lateinit var stateHolder: AgentStateHolder
    @Inject lateinit var repository: ProcedureRepository
    @Inject lateinit var voiceRecognizer: VoiceCommandRecognizer
    @Inject lateinit var voiceSpeaker: VoiceFeedbackSpeaker

    // Debug receiver for simulating voice commands via adb
    private val debugReceiver = object : BroadcastReceiver() {
        override fun onReceive(context: Context?, intent: Intent?) {
            val cmd = intent?.getStringExtra("cmd") ?: return
            Log.d("SmartFix", "Debug command received: $cmd")
            val voiceCommand = when (cmd) {
                "next" -> VoiceCommand.Next
                "back" -> VoiceCommand.Back
                "repeat" -> VoiceCommand.RepeatInstruction
                "confirm" -> VoiceCommand.Confirm
                "diagram" -> VoiceCommand.ShowDiagram
                "zoom" -> VoiceCommand.Zoom
                "zoomout" -> VoiceCommand.ZoomOut
                "help" -> VoiceCommand.Help
                "return" -> VoiceCommand.ReturnToDiagnosis
                else -> return
            }
            orchestrator.dispatch(AgentMessage.VoiceCommandReceived(voiceCommand))
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Register debug receiver
        registerReceiver(
            debugReceiver,
            IntentFilter("com.smartfix.auto.guide.DEBUG_CMD"),
            RECEIVER_EXPORTED
        )

        // Load sample procedure data on startup
        lifecycleScope.launch {
            try {
                repository.initializeIfEmpty()
                val procedures = repository.loadFromAssets()
                if (procedures.isNotEmpty()) {
                    stateHolder.updateProcedure(procedures.first())
                    Log.d("SmartFix", "Loaded procedure: ${procedures.first().title}")
                }
            } catch (e: Exception) {
                Log.e("SmartFix", "Failed to load procedure", e)
            }
        }

        setContent {
            SmartFixTheme {
                RepairGuideScreen(
                    orchestrator = orchestrator,
                    stateHolder = stateHolder
                )
            }
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        unregisterReceiver(debugReceiver)
        voiceRecognizer.stopListening()
        voiceSpeaker.stop()
    }
}

@Composable
fun RepairGuideScreen(
    orchestrator: AgentOrchestrator,
    stateHolder: AgentStateHolder
) {
    val agentState by stateHolder.state.collectAsState()
    val zoomController = rememberZoomController()
    var showDiagram by remember { mutableStateOf(false) }
    var showDangerAlert by remember { mutableStateOf(false) }

    val procedure = agentState.currentProcedure
    val currentStep = procedure?.steps?.getOrNull(agentState.currentStepIndex)

    // Listen for diagram toggle and safety alerts
    LaunchedEffect(Unit) {
        orchestrator.messageFlow.collect { message ->
            when (message) {
                is AgentMessage.SafetyAlert -> showDangerAlert = true
                is AgentMessage.OverlayUpdate -> { /* handled by state */ }
                else -> {}
            }
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(SmartFixBackground)
    ) {
        if (procedure != null && currentStep != null) {
            // Main AR overlay (includes progress, torque, diagram, danger alerts)
            ArOverlayRenderer(
                currentStep = currentStep,
                totalSteps = procedure.steps.size,
                safetyAlerts = if (showDangerAlert) agentState.activeSafetyAlerts else emptyList(),
                zoomLevel = zoomController.zoomLevel,
                showDiagram = showDiagram,
                onDismissAlert = { showDangerAlert = false }
            )
        }

        // Voice feedback indicator (bottom-center)
        VoiceFeedbackIndicator(
            isListening = agentState.isListening,
            isProcessing = agentState.isProcessingQuestion,
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 24.dp)
        )
    }
}
