package com.smartfix.auto.guide.domain.usecase

import com.smartfix.auto.guide.domain.model.SafetyRule
import javax.inject.Inject

class EvaluateSafetyUseCase @Inject constructor() {

    operator fun invoke(
        stepNumber: Int,
        safetyRules: List<SafetyRule>
    ): List<SafetyRule> {
        return safetyRules.filter { rule ->
            rule.appliesToSteps.contains(stepNumber)
        }.sortedByDescending { it.severity.ordinal }
    }
}
