package com.zoreno.browser

import android.annotation.SuppressLint
import android.os.Bundle
import android.view.ViewGroup
import android.webkit.*
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import com.zoreno.browser.ui.ZorenoHomeScreen
import com.zoreno.browser.ui.ZorenoSearchScreen
import java.net.URLEncoder

enum class ScreenMode { HOME, SEARCH, WEB }

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(modifier = Modifier.fillMaxSize(), color = Color(0xFFFAFAFC)) {
                    ZorenoBrowserApp()
                }
            }
        }
    }
}

@SuppressLint("SetJavaScriptEnabled")
@Composable
fun ZorenoBrowserApp() {
    var screenMode by remember { mutableStateOf(ScreenMode.HOME) }
    var currentUrl by remember { mutableStateOf("https://www.google.com") }
    var pageTitle by remember { mutableStateOf("New Tab") }
    var progress by remember { mutableIntStateOf(0) }
    var canGoBack by remember { mutableStateOf(false) }
    var canGoForward by remember { mutableStateOf(false) }
    var blockedAdsCount by remember { mutableIntStateOf(0) }
    var webViewRef by remember { mutableStateOf<WebView?>(null) }

    val recentSearches = remember {
        mutableStateListOf(
            "weather today",
            "latest tech news",
            "best productivity apps",
            "android ui design",
            "full stack web development"
        )
    }

    fun formatAndLoad(input: String) {
        val trimmed = input.trim()
        if (trimmed.isEmpty()) return

        if (!trimmed.startsWith("http://") && !trimmed.startsWith("https://") && !trimmed.contains(".")) {
            recentSearches.remove(trimmed)
            recentSearches.add(0, trimmed)
        }

        val finalUrl = when {
            trimmed.startsWith("http://") || trimmed.startsWith("https://") -> trimmed
            trimmed.contains(".") && !trimmed.contains(" ") -> "https://$trimmed"
            else -> "https://www.google.com/search?q=${URLEncoder.encode(trimmed, "UTF-8")}"
        }
        currentUrl = finalUrl
        screenMode = ScreenMode.WEB
        webViewRef?.loadUrl(finalUrl)
    }

    BackHandler(enabled = screenMode != ScreenMode.HOME) {
        when (screenMode) {
            ScreenMode.SEARCH -> screenMode = ScreenMode.HOME
            ScreenMode.WEB -> {
                if (webViewRef?.canGoBack() == true) {
                    webViewRef?.goBack()
                } else {
                    screenMode = ScreenMode.HOME
                }
            }
            ScreenMode.HOME -> {}
        }
    }

    when (screenMode) {
        ScreenMode.HOME -> {
            ZorenoHomeScreen(
                onOpenSearch = { screenMode = ScreenMode.SEARCH },
                onNavigateUrl = { url -> formatAndLoad(url) }
            )
        }

        ScreenMode.SEARCH -> {
            ZorenoSearchScreen(
                initialQuery = if (currentUrl.startsWith("http")) "" else currentUrl,
                recentSearches = recentSearches,
                onBack = { screenMode = ScreenMode.HOME },
                onSearchSubmit = { query -> formatAndLoad(query) },
                onNavigateUrl = { url -> formatAndLoad(url) }
            )
        }

        ScreenMode.WEB -> {
            Column(modifier = Modifier.fillMaxSize()) {
                // Top Compact URL Pill + AdBlocker Shield Badge
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Color.White)
                        .padding(horizontal = 12.dp, vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        modifier = Modifier
                            .weight(1f)
                            .height(42.dp)
                            .clip(CircleShape)
                            .background(Color(0xFFEEF1F5))
                            .clickable { screenMode = ScreenMode.SEARCH }
                            .padding(horizontal = 14.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Default.Shield,
                            contentDescription = "AdBlock Active",
                            tint = Color(0xFF16A34A),
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        if (blockedAdsCount > 0) {
                            Text(
                                text = "$blockedAdsCount",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF16A34A)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                        }
                        Text(
                            text = currentUrl.removePrefix("https://").removePrefix("http://"),
                            fontSize = 14.sp,
                            color = Color(0xFF1F2937),
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            modifier = Modifier.weight(1f)
                        )
                        IconButton(
                            onClick = { webViewRef?.reload() },
                            modifier = Modifier.size(28.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Refresh,
                                contentDescription = "Reload",
                                tint = Color(0xFF4B5563),
                                modifier = Modifier.size(18.dp)
                            )
                        }
                    }
                }

                if (progress in 1..99) {
                    LinearProgressIndicator(
                        progress = { progress / 100f },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(2.5.dp),
                        color = Color(0xFF2563EB)
                    )
                }

                // WebView Area
                AndroidView(
                    modifier = Modifier.weight(1f),
                    factory = { context ->
                        WebView(context).apply {
                            layoutParams = ViewGroup.LayoutParams(
                                ViewGroup.LayoutParams.MATCH_PARENT,
                                ViewGroup.LayoutParams.MATCH_PARENT
                            )
                            settings.apply {
                                javaScriptEnabled = true
                                domStorageEnabled = true
                                setSupportZoom(true)
                                builtInZoomControls = true
                                displayZoomControls = false
                                useWideViewPort = true
                                loadWithOverviewMode = true
                            }
                            webViewClient = object : WebViewClient() {
                                override fun shouldInterceptRequest(
                                    view: WebView?,
                                    request: WebResourceRequest?
                                ): WebResourceResponse? {
                                    val urlStr = request?.url?.toString()
                                    if (AdBlocker.isAd(urlStr)) {
                                        blockedAdsCount++
                                        return AdBlocker.createEmptyResponse()
                                    }
                                    return super.shouldInterceptRequest(view, request)
                                }

                                override fun onPageFinished(view: WebView?, url: String?) {
                                    super.onPageFinished(view, url)
                                    url?.let { currentUrl = it }
                                    pageTitle = view?.title ?: "Zoreno Browser"
                                    canGoBack = view?.canGoBack() ?: false
                                    canGoForward = view?.canGoForward() ?: false
                                }
                            }
                            webChromeClient = object : WebChromeClient() {
                                override fun onProgressChanged(view: WebView?, newProgress: Int) {
                                    progress = newProgress
                                }
                            }
                            webViewRef = this
                            loadUrl(currentUrl)
                        }
                    }
                )

                // Bottom Bar
                HorizontalDivider(color = Color(0xFFE5E7EB), thickness = 1.dp)
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(54.dp)
                        .background(Color.White)
                        .padding(horizontal = 24.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(
                        onClick = { if (webViewRef?.canGoBack() == true) webViewRef?.goBack() },
                        enabled = canGoBack
                    ) {
                        Icon(
                            Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back",
                            tint = if (canGoBack) Color(0xFF111827) else Color(0xFFD1D5DB)
                        )
                    }
                    IconButton(
                        onClick = { if (webViewRef?.canGoForward() == true) webViewRef?.goForward() },
                        enabled = canGoForward
                    ) {
                        Icon(
                            Icons.AutoMirrored.Filled.ArrowForward,
                            contentDescription = "Forward",
                            tint = if (canGoForward) Color(0xFF111827) else Color(0xFFD1D5DB)
                        )
                    }
                    IconButton(onClick = { screenMode = ScreenMode.HOME }) {
                        Icon(Icons.Default.Home, contentDescription = "Home", tint = Color(0xFF111827))
                    }
                    Box(
                        modifier = Modifier
                            .size(24.dp)
                            .border(1.8.dp, Color(0xFF111827), RoundedCornerShape(6.dp)),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("1", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = Color(0xFF111827))
                    }
                    Icon(Icons.Default.MoreHoriz, contentDescription = "Menu", tint = Color(0xFF111827))
                }
            }
        }
    }
}
