package com.smartfix.auto.guide.domain.model

import kotlinx.serialization.Serializable

@Serializable
data class ProcedureStep(
    val stepNumber: Int,
    val stepType: StepType,
    val instruction: String,
    val detailedInstruction: String? = null,
    val cautions: List<String> = emptyList(),
    val torqueSpec: TorqueSpec? = null,
    val overlayAnchors: List<OverlayAnchor> = emptyList(),
    val mediaAssets: List<MediaAsset> = emptyList(),
    val completionCheck: CompletionCheck? = null,
    val dangerLevel: DangerLevel = DangerLevel.NONE,
    val partRemovalOrder: Int? = null
)
