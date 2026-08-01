package com.zipx.movies.tv.presentation.screens.webPlayer

import android.annotation.SuppressLint
import android.util.Log
import android.webkit.CookieManager
import android.webkit.WebResourceRequest
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.viewinterop.AndroidView

/**
 * Placeholder WebView-based player for URL-based providers.
 *
 * JavaScript, DOM storage and cookies are enabled; redirects stay inside the
 * WebView. Fire TV remote key forwarding is handled at the Activity level
 * (see MainActivity) and will be expanded alongside the provider integration.
 * Cross-origin iframe access is never assumed.
 */
object WebPlayerScreen {
    const val UrlBundleKey = "url"
}

@SuppressLint("SetJavaScriptEnabled")
@Composable
fun WebPlayerScreen(
    url: String,
    onBackPressed: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val context = LocalContext.current
    val webView = remember {
        WebView(context).apply {
            settings.javaScriptEnabled = true
            settings.domStorageEnabled = true
            settings.mediaPlaybackRequiresUserGesture = false
            CookieManager.getInstance().setAcceptThirdPartyCookies(this, true)
            webViewClient = object : WebViewClient() {
                override fun shouldOverrideUrlLoading(
                    view: WebView,
                    request: WebResourceRequest
                ): Boolean {
                    Log.d(TAG, "Redirect to ${request.url}")
                    return false // keep navigation inside the WebView
                }
            }
        }
    }

    BackHandler {
        if (webView.canGoBack()) {
            webView.goBack()
        } else {
            onBackPressed()
        }
    }

    AndroidView(
        factory = {
            webView.apply { loadUrl(url) }
        },
        modifier = modifier.fillMaxSize()
    )
}

private const val TAG = "WebPlayerScreen"
