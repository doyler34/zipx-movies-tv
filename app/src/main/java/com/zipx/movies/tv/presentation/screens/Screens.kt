/*
 * Copyright 2023 Google LLC
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 * https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package com.zipx.movies.tv.presentation.screens

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.ui.graphics.vector.ImageVector
import com.zipx.movies.tv.presentation.screens.categories.CategoryMovieListScreen
import com.zipx.movies.tv.presentation.screens.movies.MovieDetailsScreen
import com.zipx.movies.tv.presentation.screens.shows.TvShowDetailsScreen
import com.zipx.movies.tv.presentation.screens.videoPlayer.VideoPlayerScreen
import com.zipx.movies.tv.presentation.screens.webPlayer.WebPlayerScreen

enum class Screens(
    private val args: List<String>? = null,
    val isTabItem: Boolean = false,
    val tabIcon: ImageVector? = null,
    private val displayName: String? = null
) {
    Profile,
    Home(isTabItem = true),
    Categories(isTabItem = true),
    Movies(isTabItem = true),
    Shows(isTabItem = true, displayName = "TV Shows"),
    Favourites(isTabItem = true, displayName = "My List"),
    Search(isTabItem = true, tabIcon = Icons.Default.Search),
    CategoryMovieList(listOf(CategoryMovieListScreen.CategoryIdBundleKey)),
    MovieDetails(listOf(MovieDetailsScreen.MovieIdBundleKey)),
    TvShowDetails(listOf(TvShowDetailsScreen.ShowIdBundleKey)),
    Dashboard,
    VideoPlayer(listOf(VideoPlayerScreen.MovieIdBundleKey)),
    WebPlayer(listOf(WebPlayerScreen.UrlBundleKey));

    /** Label shown in the dashboard top bar; falls back to the enum name. */
    val tabLabel: String
        get() = displayName ?: name

    operator fun invoke(): String {
        val argList = StringBuilder()
        args?.let { nnArgs ->
            nnArgs.forEach { arg -> argList.append("/{$arg}") }
        }
        return name + argList
    }

    fun withArgs(vararg args: Any): String {
        val destination = StringBuilder()
        args.forEach { arg -> destination.append("/$arg") }
        return name + destination
    }
}
