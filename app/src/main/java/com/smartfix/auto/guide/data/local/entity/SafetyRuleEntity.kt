package com.smartfix.auto.guide.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "safety_rules")
data class SafetyRuleEntity(
    @PrimaryKey val ruleId: String,
    val severity: String,
    val condition: String,
    val alertMessage: String,
    val appliesToStepsJson: String,
    val isProhibition: Boolean
)
