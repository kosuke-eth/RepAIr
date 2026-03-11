package com.smartfix.auto.guide.domain.usecase

import com.smartfix.auto.guide.domain.model.DangerLevel
import com.smartfix.auto.guide.domain.model.SafetyRule
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

class EvaluateSafetyUseCaseTest {

    private lateinit var useCase: EvaluateSafetyUseCase

    private val sampleRules = listOf(
        SafetyRule(
            ruleId = "hot-engine",
            severity = DangerLevel.DANGER,
            alertMessage = "高温注意",
            appliesToSteps = listOf(1, 2, 3)
        ),
        SafetyRule(
            ruleId = "jack-stand",
            severity = DangerLevel.WARNING,
            alertMessage = "ジャッキスタンド使用",
            appliesToSteps = listOf(1)
        ),
        SafetyRule(
            ruleId = "oil-disposal",
            severity = DangerLevel.CAUTION,
            alertMessage = "オイル廃棄注意",
            appliesToSteps = listOf(3, 4)
        )
    )

    @Before
    fun setup() {
        useCase = EvaluateSafetyUseCase()
    }

    @Test
    fun `returns rules for step 1`() {
        val result = useCase(1, sampleRules)
        assertEquals(2, result.size)
    }

    @Test
    fun `returns rules sorted by severity descending`() {
        val result = useCase(1, sampleRules)
        assertEquals(DangerLevel.DANGER, result[0].severity)
        assertEquals(DangerLevel.WARNING, result[1].severity)
    }

    @Test
    fun `returns rules for step 3`() {
        val result = useCase(3, sampleRules)
        assertEquals(2, result.size)
    }

    @Test
    fun `returns empty for step with no rules`() {
        val result = useCase(5, sampleRules)
        assertTrue(result.isEmpty())
    }

    @Test
    fun `returns empty for empty rules list`() {
        val result = useCase(1, emptyList())
        assertTrue(result.isEmpty())
    }
}
