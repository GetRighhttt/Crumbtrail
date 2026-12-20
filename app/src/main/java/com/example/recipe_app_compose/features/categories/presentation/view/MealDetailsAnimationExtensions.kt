package com.example.recipe_app_compose.features.categories.presentation.view

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.runtime.Composable
import androidx.compose.runtime.State

@Composable
internal fun animateSectionChevron(expanded: Boolean): State<Float> = animateFloatAsState(
    targetValue = if (expanded) 180f else 0f,
    animationSpec = tween(durationMillis = 180),
    label = "Recipe section chevron",
)
