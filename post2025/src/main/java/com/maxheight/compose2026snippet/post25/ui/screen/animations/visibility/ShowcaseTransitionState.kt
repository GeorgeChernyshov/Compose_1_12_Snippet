package com.maxheight.compose2026snippet.post25.ui.screen.animations.visibility

import androidx.compose.animation.AnimatedVisibilityScope
import androidx.compose.animation.EnterExitState
import androidx.compose.animation.core.animateDp
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.tween
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

class ShowcaseTransitionState(
    val fallProgress: Float,
    val coverScaleY: Float,
    val cornerRadius: Dp,
    val scaleX: Float,
    val scaleY: Float
)

@Composable
fun AnimatedVisibilityScope.rememberShowcaseTransitionState(): ShowcaseTransitionState {
    val fallProgress by transition.animateFloat(
        transitionSpec = { tween(durationMillis = 7000) },
        label = "HeaderFallProgress"
    ) { state ->
        if (state == EnterExitState.Visible) 1f else 0f
    }

    val coverScaleY by transition.animateFloat(
        transitionSpec = {
            tween(durationMillis = EXIT_STEP_1_DURATION)
        },
        label = "CoverReveal"
    ) { state ->
        when (state) {
            EnterExitState.PreEnter -> 0f
            EnterExitState.Visible -> 0f
            EnterExitState.PostExit -> 1f // Stretch to 100% height during exit
        }
    }

    val cornerRadius by transition.animateDp(
        transitionSpec = {
            tween(
                durationMillis = EXIT_STEP_2_DURATION,
                delayMillis = EXIT_STEP_1_DURATION
            )
        },
        label = "RoundedCorners"
    ) { state ->
        when (state) {
            EnterExitState.Visible -> 0.dp
            EnterExitState.PreEnter -> 0.dp
            EnterExitState.PostExit -> 48.dp
        }
    }

    val scaleXProgress by transition.animateFloat(
        transitionSpec = {
            tween(
                durationMillis = EXIT_STEP_2_DURATION,
                delayMillis = EXIT_STEP_1_DURATION
            )
        },
        label = "ScaleProgress"
    ) { state ->
        when (state) {
            EnterExitState.Visible -> 1f
            EnterExitState.PreEnter -> 1f
            EnterExitState.PostExit -> 0.25f // Scale to nothing
        }
    }

    val scaleYProgress by transition.animateFloat(
        transitionSpec = {
            tween(
                durationMillis = EXIT_STEP_2_DURATION,
                delayMillis = EXIT_STEP_1_DURATION
            )
        },
        label = "ScaleProgress"
    ) { state ->
        when (state) {
            EnterExitState.Visible -> 1f
            EnterExitState.PreEnter -> 1f
            EnterExitState.PostExit -> 0f // Scale to nothing
        }
    }

    return remember(
        fallProgress,
        coverScaleY,
        cornerRadius,
        scaleXProgress,
        scaleYProgress
    ) {
        ShowcaseTransitionState(
            fallProgress = fallProgress,
            coverScaleY = coverScaleY,
            cornerRadius = cornerRadius,
            scaleX = scaleXProgress,
            scaleY = scaleYProgress
        )
    }
}