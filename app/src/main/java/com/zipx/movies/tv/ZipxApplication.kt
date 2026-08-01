package com.zipx.movies.tv

import android.app.Application
import android.util.Log

class ZipxApplication : Application() {

    override fun onCreate() {
        super.onCreate()
        Log.d(TAG, "Zipx Movies application started")
    }

    companion object {
        private const val TAG = "ZipxApplication"
    }
}
