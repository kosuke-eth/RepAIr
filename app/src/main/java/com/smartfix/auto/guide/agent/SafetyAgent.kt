package com.smartfix.auto.guide.agent

import com.smartfix.auto.guide.domain.usecase.EvaluateSafetyUseCase
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class SafetyAgent @Inject constructor(
    private val evaluateSafetyUseCase: EvaluateSafetyUseCase,
    private val stateHolder: AgentStateHolder
) : Agent {

    override suspend fun handleMessage(message: AgentMessage): AgentMessage? {
        return when (message) {
            is AgentMessage.StepAdvanced -> evaluateSafety(message.step.stepNumber)
            is AgentMessage.StepRetreated -> evaluateSafety(message.step.stepNumber)
            else -> null
        }
    }

    private fun evaluateSafety(stepNumber: Int): AgentMessage? {
        val state = stateHolder.currentState
        val procedure = state.currentProcedure ?: return null

        val applicableRules = evaluateSafetyUseCase(
            stepNumber = stepNumber,
            safetyRules = procedure.safetyRules
        )

        if (applicableRules.isEmpty()) {
            stateHolder.updateSafetyAlerts(emptyList())
            return null
        }

        stateHolder.updateSafetyAlerts(applicableRules)

        // If any prohibition rule exists, block progression
        val hasProhibition = applicableRules.any { it.isProhibition }
        if (hasProhibition) {
            return AgentMessage.SafetyAlert(applicableRules)
        }

        // For non-prohibition rules, still notify but allow progression
        return AgentMessage.SafetyAlert(applicableRules)
    }
}
