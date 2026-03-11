package com.smartfix.auto.guide.agent

import com.smartfix.auto.guide.domain.model.*
import com.smartfix.auto.guide.domain.usecase.EvaluateSafetyUseCase
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

class SafetyAgentTest {

    private lateinit var safetyAgent: SafetyAgent
    private lateinit var stateHolder: AgentStateHolder

    private val sampleProcedure = RepairProcedure(
        id = "test-procedure",
        vehicleModel = "Test Car",
        procedureType = ProcedureType.OIL_CHANGE,
        title = "テスト手順",
        estimatedMinutes = 30,
        steps = listOf(
            ProcedureStep(
                stepNumber = 1,
                stepType = StepType.DISASSEMBLY,
                instruction = "ステップ1",
                dangerLevel = DangerLevel.WARNING
            ),
            ProcedureStep(
                stepNumber = 2,
                stepType = StepType.PART_REMOVAL,
                instruction = "ステップ2",
                dangerLevel = DangerLevel.NONE
            )
        ),
        safetyRules = listOf(
            SafetyRule(
                ruleId = "hot-engine",
                severity = DangerLevel.DANGER,
                alertMessage = "高温注意！",
                appliesToSteps = listOf(1)
            ),
            SafetyRule(
                ruleId = "prohibition",
                severity = DangerLevel.DANGER,
                alertMessage = "禁止操作",
                appliesToSteps = listOf(1),
                isProhibition = true
            )
        )
    )

    @Before
    fun setup() {
        stateHolder = AgentStateHolder()
        safetyAgent = SafetyAgent(
            evaluateSafetyUseCase = EvaluateSafetyUseCase(),
            stateHolder = stateHolder
        )
        stateHolder.updateProcedure(sampleProcedure)
    }

    @Test
    fun `emits safety alert on step advance to dangerous step`() = runTest {
        val result = safetyAgent.handleMessage(
            AgentMessage.StepAdvanced(0, sampleProcedure.steps[0])
        )
        assertTrue(result is AgentMessage.SafetyAlert)
        val alert = result as AgentMessage.SafetyAlert
        assertTrue(alert.rules.isNotEmpty())
    }

    @Test
    fun `updates state with active safety alerts`() = runTest {
        safetyAgent.handleMessage(
            AgentMessage.StepAdvanced(0, sampleProcedure.steps[0])
        )
        assertTrue(stateHolder.currentState.activeSafetyAlerts.isNotEmpty())
    }

    @Test
    fun `returns null for safe step`() = runTest {
        val result = safetyAgent.handleMessage(
            AgentMessage.StepAdvanced(1, sampleProcedure.steps[1])
        )
        // Step 2 has no safety rules
        assertTrue(result == null || (result is AgentMessage.SafetyAlert && (result as AgentMessage.SafetyAlert).rules.isEmpty()))
    }

    @Test
    fun `ignores unrelated messages`() = runTest {
        val result = safetyAgent.handleMessage(
            AgentMessage.InstructionReadout("test")
        )
        assertTrue(result == null)
    }
}
