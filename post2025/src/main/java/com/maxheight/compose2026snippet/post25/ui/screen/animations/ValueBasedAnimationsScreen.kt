package com.maxheight.compose2026snippet.post25.ui.screen.animations

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.animateOffsetAsState
import androidx.compose.animation.core.animateSizeAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewWrapper
import androidx.compose.ui.unit.dp
import com.maxheight.compose2026snippet.post25.R
import com.maxheight.compose2026snippet.post25.ui.components.AppBar
import com.maxheight.compose2026snippet.post25.ui.navigation.AnimationScreen
import com.maxheight.compose2026snippet.post25.ui.theme.ThemePreviewWrapper
import kotlin.random.Random

@Composable
@Preview
@PreviewWrapper(ThemePreviewWrapper::class)
fun ValueBasedAnimationsScreen() {
    Scaffold(
        topBar = {
            AppBar(name = stringResource(AnimationScreen.ValueBased.label))
        },
        content = { paddingValues ->
            Column(
                modifier = Modifier.fillMaxSize()
                    .padding(paddingValues)
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                AnimatedFloatAsStateBlock()
            }
        }
    )
}

@Composable
@Preview
@PreviewWrapper(ThemePreviewWrapper::class)
fun AnimatedFloatAsStateBlock() {
    var enabled by remember { mutableStateOf(true) }
    var big by remember { mutableStateOf(false) }
    var bigOffset by remember { mutableStateOf(false) }
    var color by remember { mutableStateOf(Color.Blue) }

    val animatedAlpha by animateFloatAsState(
        targetValue = if (enabled) 1f else 0.1f,
        animationSpec = tween(durationMillis = 3000),
        label = "alpha"
    )

    val animatedColor by animateColorAsState(
        targetValue = color,
        animationSpec = tween(durationMillis = 3000),
        label = "color"
    )

    val animatedSize by animateSizeAsState(
        targetValue = if (big)
            Size(width = 128f, height = 64f)
        else Size(width = 48f, height = 48f),
        animationSpec = tween(durationMillis = 3000),
        label = "size"
    )

    val animatedOffset by animateOffsetAsState(
        targetValue = if (bigOffset)
            Offset(x = 128f, y = 64f)
        else Offset.Zero,
        animationSpec = tween(durationMillis = 3000),
        label = "offset"
    )

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(64.dp)
            .graphicsLayer { alpha = animatedAlpha }
            .background(MaterialTheme.colorScheme.primary)
            .clickable(onClick = { enabled = !enabled }),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = stringResource(R.string.animations_alpha),
            color = MaterialTheme.colorScheme.onPrimary
        )
    }

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(64.dp)
            .background(color = animatedColor)
            .clickable(onClick = {
                color = Color(Random.nextLong(0xFFFFFFFF))
            }),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = stringResource(R.string.animations_color),
            color = MaterialTheme.colorScheme.onPrimary
        )
    }

    Box(
        modifier = Modifier
            .size(
                animatedSize.width.dp,
                animatedSize.height.dp
            )
            .background(color = MaterialTheme.colorScheme.primary)
            .clickable(onClick = { big = !big }),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = stringResource(R.string.animations_size),
            color = MaterialTheme.colorScheme.onPrimary
        )
    }

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(64.dp)
            .graphicsLayer { alpha = animatedAlpha }
            .background(MaterialTheme.colorScheme.primary)
            .clickable(onClick = { enabled = !enabled }),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = stringResource(R.string.animations_alpha),
            color = MaterialTheme.colorScheme.onPrimary
        )
    }
}