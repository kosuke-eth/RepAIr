package com.smartfix.auto.guide.data.local.db

import androidx.room.Database
import androidx.room.RoomDatabase
import com.smartfix.auto.guide.data.local.entity.PartEntity
import com.smartfix.auto.guide.data.local.entity.ProcedureEntity
import com.smartfix.auto.guide.data.local.entity.SafetyRuleEntity
import com.smartfix.auto.guide.data.local.entity.StepEntity
import com.smartfix.auto.guide.data.local.entity.TorqueSpecEntity

@Database(
    entities = [
        ProcedureEntity::class,
        StepEntity::class,
        PartEntity::class,
        SafetyRuleEntity::class,
        TorqueSpecEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class SmartFixDatabase : RoomDatabase() {
    abstract fun procedureDao(): ProcedureDao
    abstract fun partDao(): PartDao
    abstract fun safetyRuleDao(): SafetyRuleDao
}
