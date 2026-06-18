package com.maxheight.compose2026snippet.post25.ui.screen.animations

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.SizeTransform
import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.animation.togetherWith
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
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewWrapper
import androidx.compose.ui.unit.dp
import com.maxheight.compose2026snippet.post25.R
import com.maxheight.compose2026snippet.post25.ui.components.AppBar
import com.maxheight.compose2026snippet.post25.ui.navigation.AnimationScreen
import com.maxheight.compose2026snippet.post25.ui.theme.ThemePreviewWrapper
import kotlinx.coroutines.delay

@Composable
@Preview
@PreviewWrapper(ThemePreviewWrapper::class)
fun AnimatedContentScreen(onNextClick: () -> Unit = {}) {
    Scaffold(
        topBar = {
            AppBar(name = stringResource(AnimationScreen.AnimatedContent.label))
        },
        content = { paddingValues ->
            Column(
                modifier = Modifier.fillMaxSize()
                    .padding(paddingValues)
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                AnimatedContentShowcase()
                AnimatedSizeShowcase()

                Button(
                    onClick = onNextClick,
                    modifier = Modifier.fillMaxWidth()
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
fun AnimatedContentShowcase() {
    var count by remember { mutableIntStateOf(0) }

    LaunchedEffect(Unit) {
        while (true) {
            count++
            delay(1000)
        }
    }

    Box(
        modifier = Modifier.fillMaxWidth(),
        contentAlignment = Alignment.Center
    ) {
        Box(modifier = Modifier.size(64.dp)
            .background(MaterialTheme.colorScheme.secondary)
        ) {
            AnimatedContent(
                targetState = count,
                modifier = Modifier.align(Alignment.Center),
                transitionSpec = {
                    (slideInVertically { height -> height }
                        .plus( fadeIn()) togetherWith
                            slideOutVertically { height -> -height }
                                .plus(fadeOut())
                    ).using(
                        // Disable clipping since the faded slide-in/out should
                        // be displayed out of bounds.
                        SizeTransform(clip = false)
                    )
                }
            ) {
                Text(
                    text = it.toString(),
                    color = MaterialTheme.colorScheme.onSecondary,
                    style = MaterialTheme.typography.headlineMedium
                )
            }
        }
    }
}

@Composable
@Preview
@PreviewWrapper(ThemePreviewWrapper::class)
fun AnimatedSizeShowcase() {
    val animationDuration = 3000
    var expanded by remember { mutableStateOf(false) }

    val small = Modifier.size(64.dp)
    val big = Modifier.height(128.dp)
        .fillMaxWidth()

    Box(
        modifier = Modifier.padding(horizontal = 16.dp)
            .clip(MaterialTheme.shapes.medium)
            .background(MaterialTheme.colorScheme.surfaceContainerHighest)
            .animateContentSize(
                animationSpec = tween(
                    durationMillis = animationDuration
                )
            )
            .then(if (expanded) big else small)
            .clickable(onClick = { expanded = !expanded })
    ) {
        Icon(
            imageVector = if (expanded)
                Icons.Default.Close
            else Icons.Default.Add,
            contentDescription = null,
            modifier = Modifier.padding(16.dp)
                .fillMaxSize()
                .wrapContentSize()
        )
    }
}