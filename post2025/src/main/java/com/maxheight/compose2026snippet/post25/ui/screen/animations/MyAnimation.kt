package com.maxheight.compose2026snippet.post25.ui.screen.animations

import androidx.compose.animation.core.Animation
import androidx.compose.animation.core.AnimationVector1D
import androidx.compose.animation.core.VectorConverter

class MyAnimation : Animation<Float, AnimationVector1D> {
    override val durationNanos = 1000000000L
    override val typeConverter = Float.VectorConverter

    override val targetValue = 1f
    override val isInfinite = false

    override fun getValueFromNanos(playTimeNanos: Long): Float {
        val fraction = (playTimeNanos.toFloat() / durationNanos).coerceIn(0f, 1f)
        return fraction * targetValue
    }

    override fun getVelocityVectorFromNanos(playTimeNanos: Long): AnimationVector1D {
        return AnimationVector1D(0f)
    }
}