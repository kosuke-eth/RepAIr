package com.smartfix.auto.guide.agent

import com.smartfix.auto.guide.domain.usecase.LoadProcedureUseCase
import com.smartfix.auto.guide.domain.usecase.ReturnToDiagnosisUseCase
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class NavigationAgent @Inject constructor(
    private val loadProcedureUseCase: LoadProcedureUseCase,
    private val returnToDiagnosisUseCase: ReturnToDiagnosisUseCase,
    private val stateHolder: AgentStateHolder
) : Agent {

    override suspend fun handleMessage(message: AgentMessage): AgentMessage? {
        return when (message) {
            is AgentMessage.ReturnToDiagnosis -> handleReturnToDiagnosis(message.reason)
            is AgentMessage.ProcedureCompleted -> handleProcedureCompleted(message.procedureId)
            else -> null
        }
    }

    suspend fun loadProcedure(procedureId: String): AgentMessage {
        val procedure = loadProcedureUseCase(procedureId)
            ?: return AgentMessage.ErrorOccurred("手順が見つかりません: $procedureId")

        stateHolder.updateProcedure(procedure)

        val firstStep = procedure.steps.firstOrNull()
            ?: return AgentMessage.ErrorOccurred("手順にステップがありません")

        return AgentMessage.StepAdvanced(0, firstStep)
    }

    private fun handleReturnToDiagnosis(reason: String): AgentMessage? {
        val state = stateHolder.currentState
        val procedure = state.currentProcedure ?: return null

        returnToDiagnosisUseCase(
            procedureId = procedure.id,
            currentStepNumber = state.currentStepIndex,
            reason = reason
        )

        stateHolder.reset()
        return null
    }

    private fun handleProcedureCompleted(procedureId: String): AgentMessage? {
        stateHolder.markProcedureComplete()
        return null
    }
}
