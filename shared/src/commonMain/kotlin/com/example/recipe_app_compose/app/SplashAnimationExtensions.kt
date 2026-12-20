package com.example.recipe_app_compose.app

import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import com.example.recipe_app_compose.core.animation.animateWithFrameTime
import kotlinx.coroutines.delay

/** Timing used by both platforms' branded splash screens. */
object SplashTiming {
    val entranceMillis = 650L
    val holdMillis = 1_250L
    val fadeMillis = 650L
}


internal suspend fun playSplashEntrance(onFrame: (Float) -> Unit) {
    animateWithFrameTime(SplashTiming.entranceMillis, onFrame)
    delay(SplashTiming.holdMillis)
}

internal suspend fun playSplashExit(onAlpha: (Float) -> Unit) {
    animateWithFrameTime(SplashTiming.fadeMillis) { onAlpha(1f - it) }
}

internal fun Modifier.splashEntrance(progress: () -> Float): Modifier = graphicsLayer {
    val fraction = progress()
    alpha = fraction
    val scale = 0.92f + fraction * 0.08f
    scaleX = scale
    scaleY = scale
}
