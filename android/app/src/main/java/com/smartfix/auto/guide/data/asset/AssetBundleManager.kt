package com.smartfix.auto.guide.data.asset

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AssetBundleManager @Inject constructor(
    @ApplicationContext private val context: Context
) {
    private val imageCache = mutableMapOf<String, Bitmap>()

    fun loadImage(path: String): Bitmap? {
        imageCache[path]?.let { return it }

        return try {
            val bitmap = context.assets.open(path).use { inputStream ->
                BitmapFactory.decodeStream(inputStream)
            }
            bitmap?.also { imageCache[path] = it }
        } catch (e: Exception) {
            null
        }
    }

    fun getAssetPath(relativePath: String): String {
        return "file:///android_asset/$relativePath"
    }

    fun assetExists(path: String): Boolean {
        return try {
            context.assets.open(path).close()
            true
        } catch (e: Exception) {
            false
        }
    }

    fun clearCache() {
        imageCache.values.forEach { it.recycle() }
        imageCache.clear()
    }
}
