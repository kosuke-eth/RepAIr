package com.smartfix.auto.guide.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "parts")
data class PartEntity(
    @PrimaryKey val partId: String,
    val name: String,
    val partNumber: String,
    val description: String,
    val location: String
)
