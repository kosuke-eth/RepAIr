package com.smartfix.auto.guide.domain.usecase

import com.smartfix.auto.guide.domain.model.ProcedureStep
import javax.inject.Inject

class AdvanceStepUseCase @Inject constructor() {

    operator fun invoke(
        currentStepIndex: Int,
        steps: List<ProcedureStep>,
        isCurrentStepCompleted: Boolean
    ): Result {
        if (steps.isEmpty()) return Result.Error("手順が読み込まれていません")

        val currentStep = steps[currentStepIndex]
        if (currentStep.completionCheck?.requiresExplicitConfirmation == true && !isCurrentStepCompleted) {
            return Result.CompletionRequired(currentStep.completionCheck)
        }

        val nextIndex = currentStepIndex + 1
        if (nextIndex >= steps.size) {
            return Result.ProcedureComplete
        }

        return Result.Advanced(nextIndex, steps[nextIndex])
    }

    sealed class Result {
        data class Advanced(val newIndex: Int, val step: ProcedureStep) : Result()
        data class CompletionRequired(val check: com.smartfix.auto.guide.domain.model.CompletionCheck) : Result()
        data object ProcedureComplete : Result()
        data class Error(val message: String) : Result()
    }
}
