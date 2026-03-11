package com.smartfix.auto.guide.agent

import com.smartfix.auto.guide.domain.model.RepairProcedure
import com.smartfix.auto.guide.domain.model.SafetyRule
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject
import javax.inject.Singleton

data class AgentState(
    val currentProcedure: RepairProcedure? = null,
    val currentStepIndex: Int = 0,
    val isStepCompleted: Boolean = false,
    val isProcedureComplete: Boolean = false,
    val activeSafetyAlerts: List<SafetyRule> = emptyList(),
    val isListening: Boolean = false,
    val isProcessingQuestion: Boolean = false
)

@Singleton
class AgentStateHolder @Inject constructor() {

    private val _state = MutableStateFlow(AgentState())
    val state: StateFlow<AgentState> = _state.asStateFlow()

    val currentState: AgentState get() = _state.value

    fun updateProcedure(procedure: RepairProcedure) {
        _state.update {
            it.copy(
                currentProcedure = procedure,
                currentStepIndex = 0,
                isStepCompleted = false,
                isProcedureComplete = false,
                activeSafetyAlerts = emptyList()
            )
        }
    }

    fun updateStepIndex(index: Int) {
        _state.update {
            it.copy(
                currentStepIndex = index,
                isStepCompleted = false
            )
        }
    }

    fun markStepCompleted() {
        _state.update { it.copy(isStepCompleted = true) }
    }

    fun markProcedureComplete() {
        _state.update { it.copy(isProcedureComplete = true) }
    }

    fun updateSafetyAlerts(rules: List<SafetyRule>) {
        _state.update { it.copy(activeSafetyAlerts = rules) }
    }

    fun setListening(listening: Boolean) {
        _state.update { it.copy(isListening = listening) }
    }

    fun setProcessingQuestion(processing: Boolean) {
        _state.update { it.copy(isProcessingQuestion = processing) }
    }

    fun reset() {
        _state.value = AgentState()
    }
}
