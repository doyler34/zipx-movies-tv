package com.zipx.movies.tv.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.tv.material3.Button
import androidx.tv.material3.Text
import com.zipx.movies.tv.R
import com.zipx.movies.tv.ui.theme.ZipxAccent
import com.zipx.movies.tv.ui.theme.ZipxBackground
import com.zipx.movies.tv.ui.theme.ZipxOnBackground

@Composable
fun HomeScreen(onBrowseMoviesClick: () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(ZipxBackground)
            .padding(48.dp),
        contentAlignment = Alignment.Center,
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(32.dp),
        ) {
            Text(
                text = stringResource(R.string.home_title),
                color = ZipxOnBackground,
                fontSize = 48.sp,
                fontWeight = FontWeight.Bold,
            )
            BrowseMoviesButton(onClick = onBrowseMoviesClick)
        }
    }
}

@Composable
private fun BrowseMoviesButton(onClick: () -> Unit) {
    val focusRequester = remember { FocusRequester() }
    var isFocused by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        focusRequester.requestFocus()
    }

    Button(
        onClick = onClick,
        modifier = Modifier
            .focusRequester(focusRequester)
            .onFocusChanged { focusState -> isFocused = focusState.isFocused }
            .border(
                width = 3.dp,
                color = if (isFocused) ZipxAccent else Color.Transparent,
                shape = RoundedCornerShape(8.dp),
            ),
    ) {
        Text(
            text = stringResource(R.string.browse_movies),
            fontSize = 20.sp,
        )
    }
}
