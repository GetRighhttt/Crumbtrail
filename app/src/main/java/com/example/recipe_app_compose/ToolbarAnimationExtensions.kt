package com.example.recipe_app_compose

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.AnimationVector1D
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.tween
import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

@Composable
internal fun animateTopBarElevation(contentUnderlaps: Boolean): State<Dp> = animateDpAsState(
    targetValue = if (contentUnderlaps) 4.dp else 0.dp,
    animationSpec = tween(durationMillis = 180),
    label = "Top bar elevation",
)

internal suspend fun Animatable<Float, AnimationVector1D>.playToolbarButtonPulse() {
    animateTo(1f, tween(durationMillis = 75))
    animateTo(0f, tween(durationMillis = 220))
}
