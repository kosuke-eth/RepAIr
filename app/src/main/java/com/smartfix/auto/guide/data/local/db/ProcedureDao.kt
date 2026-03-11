package com.smartfix.auto.guide.data.local.db

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import com.smartfix.auto.guide.data.local.entity.ProcedureEntity
import com.smartfix.auto.guide.data.local.entity.StepEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface ProcedureDao {

    @Query("SELECT * FROM procedures")
    fun getAllProcedures(): Flow<List<ProcedureEntity>>

    @Query("SELECT * FROM procedures WHERE id = :procedureId")
    suspend fun getProcedureById(procedureId: String): ProcedureEntity?

    @Query("SELECT * FROM steps WHERE procedureId = :procedureId ORDER BY stepNumber ASC")
    suspend fun getStepsForProcedure(procedureId: String): List<StepEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertProcedure(procedure: ProcedureEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertSteps(steps: List<StepEntity>)

    @Transaction
    suspend fun insertProcedureWithSteps(procedure: ProcedureEntity, steps: List<StepEntity>) {
        insertProcedure(procedure)
        insertSteps(steps)
    }

    @Query("DELETE FROM procedures WHERE id = :procedureId")
    suspend fun deleteProcedure(procedureId: String)

    @Query("SELECT COUNT(*) FROM procedures")
    suspend fun getProcedureCount(): Int
}
