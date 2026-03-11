package com.smartfix.auto.guide.network

import kotlinx.serialization.Serializable

@Serializable
data class LlmResponse(
    val answer: String,
    val confidence: Float = 1.0f
)
