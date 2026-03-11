package com.smartfix.auto.guide.util

import com.smartfix.auto.guide.domain.model.Vector3
import kotlin.math.sqrt

object SpatialMath {

    fun distance(a: Vector3, b: Vector3): Float {
        val dx = a.x - b.x
        val dy = a.y - b.y
        val dz = a.z - b.z
        return sqrt(dx * dx + dy * dy + dz * dz)
    }

    fun lerp(a: Vector3, b: Vector3, t: Float): Vector3 {
        return Vector3(
            x = a.x + (b.x - a.x) * t,
            y = a.y + (b.y - a.y) * t,
            z = a.z + (b.z - a.z) * t
        )
    }

    fun scale(v: Vector3, factor: Float): Vector3 {
        return Vector3(v.x * factor, v.y * factor, v.z * factor)
    }

    fun normalize(v: Vector3): Vector3 {
        val length = sqrt(v.x * v.x + v.y * v.y + v.z * v.z)
        if (length == 0f) return Vector3()
        return Vector3(v.x / length, v.y / length, v.z / length)
    }
}
