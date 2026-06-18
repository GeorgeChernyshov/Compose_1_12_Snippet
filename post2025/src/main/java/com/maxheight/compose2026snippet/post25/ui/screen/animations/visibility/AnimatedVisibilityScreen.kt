package com.maxheight.compose2026snippet.post25.ui.screen.animations.visibility

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.AnimatedVisibilityScope
import androidx.compose.animation.EnterExitState
import androidx.compose.animation.ExitTransition
import androidx.compose.animation.core.MutableTransitionState
import androidx.compose.animation.core.animateDp
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.tween
import androidx.compose.animation.expandVertically
import androidx.compose.animation.shrinkVertically
import androidx.compose.animation.slideInHorizontally
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.geometry.RoundRect
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Outline
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.TransformOrigin
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewWrapper
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import com.maxheight.compose2026snippet.post25.R
import com.maxheight.compose2026snippet.post25.ui.components.AppBar
import com.maxheight.compose2026snippet.post25.ui.navigation.AnimationScreen
import com.maxheight.compose2026snippet.post25.ui.theme.ThemePreviewWrapper

internal const val ENTER_ANIMATION_STEP_1 = 700
internal const val ENTER_ANIMATION_DURATION = 3000
internal const val EXIT_STEP_1_DURATION = 1000
internal const val EXIT_STEP_2_DURATION = 1500

@Composable
@Preview
@PreviewWrapper(ThemePreviewWrapper::class)
fun AnimatedVisibilityScreen(onNextClick: () -> Unit = {}) {
    Scaffold(
        topBar = {
            AppBar(name = stringResource(AnimationScreen.AnimatedVisibility.label))
        },
        content = { paddingValues ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
                    .padding(top = 16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                AnimatedVisibilityShowcase()

                Button(
                    onClick = onNextClick,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp)
                ) {
                    Text(stringResource(R.string.button_next))
                }
            }
        }
    )
}

@Composable
@Preview
@PreviewWrapper(ThemePreviewWrapper::class)
fun ColumnScope.AnimatedVisibilityShowcase() {
    val transitionState = remember {
        MutableTransitionState(false).apply {
            targetState = true
        }
    }

    Box(
        modifier = Modifier.fillMaxWidth(),
        contentAlignment = Alignment.Center
    ) {
        Button(onClick = { transitionState.targetState = true }) {
            Text(stringResource(R.string.button_show))
        }
    }

    AnimatedVisibility(
        visibleState = transitionState,
        enter = expandVertically(
            animationSpec = tween(durationMillis = ENTER_ANIMATION_STEP_1),
            expandFrom = Alignment.Top
        ) + slideInHorizontally(),
        exit = shrinkVertically(
            animationSpec = tween(
                durationMillis = EXIT_STEP_2_DURATION,
                delayMillis = EXIT_STEP_1_DURATION
            ),
            shrinkTowards = Alignment.Top
        )
    ) {
        ShowcaseItemList(
            onHeaderClick = { transitionState.targetState = false },
            modifier = Modifier.fillMaxWidth()
        )
    }
}

@Composable
fun AnimatedVisibilityScope.ShowcaseItemList(
    onHeaderClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val showcaseTransitionState = rememberShowcaseTransitionState()

    Box(
        modifier = modifier.graphicsLayer {
            scaleX = showcaseTransitionState.scaleX
            scaleY = showcaseTransitionState.scaleY
            clip = true

            val safeScaleX = showcaseTransitionState.scaleX
                .coerceAtLeast(0.01f)

            val safeScaleY = showcaseTransitionState
                .scaleY.coerceAtLeast(0.01f)

            shape = object : Shape {
                override fun createOutline(
                    size: Size,
                    layoutDirection: LayoutDirection,
                    density: Density
                ): Outline {
                    val rPx = with(density) {
                        showcaseTransitionState.cornerRadius.toPx()
                    }

                    return Outline.Rounded(
                        RoundRect(
                            rect = Rect(0f, 0f, size.width, size.height),
                            // Divide local x radius by scaleX, and local y radius by scaleY
                            cornerRadius = CornerRadius(
                                x = rPx / safeScaleX,
                                y = rPx / safeScaleY
                            )
                        )
                    )
                }
            }

            transformOrigin = TransformOrigin(
                pivotFractionX = 0.5f,
                pivotFractionY = 0f
            )
        }
    ) {
        ShowcaseItemListContent(onHeaderClick = onHeaderClick)

        Box(
            modifier = Modifier
                .matchParentSize() // Matches the siblings' size automatically!
                .graphicsLayer {
                    scaleY = showcaseTransitionState.coverScaleY
                    transformOrigin = TransformOrigin(
                        pivotFractionX = 0.5f,
                        pivotFractionY = 0f
                    )
                }
                .background(MaterialTheme.colorScheme.primary) // Matches header color
        )
    }
}

@Composable
fun AnimatedVisibilityScope.ShowcaseItemListContent(
    onHeaderClick: () -> Unit
) {
    val itemAppearAnimation = slideInHorizontally(
        animationSpec = tween(
            durationMillis = ENTER_ANIMATION_DURATION,
            delayMillis = ENTER_ANIMATION_STEP_1
        ),
        initialOffsetX = { -it }
    )

    val lastItemAppearAnimation = slideInHorizontally(
        animationSpec = tween(
            durationMillis = ENTER_ANIMATION_DURATION,
            delayMillis = ENTER_ANIMATION_STEP_1 + (ENTER_ANIMATION_DURATION * 0.7).toInt()
        ),
        initialOffsetX = { -it }
    )

    val itemDisappearAnimation = ExitTransition.None

    val itemAnimation = Modifier.animateEnterExit(
        enter = itemAppearAnimation,
        exit = itemDisappearAnimation
    )

    val lastItemAnimation = Modifier.animateEnterExit(
        enter = lastItemAppearAnimation,
        exit = itemDisappearAnimation
    )

    Column {
        AnimatedVisibilityShowcaseHeader(onClick = onHeaderClick)

        AnimatedVisibilityShowcaseItem(
            text = "Item #1",
            modifier = itemAnimation
        )

        AnimatedVisibilityShowcaseItem(
            text = "Item #2",
            modifier = itemAnimation
        )

        AnimatedVisibilityShowcaseItem(
            text = "Item #3",
            modifier = itemAnimation
        )

        AnimatedVisibilityShowcaseItem(
            text = "Item #4",
            modifier = itemAnimation
        )

        AnimatedVisibilityShowcaseItem(
            text = "Item #5",
            modifier = lastItemAnimation
        )
    }
}

@Composable
fun AnimatedVisibilityShowcaseHeader(
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(64.dp)
            .background(MaterialTheme.colorScheme.primary)
            .clickable(onClick = onClick)
    )
}

@Composable
fun AnimatedVisibilityShowcaseItem(
    text: String,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.secondary)
    ) {
        Text(
            text = text,
            modifier = Modifier
                .padding(16.dp)
                .align(Alignment.CenterEnd),
            color = MaterialTheme.colorScheme.onSecondary
        )
    }
}

@Composable
@Preview
@PreviewWrapper(ThemePreviewWrapper::class)
fun AnimatedVisibilityShowcaseHeaderPreview() {
    AnimatedVisibilityShowcaseHeader(onClick = {})
}

@Composable
@Preview
@PreviewWrapper(ThemePreviewWrapper::class)
fun AnimatedVisibilityShowcaseItemPreview() {
    AnimatedVisibilityShowcaseItem("Item")
}