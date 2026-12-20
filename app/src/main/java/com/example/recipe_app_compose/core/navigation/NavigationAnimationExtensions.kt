package com.example.recipe_app_compose.core.navigation

import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut

internal fun recipeRouteEnter(): EnterTransition = fadeIn(animationSpec = tween(durationMillis = 220))

internal fun recipeRouteExit(): ExitTransition = fadeOut(animationSpec = tween(durationMillis = 120))
