package com.smartfix.auto.guide.ui.overlay

import androidx.compose.runtime.Composable
import androidx.compose.runtime.Stable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue

/**
 * Manages zoom level state for the AR overlay.
 * Min: 0.5f, Max: 3.0f, Default: 1.0f
 */
@Stable
class ZoomController {

    companion object {
        const val MIN_ZOOM = 0.5f
        const val MAX_ZOOM = 3.0f
        const val DEFAULT_ZOOM = 1.0f
        private const val ZOOM_STEP = 0.25f
    }

    var zoomLevel by mutableFloatStateOf(DEFAULT_ZOOM)
        private set

    fun zoomIn() {
        zoomLevel = (zoomLevel + ZOOM_STEP).coerceAtMost(MAX_ZOOM)
    }

    fun zoomOut() {
        zoomLevel = (zoomLevel - ZOOM_STEP).coerceAtLeast(MIN_ZOOM)
    }

    fun resetZoom() {
        zoomLevel = DEFAULT_ZOOM
    }

    fun setZoom(level: Float) {
        zoomLevel = level.coerceIn(MIN_ZOOM, MAX_ZOOM)
    }
}

@Composable
fun rememberZoomController(): ZoomController {
    return remember { ZoomController() }
}
