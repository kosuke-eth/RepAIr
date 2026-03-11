package com.smartfix.auto.guide.domain.model

import kotlinx.serialization.Serializable

@Serializable
data class SafetyRule(
    val ruleId: String,
    val severity: DangerLevel,
    val condition: String = "",
    val alertMessage: String,
    val appliesToSteps: List<Int> = emptyList(),
    val isProhibition: Boolean = false
)
