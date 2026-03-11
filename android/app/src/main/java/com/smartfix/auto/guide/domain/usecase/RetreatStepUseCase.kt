package com.smartfix.auto.guide.domain.usecase

import com.smartfix.auto.guide.domain.model.ProcedureStep
import javax.inject.Inject

class RetreatStepUseCase @Inject constructor() {

    operator fun invoke(
        currentStepIndex: Int,
        steps: List<ProcedureStep>
    ): Result {
        if (steps.isEmpty()) return Result.Error("手順が読み込まれていません")

        val prevIndex = currentStepIndex - 1
        if (prevIndex < 0) {
            return Result.AtBeginning
        }

        return Result.Retreated(prevIndex, steps[prevIndex])
    }

    sealed class Result {
        data class Retreated(val newIndex: Int, val step: ProcedureStep) : Result()
        data object AtBeginning : Result()
        data class Error(val message: String) : Result()
    }
}
