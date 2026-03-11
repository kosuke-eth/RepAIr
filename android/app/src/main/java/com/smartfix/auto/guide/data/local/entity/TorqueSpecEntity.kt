package com.smartfix.auto.guide.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "torque_specs")
data class TorqueSpecEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val valueNm: Float,
    val toleranceNm: Float,
    val direction: String,
    val angularInstruction: String?
)
