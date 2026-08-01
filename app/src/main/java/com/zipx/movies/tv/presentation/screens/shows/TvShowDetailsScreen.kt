package com.zipx.movies.tv.presentation.screens.shows

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.tv.material3.MaterialTheme
import androidx.tv.material3.Text

/**
 * Placeholder for the TV show details screen: backdrop, poster, metadata,
 * season picker and episode row land here once the TMDB layer is in place.
 */
object TvShowDetailsScreen {
    const val ShowIdBundleKey = "showId"
}

@Composable
fun TvShowDetailsScreen(
    onBackPressed: () -> Unit,
    modifier: Modifier = Modifier,
) {
    BackHandler(onBack = onBackPressed)
    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = "TV Show Details",
                style = MaterialTheme.typography.headlineMedium
            )
            Text(
                text = "Season picker and episode list coming soon",
                style = MaterialTheme.typography.bodyMedium,
                modifier = Modifier.padding(horizontal = 48.dp)
            )
        }
    }
}
