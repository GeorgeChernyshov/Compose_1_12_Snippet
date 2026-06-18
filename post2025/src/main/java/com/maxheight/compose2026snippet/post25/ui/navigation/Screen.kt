package com.maxheight.compose2026snippet.post25.ui.navigation

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import com.maxheight.compose2026snippet.post25.R
import kotlinx.serialization.Serializable

@Serializable
sealed class Screen(
    val route: String,
    @StringRes val label: Int,
    @DrawableRes val icon: Int
) {
    @Serializable
    data object Grid : Screen(
        route = "grid",
        label = R.string.label_grid,
        icon = R.drawable.ic_grid
    )

    @Serializable
    data object Animations : Screen(
        route = "animations",
        label = R.string.label_animations,
        icon = R.drawable.ic_animations
    )
}

@Serializable
sealed class AnimationScreen(
    val route: String,
    @StringRes val label: Int
) {
    @Serializable
    data object AnimatedContent : AnimationScreen(
        route = "animatedContent",
        label = R.string.label_animations_ac
    )

    @Serializable
    data object AnimatedList : AnimationScreen(
        route = "animatedList",
        label = R.string.label_animations_list
    )

    @Serializable
    data object AnimatedVisibility : AnimationScreen(
        route = "animatedVisibility",
        label = R.string.label_animations_av
    )

    @Serializable
    data object ValueBased : AnimationScreen(
        route = "valueBased",
        label = R.string.label_animations_value_based
    )
}