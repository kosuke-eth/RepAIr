package com.smartfix.auto.guide.domain.model

import kotlinx.serialization.Serializable

@Serializable
enum class DangerLevel {
    NONE,
    CAUTION,
    WARNING,
    DANGER
}
