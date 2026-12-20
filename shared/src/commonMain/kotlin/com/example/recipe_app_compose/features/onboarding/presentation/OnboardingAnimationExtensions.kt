package com.example.recipe_app_compose.features.onboarding.presentation

import androidx.compose.foundation.pager.PagerState
import androidx.compose.ui.MotionDurationScale
import com.example.recipe_app_compose.core.animation.animateWithFrameTime
import kotlin.coroutines.coroutineContext
import kotlinx.coroutines.delay

internal suspend fun PagerState.moveToOnboardingPage(index: Int) {
    if (coroutineContext[MotionDurationScale]?.scaleFactor == 0f) {
        scrollToPage(index)
    } else {
        animateScrollToPage(index)
    }
}

internal suspend fun playOnboardingCompletion(
    onMessageProgress: (Float) -> Unit,
    onOverlayAlpha: (Float) -> Unit,
) {
    animateWithFrameTime(450, onMessageProgress)
    delay(900)
    animateWithFrameTime(900) { onOverlayAlpha(1f - it) }
}
