package com.smartfix.auto.guide.domain.model

import kotlinx.serialization.Serializable

@Serializable
enum class MediaType {
    IMAGE,
    MODEL_3D,
    VIDEO
}

@Serializable
data class MediaAsset(
    val assetId: String,
    val type: MediaType,
    val localPath: String,
    val description: String = ""
)
