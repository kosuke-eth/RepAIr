package com.smartfix.auto.guide.domain.usecase

import com.smartfix.auto.guide.domain.model.CheckType
import com.smartfix.auto.guide.domain.model.CompletionCheck
import com.smartfix.auto.guide.domain.model.DangerLevel
import com.smartfix.auto.guide.domain.model.ProcedureStep
import com.smartfix.auto.guide.domain.model.StepType
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

class AdvanceStepUseCaseTest {

    private lateinit var useCase: AdvanceStepUseCase

    private val sampleSteps = listOf(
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
            dangerLevel = DangerLevel.NONE,
            completionCheck = CompletionCheck(
                checkType = CheckType.VISUAL_CONFIRM,
                description = "確認",
                requiresExplicitConfirmation = true
            )
        ),
        ProcedureStep(
            stepNumber = 3,
            stepType = StepType.REASSEMBLY,
            instruction = "ステップ3",
            dangerLevel = DangerLevel.NONE
        )
    )

    @Before
    fun setup() {
        useCase = AdvanceStepUseCase()
    }

    @Test
    fun `advances to next step`() {
        val result = useCase(0, sampleSteps, false)
        assertTrue(result is AdvanceStepUseCase.Result.Advanced)
        assertEquals(1, (result as AdvanceStepUseCase.Result.Advanced).newIndex)
    }

    @Test
    fun `returns procedure complete at last step`() {
        val result = useCase(2, sampleSteps, false)
        assertTrue(result is AdvanceStepUseCase.Result.ProcedureComplete)
    }

    @Test
    fun `requires completion check when not completed`() {
        val result = useCase(1, sampleSteps, false)
        assertTrue(result is AdvanceStepUseCase.Result.CompletionRequired)
    }

    @Test
    fun `advances past step with completion check when completed`() {
        val result = useCase(1, sampleSteps, true)
        assertTrue(result is AdvanceStepUseCase.Result.Advanced)
        assertEquals(2, (result as AdvanceStepUseCase.Result.Advanced).newIndex)
    }

    @Test
    fun `returns error for empty steps`() {
        val result = useCase(0, emptyList(), false)
        assertTrue(result is AdvanceStepUseCase.Result.Error)
    }
}
