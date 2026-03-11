package com.smartfix.auto.guide.domain.model

import kotlinx.serialization.Serializable

@Serializable
enum class RotationDirection {
    CLOCKWISE,
    COUNTER_CLOCKWISE
}

@Serializable
data class TorqueSpec(
    val valueNm: Float,
    val toleranceNm: Float = 0f,
    val direction: RotationDirection = RotationDirection.CLOCKWISE,
    val angularInstruction: String? = null
)
