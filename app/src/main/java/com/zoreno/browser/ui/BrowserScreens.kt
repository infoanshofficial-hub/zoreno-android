package com.zoreno.browser.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

data class SiteItem(
    val name: String,
    val domain: String,
    val url: String,
    val badgeText: String,
    val badgeColor: Color
)

@Composable
fun ZorenoHomeScreen(
    onOpenSearch: () -> Unit,
    onNavigateUrl: (String) -> Unit,
    tabCount: Int = 1,
    onShowTabs: () -> Unit = {}
) {
    val quickSites = remember {
        listOf(
            SiteItem("Google", "google.com", "https://www.google.com", "G", Color(0xFF4285F4)),
            SiteItem("YouTube", "youtube.com", "https://m.youtube.com", "▶", Color(0xFFFF0000)),
            SiteItem("Amazon", "amazon.in", "https://www.amazon.in", "a", Color(0xFFFF9900)),
            SiteItem("Wikipedia", "wikipedia.org", "https://www.wikipedia.org", "W", Color(0xFF222222)),
            SiteItem("X", "x.com", "https://x.com", "𝕏", Color(0xFF000000)),
            SiteItem("Reddit", "reddit.com", "https://www.reddit.com", "R", Color(0xFFFF4500)),
            SiteItem("News", "news.google.com", "https://news.google.com", "N", Color(0xFF1A73E8)),
            SiteItem("AI Chat", "gemini.google.com", "https://gemini.google.com", "✦", Color(0xFF5F6368))
        )
    }

    val websiteCards = remember {
        listOf(
            SiteItem("Facebook", "facebook.com", "https://m.facebook.com", "f", Color(0xFF1877F2)),
            SiteItem("Instagram", "instagram.com", "https://www.instagram.com", "◎", Color(0xFFE1306C)),
            SiteItem("LinkedIn", "linkedin.com", "https://www.linkedin.com", "in", Color(0xFF0A66C2)),
            SiteItem("Pinterest", "pinterest.com", "https://www.pinterest.com", "P", Color(0xFFE60023)),
            SiteItem("Netflix", "netflix.com", "https://www.netflix.com", "N", Color(0xFFE50914)),
            SiteItem("BBC", "bbc.com", "https://www.bbc.com", "BBC", Color(0xFF111111)),
            SiteItem("Spotify", "spotify.com", "https://open.spotify.com", "♫", Color(0xFF1DB954)),
            SiteItem("GitHub", "github.com", "https://github.com", "GH", Color(0xFF24292F))
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF3F5F8))
    ) {
        // Top White Curved Container (Search Pill + 4x2 Quick Shortcuts)
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color(0xFFFAFAFC))
                .padding(horizontal = 20.dp, vertical = 16.dp)
        ) {
            // Pill Search Bar
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp)
                    .shadow(4.dp, CircleShape, ambientColor = Color(0x1A000000))
                    .clip(CircleShape)
                    .background(Color(0xFFEEF1F5))
                    .border(1.dp, Color(0xFFE0E4EC), CircleShape)
                    .clickable { onOpenSearch() }
                    .padding(horizontal = 14.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(28.dp)
                        .clip(CircleShape)
                        .background(
                            Brush.linearGradient(
                                listOf(Color(0xFF6366F1), Color(0xFFEC4899), Color(0xFF06B6D4))
                            )
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Text("Z", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                }

                Spacer(modifier = Modifier.width(12.dp))

                Text(
                    text = "Search or enter URL",
                    color = Color(0xFF6B7280),
                    fontSize = 15.sp,
                    modifier = Modifier.weight(1f)
                )

                Icon(
                    imageVector = Icons.Default.Mic,
                    contentDescription = "Voice",
                    tint = Color(0xFF6B7280),
                    modifier = Modifier.size(20.dp)
                )
                Spacer(modifier = Modifier.width(12.dp))
                Icon(
                    imageVector = Icons.Default.QrCodeScanner,
                    contentDescription = "Scan",
                    tint = Color(0xFF6B7280),
                    modifier = Modifier.size(20.dp)
                )
            }

            Spacer(modifier = Modifier.height(26.dp))

            // 4x2 Circular Shortcuts Grid
            quickSites.chunked(4).forEach { rowItems ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    rowItems.forEach { site ->
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            modifier = Modifier
                                .width(72.dp)
                                .clickable { onNavigateUrl(site.url) }
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(56.dp)
                                    .shadow(4.dp, CircleShape, ambientColor = Color(0x14000000))
                                    .clip(CircleShape)
                                    .background(Color.White)
                                    .border(1.dp, Color(0xFFE5E7EB), CircleShape),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = site.badgeText,
                                    color = site.badgeColor,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 20.sp
                                )
                            }
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = site.name,
                                fontSize = 12.sp,
                                color = Color(0xFF374151),
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }
                }
                Spacer(modifier = Modifier.height(18.dp))
            }
        }

        HorizontalDivider(color = Color(0xFFE5E7EB), thickness = 1.dp)

        // Bottom Websites Section (2-Column Cards)
        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 16.dp)
        ) {
            Text(
                text = "Websites",
                fontSize = 16.sp,
                fontWeight = FontWeight.SemiBold,
                color = Color(0xFF4B5563)
            )
            Spacer(modifier = Modifier.height(14.dp))

            websiteCards.chunked(2).forEach { pair ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    pair.forEach { site ->
                        Row(
                            modifier = Modifier
                                .weight(1f)
                                .height(64.dp)
                                .shadow(3.dp, RoundedCornerShape(16.dp), ambientColor = Color(0x12000000))
                                .clip(RoundedCornerShape(16.dp))
                                .background(Color.White)
                                .border(1.dp, Color(0xFFE5E7EB), RoundedCornerShape(16.dp))
                                .clickable { onNavigateUrl(site.url) }
                                .padding(horizontal = 12.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(36.dp)
                                    .clip(RoundedCornerShape(10.dp))
                                    .background(site.badgeColor),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = site.badgeText,
                                    color = Color.White,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = if (site.badgeText.length > 2) 11.sp else 16.sp
                                )
                            }

                            Spacer(modifier = Modifier.width(10.dp))

                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = site.name,
                                    fontSize = 14.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    color = Color(0xFF111827),
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                                Text(
                                    text = site.domain,
                                    fontSize = 11.sp,
                                    color = Color(0xFF6B7280),
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }

                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                                contentDescription = null,
                                tint = Color(0xFF9CA3AF),
                                modifier = Modifier.size(18.dp)
                            )
                        }
                    }
                }
                Spacer(modifier = Modifier.height(12.dp))
            }
        }

        // Bottom Navigation Bar
        HorizontalDivider(color = Color(0xFFE5E7EB), thickness = 1.dp)
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp)
                .background(Color.White)
                .padding(horizontal = 24.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = Color(0xFF9CA3AF))
            Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = "Forward", tint = Color(0xFF9CA3AF))
            Icon(Icons.Default.Home, contentDescription = "Home", tint = Color(0xFF111827))

            Box(
                modifier = Modifier
                    .size(24.dp)
                    .border(1.8.dp, Color(0xFF111827), RoundedCornerShape(6.dp))
                    .clickable { onShowTabs() },
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = tabCount.toString(),
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF111827)
                )
            }

            Icon(Icons.Default.MoreHoriz, contentDescription = "Menu", tint = Color(0xFF111827))
        }
    }
}

@Composable
fun ZorenoSearchScreen(
    initialQuery: String = "",
    recentSearches: List<String>,
    onBack: () -> Unit,
    onSearchSubmit: (String) -> Unit,
    onNavigateUrl: (String) -> Unit
) {
    var query by remember { mutableStateOf(initialQuery) }
    val focusRequester = remember { FocusRequester() }

    val recentSites = remember {
        listOf(
            SiteItem("Google", "google.com", "https://www.google.com", "G", Color(0xFF4285F4)),
            SiteItem("YouTube", "youtube.com", "https://m.youtube.com", "▶", Color(0xFFFF0000)),
            SiteItem("Wikipedia", "wikipedia.org", "https://www.wikipedia.org", "W", Color(0xFF222222)),
            SiteItem("GitHub", "github.com", "https://github.com", "GH", Color(0xFF24292F)),
            SiteItem("Reddit", "reddit.com", "https://www.reddit.com", "R", Color(0xFFFF4500)),
            SiteItem("Stack Overflow", "stackoverflow.com", "https://stackoverflow.com", "SO", Color(0xFFF48024))
        )
    }

    LaunchedEffect(Unit) {
        focusRequester.requestFocus()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFFAFAFC))
            .padding(top = 14.dp)
    ) {
        // Active Search Pill Bar
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 18.dp)
                .height(52.dp)
                .shadow(4.dp, CircleShape, ambientColor = Color(0x1A000000))
                .clip(CircleShape)
                .background(Color(0xFFEEF1F5))
                .border(1.dp, Color(0xFFD1D5DB), CircleShape)
                .padding(horizontal = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onBack, modifier = Modifier.size(32.dp)) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "Back",
                    tint = Color(0xFF374151),
                    modifier = Modifier.size(20.dp)
                )
            }

            BasicTextField(
                value = query,
                onValueChange = { query = it },
                singleLine = true,
                textStyle = TextStyle(color = Color(0xFF111827), fontSize = 15.sp),
                cursorBrush = SolidColor(Color(0xFF2563EB)),
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
                keyboardActions = KeyboardActions(
                    onSearch = {
                        if (query.isNotBlank()) onSearchSubmit(query.trim())
                    }
                ),
                modifier = Modifier
                    .weight(1f)
                    .focusRequester(focusRequester),
                decorationBox = { innerTextField ->
                    if (query.isEmpty()) {
                        Text("Search or enter URL", color = Color(0xFF6B7280), fontSize = 15.sp)
                    }
                    innerTextField()
                }
            )

            if (query.isNotEmpty()) {
                IconButton(onClick = { query = "" }, modifier = Modifier.size(28.dp)) {
                    Icon(
                        imageVector = Icons.Default.Cancel,
                        contentDescription = "Clear",
                        tint = Color(0xFF9CA3AF),
                        modifier = Modifier.size(18.dp)
                    )
                }
            }

            VerticalDivider(
                modifier = Modifier
                    .height(22.dp)
                    .padding(horizontal = 6.dp),
                color = Color(0xFFD1D5DB)
            )

            Icon(Icons.Default.Mic, contentDescription = "Voice", tint = Color(0xFF6B7280), modifier = Modifier.size(20.dp))
            Spacer(modifier = Modifier.width(10.dp))
            Icon(Icons.Default.QrCodeScanner, contentDescription = "Scan", tint = Color(0xFF6B7280), modifier = Modifier.size(20.dp))
        }

        Spacer(modifier = Modifier.height(22.dp))

        // Recent Sites Horizontal Row
        Text(
            text = "Recent Sites",
            fontSize = 15.sp,
            fontWeight = FontWeight.SemiBold,
            color = Color(0xFF6B7280),
            modifier = Modifier.padding(horizontal = 20.dp)
        )
        Spacer(modifier = Modifier.height(12.dp))

        LazyRow(
            contentPadding = PaddingValues(horizontal = 20.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            items(recentSites) { site ->
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier
                        .width(64.dp)
                        .clickable { onNavigateUrl(site.url) }
                ) {
                    Box(
                        modifier = Modifier
                            .size(54.dp)
                            .clip(CircleShape)
                            .background(Color.White)
                            .border(1.dp, Color(0xFFE5E7EB), CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = site.badgeText,
                            color = site.badgeColor,
                            fontWeight = FontWeight.Bold,
                            fontSize = 18.sp
                        )
                    }
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = site.name,
                        fontSize = 12.sp,
                        color = Color(0xFF374151),
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        textAlign = TextAlign.Center
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Recent Searches List
        Text(
            text = "Recent Searches",
            fontSize = 15.sp,
            fontWeight = FontWeight.SemiBold,
            color = Color(0xFF6B7280),
            modifier = Modifier.padding(horizontal = 20.dp)
        )
        Spacer(modifier = Modifier.height(8.dp))

        LazyColumn(modifier = Modifier.fillMaxSize()) {
            items(recentSearches) { item ->
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onSearchSubmit(item) }
                        .padding(horizontal = 20.dp)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 14.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Default.Schedule,
                            contentDescription = null,
                            tint = Color(0xFF9CA3AF),
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(modifier = Modifier.width(14.dp))
                        Text(
                            text = item,
                            fontSize = 15.sp,
                            color = Color(0xFF1F2937),
                            modifier = Modifier.weight(1f)
                        )
                        IconButton(
                            onClick = { query = item },
                            modifier = Modifier.size(24.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.NorthWest,
                                contentDescription = "Fill query",
                                tint = Color(0xFF9CA3AF),
                                modifier = Modifier.size(18.dp)
                            )
                        }
                    }
                    HorizontalDivider(color = Color(0xFFE5E7EB), thickness = 0.8.dp)
                }
            }
        }
    }
}
