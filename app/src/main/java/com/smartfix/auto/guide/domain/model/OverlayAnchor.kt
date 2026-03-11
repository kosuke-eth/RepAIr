package com.smartfix.auto.guide.domain.model

import kotlinx.serialization.Serializable

@Serializable
enum class AnchorType {
    HIGHLIGHT_CIRCLE,
    ARROW,
    LABEL,
    AREA_OUTLINE
}

@Serializable
enum class OverlayColor {
    ORANGE,
    WHITE,
    RED
}

@Serializable
enum class AnimationType {
    PULSE,
    BLINK,
    ROTATE_ARROW,
    NONE
}

@Serializable
data class Vector3(
    val x: Float = 0f,
    val y: Float = 0f,
    val z: Float = 0f
)

@Serializable
data class OverlayAnchor(
    val anchorId: String = "",
    val anchorType: AnchorType,
    val relativePosition: Vector3 = Vector3(),
    val color: OverlayColor = OverlayColor.ORANGE,
    val label: String? = null,
    val animationType: AnimationType = AnimationType.NONE
)
