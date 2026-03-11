package com.smartfix.auto.guide.domain.usecase

import com.smartfix.auto.guide.data.repository.ProcedureRepository
import com.smartfix.auto.guide.domain.model.RepairProcedure
import javax.inject.Inject

class LoadProcedureUseCase @Inject constructor(
    private val repository: ProcedureRepository
) {
    suspend operator fun invoke(procedureId: String): RepairProcedure? {
        return repository.getProcedureById(procedureId)
    }
}
