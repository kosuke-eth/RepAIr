package com.smartfix.auto.guide.agent

import android.util.Log
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.launch
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AgentOrchestrator @Inject constructor(
    private val safetyAgent: SafetyAgent,
    private val guideAgent: GuideAgent,
    private val navigationAgent: NavigationAgent,
    private val qaAgent: QaAgent,
    private val scope: CoroutineScope
) {
    private val _messageFlow = MutableSharedFlow<AgentMessage>(
        replay = 0,
        extraBufferCapacity = 64
    )
    val messageFlow: SharedFlow<AgentMessage> = _messageFlow.asSharedFlow()

    /**
     * Ordered list of agents. SafetyAgent is evaluated before GuideAgent
     * to ensure safety rules are checked prior to step progression.
     */
    private val agents: List<Agent> = listOf(
        safetyAgent,
        guideAgent,
        navigationAgent,
        qaAgent
    )

    init {
        scope.launch {
            _messageFlow.collect { message ->
                handleMessage(message)
            }
        }
    }

    fun dispatch(message: AgentMessage) {
        Log.d("SmartFix", "Orchestrator dispatch: $message")
        scope.launch {
            _messageFlow.emit(message)
        }
    }

    private suspend fun handleMessage(message: AgentMessage) {
        Log.d("SmartFix", "Orchestrator handleMessage: $message")
        for (agent in agents) {
            val response = agent.handleMessage(message)
            if (response != null) {
                Log.d("SmartFix", "Agent ${agent::class.simpleName} responded: $response")
                // Re-dispatch the response so other agents can react
                _messageFlow.emit(response)
            }
        }
    }

    suspend fun loadProcedure(procedureId: String) {
        val result = navigationAgent.loadProcedure(procedureId)
        _messageFlow.emit(result)
    }
}
