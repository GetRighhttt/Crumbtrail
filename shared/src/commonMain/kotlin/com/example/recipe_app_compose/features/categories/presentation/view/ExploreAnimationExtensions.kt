package com.example.recipe_app_compose.features.categories.presentation.view

import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.AnimationVector1D
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.shrinkVertically
import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import kotlinx.coroutines.delay

@Composable
internal fun animateExploreEntrance(ready: Boolean): State<Float> = animateFloatAsState(
    targetValue = if (ready) 1f else 0f,
    animationSpec = tween(180),
    label = "Explore entrance",
)

internal suspend fun Animatable<Float, AnimationVector1D>.dimForTrailMilestone() {
    delay(650)
    animateTo(0.15f, tween(160))
}

internal suspend fun Animatable<Float, AnimationVector1D>.restoreTrailOpacity() {
    animateTo(1f, tween(220))
}

internal fun trailNoticeEnter(): EnterTransition =
    fadeIn(tween(180)) + scaleIn(tween(220), initialScale = 0.94f)

internal fun trailNoticeExit(): ExitTransition = fadeOut(tween(320)) + shrinkVertically(tween(320))
