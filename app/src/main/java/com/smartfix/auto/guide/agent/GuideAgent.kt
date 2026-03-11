package com.smartfix.auto.guide.agent

import com.smartfix.auto.guide.domain.usecase.AdvanceStepUseCase
import com.smartfix.auto.guide.domain.usecase.CheckCompletionUseCase
import com.smartfix.auto.guide.domain.usecase.GetOverlayDataUseCase
import com.smartfix.auto.guide.domain.usecase.RetreatStepUseCase
import android.util.Log
import com.smartfix.auto.guide.voice.VoiceCommand
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class GuideAgent @Inject constructor(
    private val advanceStepUseCase: AdvanceStepUseCase,
    private val retreatStepUseCase: RetreatStepUseCase,
    private val checkCompletionUseCase: CheckCompletionUseCase,
    private val getOverlayDataUseCase: GetOverlayDataUseCase,
    private val stateHolder: AgentStateHolder
) : Agent {

    override suspend fun handleMessage(message: AgentMessage): AgentMessage? {
        Log.d("SmartFix", "GuideAgent received: $message")
        val result = when (message) {
            is AgentMessage.VoiceCommandReceived -> handleVoiceCommand(message.command)
            is AgentMessage.StepCompletionConfirmed -> handleStepConfirmed()
            is AgentMessage.SafetyAlert -> handleSafetyAlert(message)
            else -> null
        }
        Log.d("SmartFix", "GuideAgent result: $result, stepIndex=${stateHolder.currentState.currentStepIndex}")
        return result
    }

    private fun handleVoiceCommand(command: VoiceCommand): AgentMessage? {
        val state = stateHolder.currentState
        val procedure = state.currentProcedure ?: return AgentMessage.ErrorOccurred("手順が読み込まれていません")

        return when (command) {
            is VoiceCommand.Next -> advanceStep(state, procedure)
            is VoiceCommand.Back -> retreatStep(state, procedure)
            is VoiceCommand.RepeatInstruction -> repeatCurrentStep(state, procedure)
            is VoiceCommand.Confirm -> confirmStep(state, procedure)
            is VoiceCommand.ShowDiagram -> showDiagram(state, procedure)
            is VoiceCommand.ReturnToDiagnosis -> AgentMessage.ReturnToDiagnosis("音声コマンドによる診断画面復帰")
            else -> null
        }
    }

    private fun advanceStep(
        state: AgentState,
        procedure: com.smartfix.auto.guide.domain.model.RepairProcedure
    ): AgentMessage {
        val result = advanceStepUseCase(
            currentStepIndex = state.currentStepIndex,
            steps = procedure.steps,
            isCurrentStepCompleted = state.isStepCompleted
        )

        return when (result) {
            is AdvanceStepUseCase.Result.Advanced -> {
                stateHolder.updateStepIndex(result.newIndex)
                val step = result.step
                val overlayAnchors = getOverlayDataUseCase(step)

                // SafetyAgent will evaluate safety before this reaches UI.
                // Emit StepAdvanced so SafetyAgent and others can react.
                AgentMessage.StepAdvanced(result.newIndex, step)
            }
            is AdvanceStepUseCase.Result.CompletionRequired -> {
                AgentMessage.CompletionCheckRequired(result.check)
            }
            is AdvanceStepUseCase.Result.ProcedureComplete -> {
                stateHolder.markProcedureComplete()
                AgentMessage.ProcedureCompleted(procedure.id)
            }
            is AdvanceStepUseCase.Result.Error -> {
                AgentMessage.ErrorOccurred(result.message)
            }
        }
    }

    private fun retreatStep(
        state: AgentState,
        procedure: com.smartfix.auto.guide.domain.model.RepairProcedure
    ): AgentMessage {
        val result = retreatStepUseCase(
            currentStepIndex = state.currentStepIndex,
            steps = procedure.steps
        )

        return when (result) {
            is RetreatStepUseCase.Result.Retreated -> {
                stateHolder.updateStepIndex(result.newIndex)
                AgentMessage.StepRetreated(result.newIndex, result.step)
            }
            is RetreatStepUseCase.Result.AtBeginning -> {
                AgentMessage.ErrorOccurred("最初のステップです")
            }
            is RetreatStepUseCase.Result.Error -> {
                AgentMessage.ErrorOccurred(result.message)
            }
        }
    }

    private fun repeatCurrentStep(
        state: AgentState,
        procedure: com.smartfix.auto.guide.domain.model.RepairProcedure
    ): AgentMessage {
        val step = procedure.steps[state.currentStepIndex]
        val instruction = step.detailedInstruction ?: step.instruction
        return AgentMessage.InstructionReadout(instruction)
    }

    private fun confirmStep(
        state: AgentState,
        procedure: com.smartfix.auto.guide.domain.model.RepairProcedure
    ): AgentMessage? {
        val step = procedure.steps[state.currentStepIndex]
        val check = checkCompletionUseCase(step)
        return if (check != null) {
            stateHolder.markStepCompleted()
            AgentMessage.StepCompletionConfirmed
        } else {
            stateHolder.markStepCompleted()
            AgentMessage.StepCompletionConfirmed
        }
    }

    private fun showDiagram(
        state: AgentState,
        procedure: com.smartfix.auto.guide.domain.model.RepairProcedure
    ): AgentMessage {
        val step = procedure.steps[state.currentStepIndex]
        val overlayAnchors = getOverlayDataUseCase(step)
        return AgentMessage.OverlayUpdate(overlayAnchors)
    }

    private fun handleStepConfirmed(): AgentMessage? {
        stateHolder.markStepCompleted()
        return null
    }

    private fun handleSafetyAlert(alert: AgentMessage.SafetyAlert): AgentMessage? {
        stateHolder.updateSafetyAlerts(alert.rules)
        // Block step progression if any prohibition rules are active
        val hasProhibition = alert.rules.any { it.isProhibition }
        if (hasProhibition) {
            return AgentMessage.ErrorOccurred("安全上の禁止事項があります。ステップを進行できません。")
        }
        return null
    }
}
