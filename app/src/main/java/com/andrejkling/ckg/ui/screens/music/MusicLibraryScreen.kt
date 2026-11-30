package com.andrejkling.ckg.ui.screens.music

import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.WindowInsetsSides
import androidx.compose.foundation.layout.only
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.windowInsetsPadding
import android.annotation.SuppressLint
import android.webkit.WebResourceRequest
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import com.andrejkling.ckg.model.Song
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.net.HttpURLConnection
import java.net.URL

private val AudioExtensions = listOf("mp3", "m4a", "aac", "ogg", "wav")
private val LibraryAccent = Color(0xFF73FDFF)
private const val LIBRARY_URL = "https://www.radiosrichinmoy.org/musicians/sri-chinmoy/"

// Sri Chinmoy music library inside the app, like the iOS MusicBrowserView.
// A tap on a track's audio link downloads it into My Songs under its album, with its real title.
@SuppressLint("SetJavaScriptEnabled")
@Composable
fun MusicLibraryScreen(
    onClose: () -> Unit,
    onSaved: (Song) -> Unit,
    saveAudio: (ByteArray, String) -> String
) {
    var web by remember { mutableStateOf<WebView?>(null) }
    var canGoBack by remember { mutableStateOf(false) }
    var status by remember { mutableStateOf<String?>(null) }
    val scope = rememberCoroutineScope()

    BackHandler {
        val w = web
        if (w != null && w.canGoBack()) w.goBack() else onClose()
    }

    // Download one track: read its title and album from the page, fetch the bytes, save them as a song
    fun saveTrack(pageUrl: String, audioUrl: String) {
        val fileName = audioUrl.substringAfterLast('/').substringBefore('?')
        val extension = fileName.substringAfterLast('.', "mp3")
        status = "Downloading $fileName…"
        scope.launch {
            val result = withContext(Dispatchers.IO) {
                runCatching {
                    val info = trackInfo(pageUrl, fileName)
                    val conn = URL(audioUrl).openConnection() as HttpURLConnection
                    conn.connectTimeout = 15_000
                    conn.readTimeout = 60_000
                    if (conn.responseCode != 200) error("HTTP ${conn.responseCode}")
                    val bytes = conn.inputStream.use { it.readBytes() }
                    if (bytes.isEmpty()) error("empty")
                    val path = saveAudio(bytes, extension)
                    Song(
                        name = info.first ?: fileName.substringBeforeLast('.'),
                        album = info.second ?: "Sri Chinmoy Music",
                        file = path
                    )
                }
            }
            result.onSuccess { song ->
                onSaved(song)
                status = "Added to playlist: ${song.name}"
            }.onFailure {
                status = "Could not download $fileName"
            }
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF110A40))
            .windowInsetsPadding(WindowInsets.safeDrawing.only(WindowInsetsSides.Top))
            .navigationBarsPadding()
    ) {
        // Back (only when a page can go back), title in the centre, Close on the right
        Row(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = if (canGoBack) "‹ Back" else "",
                color = LibraryAccent,
                fontWeight = FontWeight.SemiBold,
                fontSize = 15.sp,
                modifier = Modifier.width(80.dp).clickable(enabled = canGoBack) { web?.goBack() }
            )
            Text(
                text = "Sri Chinmoy Music",
                color = Color.White,
                fontWeight = FontWeight.SemiBold,
                fontSize = 17.sp,
                textAlign = TextAlign.Center,
                modifier = Modifier.weight(1f)
            )
            Text(
                text = "Close",
                color = LibraryAccent,
                fontWeight = FontWeight.SemiBold,
                fontSize = 15.sp,
                textAlign = TextAlign.End,
                modifier = Modifier.width(80.dp).clickable(onClick = onClose)
            )
        }

        AndroidView(
            modifier = Modifier.weight(1f).fillMaxWidth(),
            factory = { context ->
                WebView(context).apply {
                    settings.javaScriptEnabled = true
                    settings.setSupportMultipleWindows(true)
                    webViewClient = object : WebViewClient() {
                        override fun shouldOverrideUrlLoading(view: WebView?, request: WebResourceRequest?): Boolean {
                            val url = request?.url?.toString() ?: return false
                            if (isAudio(url)) {
                                saveTrack(view?.url ?: LIBRARY_URL, audioFileUrl(url))
                                return true
                            }
                            return false
                        }

                        override fun onPageFinished(view: WebView?, url: String?) {
                            canGoBack = view?.canGoBack() == true
                        }
                    }
                    // Download links (download attribute or a file response) come through here, not navigation
                    setDownloadListener { url, _, _, _, _ ->
                        if (isAudio(url)) saveTrack(this.url ?: LIBRARY_URL, audioFileUrl(url))
                        else status = "Not an audio track"
                    }
                    loadUrl(LIBRARY_URL)
                    web = this
                }
            }
        )

        status?.let {
            Text(
                text = it,
                color = Color.White.copy(alpha = 0.85f),
                fontSize = 13.sp,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth().padding(10.dp)
            )
        }
    }
}

// Audio links: the file itself, or the site's download.php?filepath=…/track.m4a link (both on each track)
private fun isAudio(url: String): Boolean {
    val path = url.substringBefore('?').lowercase()
    if (AudioExtensions.any { path.endsWith(".$it") }) return true
    val filepath = Regex("[?&]filepath=([^&]+)").find(url)?.groupValues?.get(1)?.lowercase() ?: return false
    return AudioExtensions.any { filepath.endsWith(".$it") }
}

// The audio URL to fetch: the file itself, or the file named by download.php's filepath
private fun audioFileUrl(url: String): String {
    val filepath = Regex("[?&]filepath=([^&]+)").find(url)?.groupValues?.get(1) ?: return url
    val decoded = java.net.URLDecoder.decode(filepath, "UTF-8")
    return "https://www.radiosrichinmoy.org/$decoded"
}

// Reads the track title and album heading from the album page HTML, like the iOS trackInfo().
// Returns (title, album); either can be null.
private fun trackInfo(pageUrl: String, fileName: String): Pair<String?, String?> {
    val html = URL(pageUrl).openConnection().apply { setRequestProperty("User-Agent", "Mozilla/5.0") }
        .getInputStream().bufferedReader().use { it.readText() }
    val album = Regex("<h1[^>]*>(.*?)</h1>", RegexOption.DOT_MATCHES_ALL).find(html)
        ?.groupValues?.get(1)?.replace(Regex("<[^>]+>"), "")?.trim()?.let(::decode)
    val wanted = java.net.URLDecoder.decode(fileName, "UTF-8")

    // Layout 1: <li itemprop="itemListElement"> … file … <span itemprop="name">Title</span>
    html.split("<li itemprop=\"itemListElement\"").drop(1).forEach { item ->
        val file = Regex("([^/\"=]+\\.(?:mp3|m4a|aac|ogg|wav))").find(item)?.groupValues?.get(1)
        val name = Regex("itemprop=\"name\">([^<]+)<").find(item)?.groupValues?.get(1)
        if (file != null && name != null && java.net.URLDecoder.decode(file, "UTF-8") == wanted) {
            return decode(name.trim()) to album
        }
    }
    // Layout 2: the track name is the text of the link to the audio file
    Regex("<a [^>]*href=['\"]([^'\"]+)['\"][^>]*>([^<]+)</a>").findAll(html).forEach { m ->
        val href = java.net.URLDecoder.decode(m.groupValues[1], "UTF-8")
        if (href.endsWith("/$wanted") || href == wanted) {
            return decode(m.groupValues[2].trim()) to album
        }
    }
    return null to album
}

private fun decode(text: String): String = text
    .replace("&amp;", "&").replace("&#038;", "&")
    .replace("&#8217;", "’").replace("&#8216;", "‘")
    .replace("&#8211;", "–").replace("&#8220;", "“").replace("&#8221;", "”")
