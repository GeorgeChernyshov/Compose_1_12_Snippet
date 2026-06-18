package com.maxheight.compose2026snippet.post25.ui.screen.animations

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import kotlin.random.Random
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewWrapper
import androidx.compose.ui.unit.dp
import com.maxheight.compose2026snippet.post25.R
import com.maxheight.compose2026snippet.post25.ui.components.AppBar
import com.maxheight.compose2026snippet.post25.ui.navigation.AnimationScreen
import com.maxheight.compose2026snippet.post25.ui.theme.ThemePreviewWrapper

data class AnimatableColorItem(
    val id: Int,
    val color: Color
)

@Preview
@PreviewWrapper(ThemePreviewWrapper::class)
@Composable
fun AnimatedListScreen(onNextClick: () -> Unit = {}) {
    var colors by remember {
        mutableStateOf(List(10) { index ->
            AnimatableColorItem(
                id = index,
                color = Color(Random.nextLong(0xFFFFFFFF))
            )
        })
    }

    Scaffold(
        topBar = {
            AppBar(name = stringResource(AnimationScreen.AnimatedList.label))
        },
        content = { paddingValues ->
            LazyColumn(
                modifier = Modifier.fillMaxSize()
                    .padding(paddingValues)
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                item {
                    Button(
                        onClick = { colors = colors.shuffled() },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(stringResource(R.string.animations_rerandom))
                    }
                }

                items(colors, key = { it.id }) { color ->
                    Box(Modifier.height(32.dp)
                        .fillMaxWidth()
                        .background(color.color)
                        .animateItem()
                    )
                }

                item {
                    Button(
                        onClick = onNextClick,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(stringResource(R.string.button_next))
                    }
                }
            }
        }
    )
}