package com.smartfix.auto.guide.domain.model

import kotlinx.serialization.Serializable

@Serializable
enum class StepType {
    DISASSEMBLY,
    PART_REMOVAL,
    REPLACEMENT,
    FASTENING,
    LUBRICATION,
    REASSEMBLY,
    VERIFICATION
}
