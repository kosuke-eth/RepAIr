package com.smartfix.auto.guide.agent

import com.smartfix.auto.guide.network.ConnectivityChecker
import com.smartfix.auto.guide.network.LlmApiClient
import com.smartfix.auto.guide.network.LlmRequest
import com.smartfix.auto.guide.network.QaContext
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class QaAgent @Inject constructor(
    private val llmApiClient: LlmApiClient,
    private val connectivityChecker: ConnectivityChecker,
    private val stateHolder: AgentStateHolder
) : Agent {

    override suspend fun handleMessage(message: AgentMessage): AgentMessage? {
        return when (message) {
            is AgentMessage.FreeQuestionReceived -> handleQuestion(message.question)
            else -> null
        }
    }

    private suspend fun handleQuestion(question: String): AgentMessage {
        if (!connectivityChecker.isOnline()) {
            return AgentMessage.ErrorOccurred("オフラインのため質問に回答できません。インターネット接続を確認してください。")
        }

        stateHolder.setProcessingQuestion(true)

        return try {
            val context = buildQaContext()
            val request = LlmRequest(
                question = question,
                context = context
            )

            val result = llmApiClient.askQuestion(request)
            result.fold(
                onSuccess = { response ->
                    AgentMessage.QaResponse(response.answer)
                },
                onFailure = { error ->
                    AgentMessage.ErrorOccurred("質問への回答中にエラーが発生しました: ${error.message}")
                }
            )
        } finally {
            stateHolder.setProcessingQuestion(false)
        }
    }

    private fun buildQaContext(): QaContext {
        val state = stateHolder.currentState
        val procedure = state.currentProcedure
        val steps = procedure?.steps ?: emptyList()
        val currentStep = steps.getOrNull(state.currentStepIndex)
        val previousStep = steps.getOrNull(state.currentStepIndex - 1)
        val nextStep = steps.getOrNull(state.currentStepIndex + 1)

        return QaContext(
            procedureTitle = procedure?.title ?: "",
            vehicleModel = procedure?.vehicleModel ?: "",
            currentStepNumber = state.currentStepIndex + 1,
            currentInstruction = currentStep?.instruction ?: "",
            previousInstruction = previousStep?.instruction,
            nextInstruction = nextStep?.instruction,
            safetyWarnings = state.activeSafetyAlerts.map { it.alertMessage },
            requiredTools = procedure?.requiredTools ?: emptyList()
        )
    }
}
