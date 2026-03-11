package com.smartfix.auto.guide.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "procedures")
data class ProcedureEntity(
    @PrimaryKey val id: String,
    val vehicleModel: String,
    val procedureType: String,
    val title: String,
    val estimatedMinutes: Int,
    val requiredToolsJson: String,
    val safetyRulesJson: String
)
