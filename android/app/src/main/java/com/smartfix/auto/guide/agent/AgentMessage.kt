package com.smartfix.auto.guide.agent

import com.smartfix.auto.guide.domain.model.CompletionCheck
import com.smartfix.auto.guide.domain.model.OverlayAnchor
import com.smartfix.auto.guide.domain.model.ProcedureStep
import com.smartfix.auto.guide.domain.model.SafetyRule
import com.smartfix.auto.guide.voice.VoiceCommand

sealed class AgentMessage {
    data class StepAdvanced(val newStepIndex: Int, val step: ProcedureStep) : AgentMessage()
    data class StepRetreated(val newStepIndex: Int, val step: ProcedureStep) : AgentMessage()
    data class SafetyAlert(val rules: List<SafetyRule>) : AgentMessage()
    data class OverlayUpdate(val anchors: List<OverlayAnchor>) : AgentMessage()
    data class VoiceCommandReceived(val command: VoiceCommand) : AgentMessage()
    data class FreeQuestionReceived(val question: String) : AgentMessage()
    data class QaResponse(val answer: String) : AgentMessage()
    data class ProcedureCompleted(val procedureId: String) : AgentMessage()
    data class ReturnToDiagnosis(val reason: String) : AgentMessage()
    data class CompletionCheckRequired(val check: CompletionCheck) : AgentMessage()
    data object StepCompletionConfirmed : AgentMessage()
    data class InstructionReadout(val text: String) : AgentMessage()
    data class ErrorOccurred(val message: String) : AgentMessage()
}
