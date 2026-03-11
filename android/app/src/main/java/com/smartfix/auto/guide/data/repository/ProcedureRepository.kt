package com.smartfix.auto.guide.data.repository

import com.smartfix.auto.guide.domain.model.RepairProcedure
import kotlinx.coroutines.flow.Flow

interface ProcedureRepository {
    fun getAllProcedures(): Flow<List<RepairProcedure>>
    suspend fun getProcedureById(id: String): RepairProcedure?
    suspend fun saveProcedure(procedure: RepairProcedure)
    suspend fun deleteProcedure(id: String)
    suspend fun loadFromAssets(): List<RepairProcedure>
    suspend fun initializeIfEmpty()
}
