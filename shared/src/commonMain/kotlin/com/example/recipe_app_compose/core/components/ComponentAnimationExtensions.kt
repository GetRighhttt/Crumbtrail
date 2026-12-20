package com.example.recipe_app_compose.core.components

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.AnimationVector1D
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.MotionDurationScale
import kotlin.coroutines.coroutineContext
import kotlinx.coroutines.delay
import kotlinx.coroutines.isActive

private const val DotCount = 3
private const val DotStepMillis = 130L

internal suspend fun Animatable<Float, AnimationVector1D>.repeatLoadingWiggle() {
    while (coroutineContext.isActive) {
        animateTo(-12f, tween(240))
        animateTo(8f, tween(330))
        animateTo(0f, tween(240))
        delay(420)
    }
}

@Composable
internal fun animateRecipePhotoAlpha(loaded: Boolean): State<Float> = animateFloatAsState(
    targetValue = if (loaded) 1f else 0f,
    animationSpec = tween(220),
    label = "Recipe photo entrance",
)

@Composable
fun rememberActiveLoadingDot(): State<Int?> {
    val activeDot = remember { mutableStateOf<Int?>(null) }
    LaunchedEffect(Unit) {
        val durationScale = coroutineContext[MotionDurationScale]?.scaleFactor ?: 1f
        if (durationScale == 0f) return@LaunchedEffect

        var step = 0
        while (isActive) {
            activeDot.value = step
            delay((DotStepMillis * durationScale).toLong().coerceAtLeast(1L))
            step = (step + 1) % DotCount
        }
    }
    return activeDot
}
