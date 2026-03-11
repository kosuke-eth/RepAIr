package com.smartfix.auto.guide.ui.overlay

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.rememberAsyncImagePainter
import coil.request.ImageRequest
import com.smartfix.auto.guide.domain.model.MediaAsset
import com.smartfix.auto.guide.domain.model.MediaType
import com.smartfix.auto.guide.ui.theme.SmartFixPrimary
import com.smartfix.auto.guide.ui.theme.SmartFixSurface
import com.smartfix.auto.guide.ui.theme.SmartFixSurfaceLight
import com.smartfix.auto.guide.ui.theme.SmartFixTextSecondary
import com.smartfix.auto.guide.ui.theme.SmartFixWhite
import java.io.File

/**
 * Diagram / media viewer overlay.
 * Displays images from local asset paths and placeholders for 3D models.
 * Supports zoom scaling and animated show/hide.
 */
@Composable
fun DiagramViewer(
    mediaAssets: List<MediaAsset>,
    isVisible: Boolean,
    zoomLevel: Float,
    modifier: Modifier = Modifier
) {
    AnimatedVisibility(
        visible = isVisible && mediaAssets.isNotEmpty(),
        enter = fadeIn() + scaleIn(initialScale = 0.8f),
        exit = fadeOut() + scaleOut(targetScale = 0.8f),
        modifier = modifier
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth(0.9f)
                .clip(RoundedCornerShape(16.dp))
                .background(SmartFixSurface.copy(alpha = 0.95f))
                .padding(16.dp)
                .graphicsLayer {
                    scaleX = zoomLevel
                    scaleY = zoomLevel
                }
        ) {
            LazyColumn(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                items(mediaAssets) { asset ->
                    when (asset.type) {
                        MediaType.IMAGE -> {
                            ImageAssetView(asset = asset)
                        }
                        MediaType.MODEL_3D -> {
                            Model3DPlaceholder(asset = asset)
                        }
                        MediaType.VIDEO -> {
                            VideoPlaceholder(asset = asset)
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun ImageAssetView(
    asset: MediaAsset,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val painter = rememberAsyncImagePainter(
        model = ImageRequest.Builder(context)
            .data(File(asset.localPath))
            .crossfade(true)
            .build()
    )

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier.fillMaxWidth()
    ) {
        Image(
            painter = painter,
            contentDescription = asset.description,
            contentScale = ContentScale.Fit,
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(8.dp))
        )
        if (asset.description.isNotBlank()) {
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = asset.description,
                color = SmartFixTextSecondary,
                fontSize = 12.sp,
                textAlign = TextAlign.Center
            )
        }
    }
}

@Composable
private fun Model3DPlaceholder(
    asset: MediaAsset,
    modifier: Modifier = Modifier
) {
    Box(
        contentAlignment = Alignment.Center,
        modifier = modifier
            .fillMaxWidth()
            .height(200.dp)
            .clip(RoundedCornerShape(8.dp))
            .background(SmartFixSurfaceLight.copy(alpha = 0.8f))
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text = "3D Model Viewer",
                color = SmartFixPrimary,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = asset.description.ifBlank { asset.localPath },
                color = SmartFixTextSecondary,
                fontSize = 12.sp,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "(SceneViewer \u5bfe\u5fdc\u4e88\u5b9a)",
                color = SmartFixTextSecondary.copy(alpha = 0.6f),
                fontSize = 11.sp
            )
        }
    }
}

@Composable
private fun VideoPlaceholder(
    asset: MediaAsset,
    modifier: Modifier = Modifier
) {
    Box(
        contentAlignment = Alignment.Center,
        modifier = modifier
            .fillMaxWidth()
            .height(180.dp)
            .clip(RoundedCornerShape(8.dp))
            .background(SmartFixSurfaceLight.copy(alpha = 0.8f))
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text = "\u25b6",
                fontSize = 48.sp,
                color = SmartFixWhite
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = asset.description.ifBlank { "Video" },
                color = SmartFixTextSecondary,
                fontSize = 14.sp
            )
        }
    }
}
