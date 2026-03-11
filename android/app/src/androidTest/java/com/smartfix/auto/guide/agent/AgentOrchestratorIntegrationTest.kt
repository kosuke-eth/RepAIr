package com.smartfix.auto.guide.agent

import com.smartfix.auto.guide.domain.model.*
import com.smartfix.auto.guide.domain.usecase.*
import com.smartfix.auto.guide.voice.VoiceCommand
import kotlinx.coroutines.test.runTest
import org.junit.Assert.*
import org.junit.Before
import org.junit.Test

/**
 * Integration test: Voice command → Agent pipeline → State update.
 * Tests the full agent chain without Orchestrator's async dispatch
 * to avoid SharedFlow timing issues.
 */
class AgentOrchestratorIntegrationTest {

    private lateinit var guideAgent: GuideAgent
    private lateinit var safetyAgent: SafetyAgent
    private lateinit var stateHolder: AgentStateHolder

    private val testProcedure = RepairProcedure(
        id = "test-oil-change",
        vehicleModel = "Test Car 2024",
        procedureType = ProcedureType.OIL_CHANGE,
        title = "テストオイル交換",
        estimatedMinutes = 30,
        steps = listOf(
            ProcedureStep(
                stepNumber = 1,
                stepType = StepType.DISASSEMBLY,
                instruction = "ジャッキアップする",
                dangerLevel = DangerLevel.WARNING
            ),
            ProcedureStep(
                stepNumber = 2,
                stepType = StepType.PART_REMOVAL,
                instruction = "ドレンボルトを外す",
                dangerLevel = DangerLevel.CAUTION,
                torqueSpec = TorqueSpec(valueNm = 35.0f, toleranceNm = 5.0f)
            ),
            ProcedureStep(
                stepNumber = 3,
                stepType = StepType.REPLACEMENT,
                instruction = "新しいオイルフィルターを取り付ける",
                dangerLevel = DangerLevel.NONE
            )
        ),
        safetyRules = listOf(
            SafetyRule(
                ruleId = "hot-engine",
                severity = DangerLevel.DANGER,
                alertMessage = "高温注意！",
                appliesToSteps = listOf(1, 2)
            )
        )
    )

    @Before
    fun setup() {
        stateHolder = AgentStateHolder()
        guideAgent = GuideAgent(
            advanceStepUseCase = AdvanceStepUseCase(),
            retreatStepUseCase = RetreatStepUseCase(),
            checkCompletionUseCase = CheckCompletionUseCase(),
            getOverlayDataUseCase = GetOverlayDataUseCase(),
            stateHolder = stateHolder
        )
        safetyAgent = SafetyAgent(
            evaluateSafetyUseCase = EvaluateSafetyUseCase(),
            stateHolder = stateHolder
        )
        stateHolder.updateProcedure(testProcedure)
    }

    @Test
    fun stepAdvanceUpdatesState() = runTest {
        val msg = AgentMessage.VoiceCommandReceived(VoiceCommand.Next)
        val result = guideAgent.handleMessage(msg)

        assertTrue("Should produce StepAdvanced", result is AgentMessage.StepAdvanced)
        assertEquals(1, stateHolder.currentState.currentStepIndex)
    }

    @Test
    fun safetyAgentReactsToStepAdvance() = runTest {
        // Advance to step 2 (has safety rules for steps 1,2)
        val advanceResult = guideAgent.handleMessage(
            AgentMessage.VoiceCommandReceived(VoiceCommand.Next)
        )
        assertTrue(advanceResult is AgentMessage.StepAdvanced)

        // SafetyAgent evaluates the step advance
        val safetyResult = safetyAgent.handleMessage(advanceResult!!)
        assertTrue("Should produce SafetyAlert", safetyResult is AgentMessage.SafetyAlert)

        val alert = safetyResult as AgentMessage.SafetyAlert
        assertTrue(alert.rules.isNotEmpty())
        assertTrue(stateHolder.currentState.activeSafetyAlerts.isNotEmpty())
    }

    @Test
    fun stepRetreatAtBeginningProducesError() = runTest {
        val result = guideAgent.handleMessage(
            AgentMessage.VoiceCommandReceived(VoiceCommand.Back)
        )
        assertTrue("Should be ErrorOccurred at beginning", result is AgentMessage.ErrorOccurred)
    }

    @Test
    fun repeatCommandProducesInstructionReadout() = runTest {
        val result = guideAgent.handleMessage(
            AgentMessage.VoiceCommandReceived(VoiceCommand.RepeatInstruction)
        )
        assertTrue(result is AgentMessage.InstructionReadout)
        val readout = result as AgentMessage.InstructionReadout
        assertTrue(readout.text.contains("ジャッキアップ"))
    }

    @Test
    fun fullStepProgressionFlow() = runTest {
        // Step 1 → 2
        guideAgent.handleMessage(AgentMessage.VoiceCommandReceived(VoiceCommand.Next))
        assertEquals(1, stateHolder.currentState.currentStepIndex)

        // Step 2 → 3
        guideAgent.handleMessage(AgentMessage.VoiceCommandReceived(VoiceCommand.Next))
        assertEquals(2, stateHolder.currentState.currentStepIndex)

        // Step 3 → Complete
        val result = guideAgent.handleMessage(
            AgentMessage.VoiceCommandReceived(VoiceCommand.Next)
        )
        assertTrue("Should complete procedure", result is AgentMessage.ProcedureCompleted)
        assertTrue(stateHolder.currentState.isProcedureComplete)
    }

    @Test
    fun returnToDiagnosisCommand() = runTest {
        val result = guideAgent.handleMessage(
            AgentMessage.VoiceCommandReceived(VoiceCommand.ReturnToDiagnosis)
        )
        assertTrue(result is AgentMessage.ReturnToDiagnosis)
    }

    @Test
    fun confirmCommandMarksStepComplete() = runTest {
        val result = guideAgent.handleMessage(
            AgentMessage.VoiceCommandReceived(VoiceCommand.Confirm)
        )
        assertTrue(result is AgentMessage.StepCompletionConfirmed)
        assertTrue(stateHolder.currentState.isStepCompleted)
    }

    @Test
    fun safetyProhibitionBlocksProgression() = runTest {
        // Add a procedure with prohibition rule
        val procedureWithProhibition = testProcedure.copy(
            safetyRules = listOf(
                SafetyRule(
                    ruleId = "prohibition-test",
                    severity = DangerLevel.DANGER,
                    alertMessage = "禁止操作",
                    appliesToSteps = listOf(2),
                    isProhibition = true
                )
            )
        )
        stateHolder.updateProcedure(procedureWithProhibition)

        // Advance to step 2
        val advanceResult = guideAgent.handleMessage(
            AgentMessage.VoiceCommandReceived(VoiceCommand.Next)
        )
        assertTrue(advanceResult is AgentMessage.StepAdvanced)

        // Safety alert with prohibition
        val safetyResult = safetyAgent.handleMessage(advanceResult!!)
        assertTrue(safetyResult is AgentMessage.SafetyAlert)
        val alert = safetyResult as AgentMessage.SafetyAlert
        assertTrue(alert.rules.any { it.isProhibition })

        // GuideAgent handles the safety alert and blocks
        val blockResult = guideAgent.handleMessage(safetyResult)
        assertTrue(blockResult is AgentMessage.ErrorOccurred)
    }
}
