package com.zipx.movies.tv.ui.theme

import androidx.compose.runtime.Composable
import androidx.tv.material3.MaterialTheme

/**
 * App-wide theme wrapper. Compose for TV's [MaterialTheme] already ships
 * with a dark-first default color scheme suited to TV screens; the home
 * screen additionally forces a black background explicitly so the app
 * looks correct even before this theme is customised further.
 */
@Composable
fun ZipxMoviesTvTheme(content: @Composable () -> Unit) {
    MaterialTheme(content = content)
}
