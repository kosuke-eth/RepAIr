package com.smartfix.auto.guide.domain.usecase

import com.smartfix.auto.guide.domain.model.CompletionCheck
import com.smartfix.auto.guide.domain.model.ProcedureStep
import javax.inject.Inject

class CheckCompletionUseCase @Inject constructor() {

    operator fun invoke(step: ProcedureStep): CompletionCheck? {
        return step.completionCheck
    }
}
