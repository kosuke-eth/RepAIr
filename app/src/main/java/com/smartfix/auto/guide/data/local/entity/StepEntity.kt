package com.smartfix.auto.guide.data.local.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "steps",
    foreignKeys = [
        ForeignKey(
            entity = ProcedureEntity::class,
            parentColumns = ["id"],
            childColumns = ["procedureId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index("procedureId")]
)
data class StepEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val procedureId: String,
    val stepNumber: Int,
    val stepType: String,
    val instruction: String,
    val detailedInstruction: String?,
    val cautionsJson: String,
    val torqueSpecJson: String?,
    val overlayAnchorsJson: String,
    val mediaAssetsJson: String,
    val completionCheckJson: String?,
    val dangerLevel: String,
    val partRemovalOrder: Int?
)
