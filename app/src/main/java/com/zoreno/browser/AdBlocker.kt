package com.zoreno.browser

import android.webkit.WebResourceResponse
import java.io.ByteArrayInputStream

object AdBlocker {
    private val adHosts = setOf(
        "doubleclick.net",
        "googlesyndication.com",
        "googleadservices.com",
        "adnxs.com",
        "ads.yahoo.com",
        "taboola.com",
        "outbrain.com",
        "criteo.com",
        "pubmatic.com",
        "rubiconproject.com",
        "openx.net",
        "admob.com",
        "unityads.unity3d.com",
        "applovin.com",
        "vungle.com",
        "inmobi.com",
        "chartboost.com",
        "amazon-adsystem.com",
        "ads.twitter.com",
        "analytics.google.com",
        "scorecardresearch.com",
        "zedo.com",
        "media.net",
        "propellerads.com",
        "popads.net",
        "adsterra.com",
        "mgid.com"
    )

    fun isAd(url: String?): Boolean {
        if (url.isNullOrBlank()) return false
        val host = try {
            android.net.Uri.parse(url).host?.lowercase() ?: return false
        } catch (e: Exception) {
            return false
        }
        return adHosts.any { host == it || host.endsWith(".$it") }
    }

    fun createEmptyResponse(): WebResourceResponse {
        return WebResourceResponse(
            "text/plain",
            "utf-8",
            ByteArrayInputStream(ByteArray(0))
        )
    }
}
