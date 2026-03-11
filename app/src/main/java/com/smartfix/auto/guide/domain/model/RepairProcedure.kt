package com.smartfix.auto.guide.domain.model

import kotlinx.serialization.Serializable

@Serializable
data class RepairProcedure(
    val id: String,
    val vehicleModel: String,
    val procedureType: ProcedureType,
    val title: String,
    val estimatedMinutes: Int,
    val steps: List<ProcedureStep>,
    val requiredTools: List<String> = emptyList(),
    val safetyRules: List<SafetyRule> = emptyList()
)
