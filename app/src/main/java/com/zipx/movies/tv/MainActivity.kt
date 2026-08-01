package com.zipx.movies.tv

import android.os.Bundle
import android.util.Log
import android.view.KeyEvent
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.zipx.movies.tv.input.RemoteKeyHandler
import com.zipx.movies.tv.ui.HomeScreen
import com.zipx.movies.tv.ui.theme.ZipxMoviesTvTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            ZipxMoviesTvTheme {
                HomeScreen(onBrowseMoviesClick = ::onBrowseMoviesSelected)
            }
        }
    }

    private fun onBrowseMoviesSelected() {
        Log.d(TAG, "Browse Movies selected")
    }

    // D-pad centre/enter reaches focused Compose components on its own; this
    // override exists so every tracked remote key is logged in one place,
    // ready for real playback/navigation handling as the app grows.
    override fun onKeyDown(keyCode: Int, event: KeyEvent?): Boolean {
        if (RemoteKeyHandler.isTracked(keyCode)) {
            RemoteKeyHandler.logKeyEvent(keyCode, action = "DOWN")
        }
        return super.onKeyDown(keyCode, event)
    }

    override fun onKeyUp(keyCode: Int, event: KeyEvent?): Boolean {
        if (RemoteKeyHandler.isTracked(keyCode)) {
            RemoteKeyHandler.logKeyEvent(keyCode, action = "UP")
        }
        return super.onKeyUp(keyCode, event)
    }

    companion object {
        private const val TAG = "MainActivity"
    }
}
