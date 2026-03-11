package com.smartfix.auto.guide.domain.model

import kotlinx.serialization.Serializable

@Serializable
data class Part(
    val partId: String,
    val name: String,
    val partNumber: String = "",
    val description: String = "",
    val location: String = ""
)
