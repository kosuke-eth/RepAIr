package com.smartfix.auto.guide.domain.usecase

import javax.inject.Inject

class ReturnToDiagnosisUseCase @Inject constructor() {

    data class DiagnosisReturnData(
        val procedureId: String,
        val currentStepNumber: Int,
        val reason: String
    )

    operator fun invoke(
        procedureId: String,
        currentStepNumber: Int,
        reason: String = "ユーザーリクエスト"
    ): DiagnosisReturnData {
        return DiagnosisReturnData(
            procedureId = procedureId,
            currentStepNumber = currentStepNumber,
            reason = reason
        )
    }
}
