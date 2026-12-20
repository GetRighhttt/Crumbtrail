package com.example.recipe_app_compose.core.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImagePainter
import coil3.compose.LocalPlatformContext
import coil3.compose.rememberAsyncImagePainter
import coil3.compose.rememberConstraintsSizeResolver
import coil3.request.ImageRequest
import com.example.recipe_app_compose.shared.generated.resources.Res
import com.example.recipe_app_compose.shared.generated.resources.crumb_mark
import org.jetbrains.compose.resources.painterResource

/**
 * Shows crumb feedback during remote image requests and fades in decoded images.
 * Missing or failed images use a static crumb so progress never loops indefinitely.
 *
 * @author Stefan Bayne
 * @since 2026-12-05
 */
@Composable
fun RecipePhoto(
    imageUrl: String?,
    contentDescription: String?,
    modifier: Modifier = Modifier,
    contentScale: ContentScale = ContentScale.Crop,
) {
    val context = LocalPlatformContext.current
    val sizeResolver = rememberConstraintsSizeResolver()
    val request = remember(context, imageUrl, sizeResolver) {
        ImageRequest.Builder(context).data(imageUrl).size(sizeResolver).build()
    }
    val painter = rememberAsyncImagePainter(request, contentScale = contentScale)
    val state by painter.state.collectAsState()
    val loaded = state is AsyncImagePainter.State.Success
    val failed = imageUrl.isNullOrBlank() || state is AsyncImagePainter.State.Error
    val imageAlpha by animateRecipePhotoAlpha(loaded)

    Box(
        modifier.then(sizeResolver).clipToBounds()
            .background(MaterialTheme.colorScheme.surfaceContainerLow),
        contentAlignment = Alignment.Center,
    ) {
        if (loaded) {
            Image(
                painter = painter,
                contentDescription = contentDescription,
                contentScale = contentScale,
                modifier = Modifier.fillMaxSize().graphicsLayer { alpha = imageAlpha },
            )
        }
        if (!loaded || imageAlpha < 1f) {
            Box(Modifier.graphicsLayer { alpha = 1f - imageAlpha }) {
                if (failed) {
                    Image(painterResource(Res.drawable.crumb_mark), contentDescription, Modifier.size(24.dp))
                } else {
                    AppLoadingIndicator(size = 24.dp)
                }
            }
        }
    }
}
