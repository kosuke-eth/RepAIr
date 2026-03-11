package com.smartfix.auto.guide.agent

import com.smartfix.auto.guide.domain.model.*
import com.smartfix.auto.guide.domain.usecase.AdvanceStepUseCase
import com.smartfix.auto.guide.domain.usecase.CheckCompletionUseCase
import com.smartfix.auto.guide.domain.usecase.GetOverlayDataUseCase
import com.smartfix.auto.guide.domain.usecase.RetreatStepUseCase
import com.smartfix.auto.guide.voice.VoiceCommand
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

class GuideAgentTest {

    private lateinit var guideAgent: GuideAgent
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
                dangerLevel = DangerLevel.NONE
            ),
            ProcedureStep(
                stepNumber = 2,
                stepType = StepType.PART_REMOVAL,
                instruction = "ステップ2",
                dangerLevel = DangerLevel.NONE
            ),
            ProcedureStep(
                stepNumber = 3,
                stepType = StepType.REASSEMBLY,
                instruction = "ステップ3",
                dangerLevel = DangerLevel.NONE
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
        stateHolder.updateProcedure(sampleProcedure)
    }

    @Test
    fun `handles next command and advances step`() = runTest {
        val result = guideAgent.handleMessage(
            AgentMessage.VoiceCommandReceived(VoiceCommand.Next)
        )
        assertTrue(result is AgentMessage.StepAdvanced)
        assertTrue(stateHolder.currentState.currentStepIndex == 1)
    }

    @Test
    fun `handles back command at first step`() = runTest {
        val result = guideAgent.handleMessage(
            AgentMessage.VoiceCommandReceived(VoiceCommand.Back)
        )
        // At step 0, going back should produce an error (at beginning)
        assertTrue(result is AgentMessage.ErrorOccurred)
    }

    @Test
    fun `handles back command after advancing`() = runTest {
        // Advance first
        guideAgent.handleMessage(AgentMessage.VoiceCommandReceived(VoiceCommand.Next))
        // Now retreat
        val result = guideAgent.handleMessage(
            AgentMessage.VoiceCommandReceived(VoiceCommand.Back)
        )
        assertTrue(result is AgentMessage.StepRetreated)
        assertTrue(stateHolder.currentState.currentStepIndex == 0)
    }

    @Test
    fun `handles repeat command`() = runTest {
        val result = guideAgent.handleMessage(
            AgentMessage.VoiceCommandReceived(VoiceCommand.RepeatInstruction)
        )
        assertTrue(result is AgentMessage.InstructionReadout)
        val readout = result as AgentMessage.InstructionReadout
        assertTrue(readout.text.contains("ステップ1"))
    }

    @Test
    fun `returns null for unhandled messages`() = runTest {
        val result = guideAgent.handleMessage(
            AgentMessage.FreeQuestionReceived("test question")
        )
        assertTrue(result == null)
    }
}
