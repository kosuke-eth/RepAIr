package com.smartfix.auto.guide.data.repository

import com.smartfix.auto.guide.data.asset.ProcedureJsonParser
import com.smartfix.auto.guide.data.local.db.ProcedureDao
import com.smartfix.auto.guide.data.local.mapper.EntityMapper
import com.smartfix.auto.guide.domain.model.RepairProcedure
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ProcedureRepositoryImpl @Inject constructor(
    private val procedureDao: ProcedureDao,
    private val jsonParser: ProcedureJsonParser
) : ProcedureRepository {

    override fun getAllProcedures(): Flow<List<RepairProcedure>> {
        return procedureDao.getAllProcedures().map { entities ->
            entities.map { entity ->
                val steps = procedureDao.getStepsForProcedure(entity.id)
                EntityMapper.toDomainProcedure(entity, steps)
            }
        }
    }

    override suspend fun getProcedureById(id: String): RepairProcedure? {
        val entity = procedureDao.getProcedureById(id) ?: return null
        val steps = procedureDao.getStepsForProcedure(id)
        return EntityMapper.toDomainProcedure(entity, steps)
    }

    override suspend fun saveProcedure(procedure: RepairProcedure) {
        val procedureEntity = EntityMapper.toProcedureEntity(procedure)
        val stepEntities = EntityMapper.toStepEntities(procedure.id, procedure.steps)
        procedureDao.insertProcedureWithSteps(procedureEntity, stepEntities)
    }

    override suspend fun deleteProcedure(id: String) {
        procedureDao.deleteProcedure(id)
    }

    override suspend fun loadFromAssets(): List<RepairProcedure> {
        return jsonParser.listProcedureFiles().map { fileName ->
            jsonParser.parseFromAssets(fileName)
        }
    }

    override suspend fun initializeIfEmpty() {
        if (procedureDao.getProcedureCount() == 0) {
            loadFromAssets().forEach { procedure ->
                saveProcedure(procedure)
            }
        }
    }
}
