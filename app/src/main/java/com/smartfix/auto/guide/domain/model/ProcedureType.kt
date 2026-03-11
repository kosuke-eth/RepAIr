package com.smartfix.auto.guide.domain.model

import kotlinx.serialization.Serializable

@Serializable
enum class ProcedureType {
    OIL_CHANGE,
    BRAKE_PAD,
    TIMING_BELT,
    BATTERY_REPLACEMENT,
    AIR_FILTER,
    SPARK_PLUG,
    COOLANT_FLUSH,
    LIGHT_REPLACEMENT,
    WIPER_REPLACEMENT,
    TIRE_ROTATION,
    OTHER
}
