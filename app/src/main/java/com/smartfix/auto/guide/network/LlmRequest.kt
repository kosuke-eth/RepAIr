package com.smartfix.auto.guide.network

import kotlinx.serialization.Serializable

@Serializable
data class LlmRequest(
    val question: String,
    val context: QaContext
)

@Serializable
data class QaContext(
    val procedureTitle: String,
    val vehicleModel: String,
    val currentStepNumber: Int,
    val currentInstruction: String,
    val previousInstruction: String? = null,
    val nextInstruction: String? = null,
    val safetyWarnings: List<String> = emptyList(),
    val requiredTools: List<String> = emptyList()
)
