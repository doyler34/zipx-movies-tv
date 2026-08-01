package com.zipx.movies.tv.input

import android.util.Log
import android.view.KeyEvent

/**
 * Central place to recognise the remote-control keys Fire TV / Android TV
 * devices send (D-pad navigation, transport controls, back) so future
 * playback and navigation features have one spot to hook into.
 */
object RemoteKeyHandler {

    private const val TAG = "ZipxRemoteInput"

    private val trackedKeyCodes = setOf(
        KeyEvent.KEYCODE_DPAD_UP,
        KeyEvent.KEYCODE_DPAD_DOWN,
        KeyEvent.KEYCODE_DPAD_LEFT,
        KeyEvent.KEYCODE_DPAD_RIGHT,
        KeyEvent.KEYCODE_DPAD_CENTER,
        KeyEvent.KEYCODE_ENTER,
        KeyEvent.KEYCODE_MEDIA_PLAY_PAUSE,
        KeyEvent.KEYCODE_MEDIA_PLAY,
        KeyEvent.KEYCODE_MEDIA_PAUSE,
        KeyEvent.KEYCODE_MEDIA_REWIND,
        KeyEvent.KEYCODE_MEDIA_FAST_FORWARD,
        KeyEvent.KEYCODE_BACK,
    )

    /** Returns true if this key code is one we log/handle for remote navigation. */
    fun isTracked(keyCode: Int): Boolean = keyCode in trackedKeyCodes

    /** Logs a recognised remote key event. Call from Activity.onKeyDown/onKeyUp. */
    fun logKeyEvent(keyCode: Int, action: String) {
        val label = labelFor(keyCode) ?: return
        Log.d(TAG, "Remote key $action: $label (keyCode=$keyCode)")
    }

    private fun labelFor(keyCode: Int): String? = when (keyCode) {
        KeyEvent.KEYCODE_DPAD_UP -> "D-PAD UP"
        KeyEvent.KEYCODE_DPAD_DOWN -> "D-PAD DOWN"
        KeyEvent.KEYCODE_DPAD_LEFT -> "D-PAD LEFT"
        KeyEvent.KEYCODE_DPAD_RIGHT -> "D-PAD RIGHT"
        KeyEvent.KEYCODE_DPAD_CENTER, KeyEvent.KEYCODE_ENTER -> "D-PAD CENTER / SELECT"
        KeyEvent.KEYCODE_MEDIA_PLAY_PAUSE -> "PLAY/PAUSE"
        KeyEvent.KEYCODE_MEDIA_PLAY -> "PLAY"
        KeyEvent.KEYCODE_MEDIA_PAUSE -> "PAUSE"
        KeyEvent.KEYCODE_MEDIA_REWIND -> "REWIND"
        KeyEvent.KEYCODE_MEDIA_FAST_FORWARD -> "FAST FORWARD"
        KeyEvent.KEYCODE_BACK -> "BACK"
        else -> null
    }
}
