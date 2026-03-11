package com.smartfix.auto.guide.domain.model

import kotlinx.serialization.Serializable

@Serializable
enum class CheckType {
    VISUAL_CONFIRM,
    TORQUE_CONFIRM,
    VOICE_CONFIRM
}

@Serializable
data class CompletionCheck(
    val checkType: CheckType,
    val description: String,
    val requiresExplicitConfirmation: Boolean = true
)
