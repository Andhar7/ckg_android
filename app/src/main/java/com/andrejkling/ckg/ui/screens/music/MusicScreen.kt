package com.andrejkling.ckg.ui.screens.music

import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.WindowInsetsSides
import androidx.compose.foundation.layout.only
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.animation.core.CubicBezierEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Home
import androidx.compose.material3.Icon
import androidx.compose.material3.SwipeToDismissBox
import androidx.compose.material3.SwipeToDismissBoxValue
import androidx.compose.material3.rememberSwipeToDismissBoxState
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.andrejkling.ckg.R
import com.andrejkling.ckg.model.Song
import com.andrejkling.ckg.model.SongPlayer
import com.andrejkling.ckg.ui.theme.Accent
import kotlinx.coroutines.delay

// iOS PlayerView: library button (left), + to add files (right), album chips, the song list,
// a mini player at the bottom and a full player with progress and controls.
private val CyanEdge = Color(0xFF73FDFF)
private val PlayerFill = Color(0xB3110A40)

@Composable
fun MusicScreen(
    songs: List<Song>,
    player: SongPlayer,
    onOpenLibrary: () -> Unit,
    onAddFromFiles: () -> Unit,
    onDelete: (Song) -> Unit,
    onFullPlayerChange: (Boolean) -> Unit = {}
) {
    var album by remember { mutableStateOf<String?>(null) }
    var showFull by remember { mutableStateOf(false) }
    val albums = remember(songs) { songs.mapNotNull { it.album }.distinct().sorted() }
    val shown = remember(songs, album) { if (album == null) songs else songs.filter { it.album == album } }

    // Keep the queue in step with what is on screen, so next/previous follow the list
    LaunchedEffect(shown) { player.queue = shown }

    // Progress: refresh once a second while a song plays
    LaunchedEffect(player.isPlaying) {
        while (player.isPlaying) {
            player.tick()
            delay(1000)
        }
    }

    Box(Modifier.fillMaxSize()) {
        Column(Modifier.fillMaxSize().windowInsetsPadding(WindowInsets.safeDrawing.only(WindowInsetsSides.Top)).navigationBarsPadding()) {
            // Top bar, like the iOS toolbar
            Row(
                modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(Icons.Filled.Home, contentDescription = "Sri Chinmoy Music", tint = CyanEdge,
                    modifier = Modifier.size(26.dp).clickable(onClick = onOpenLibrary))
                Spacer(Modifier.weight(1f))
                Text("My Songs", color = Color.White, fontWeight = FontWeight.SemiBold, fontSize = 18.sp)
                Spacer(Modifier.weight(1f))
                Icon(Icons.Filled.Add, contentDescription = "Add music from Files", tint = CyanEdge,
                    modifier = Modifier.size(28.dp).clickable(onClick = onAddFromFiles))
            }

            // Album chips: All, then one per album
            if (albums.isNotEmpty()) {
                LazyRow(
                    contentPadding = androidx.compose.foundation.layout.PaddingValues(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    modifier = Modifier.padding(vertical = 8.dp)
                ) {
                    item { Chip("All", selected = album == null) { album = null } }
                    items(albums) { name -> Chip(name, selected = album == name) { album = name } }
                }
            }

            // Song list
            if (shown.isEmpty()) {
                Box(Modifier.weight(1f).fillMaxWidth(), contentAlignment = Alignment.Center) {
                    Text("No songs yet. Tap Sri Chinmoy Music or + to add some.",
                        color = Color.White.copy(alpha = 0.7f), fontSize = 15.sp)
                }
            } else {
                LazyColumn(
                    modifier = Modifier.weight(1f).fillMaxWidth(),
                    contentPadding = androidx.compose.foundation.layout.PaddingValues(
                        start = 16.dp, end = 16.dp, top = 8.dp, bottom = 150.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(shown, key = { it.id }) { song ->
                        // Swipe a song to the left to delete it, as on iOS (onDelete on the list)
                        val dismiss = rememberSwipeToDismissBoxState(
                            confirmValueChange = { value ->
                                if (value == SwipeToDismissBoxValue.Settled) false
                                else { onDelete(song); true }
                            }
                        )
                        SwipeToDismissBox(
                            state = dismiss,
                            enableDismissFromStartToEnd = false,
                            backgroundContent = {
                                // Only while a row is being swiped left; otherwise nothing shows behind it
                                if (dismiss.dismissDirection == SwipeToDismissBoxValue.EndToStart) {
                                    Box(
                                        Modifier.fillMaxSize().clip(RoundedCornerShape(12.dp))
                                            .background(Color(0xFFB3261E)).padding(end = 20.dp),
                                        contentAlignment = Alignment.CenterEnd
                                    ) {
                                        Text("Delete", color = Color.White, fontWeight = FontWeight.SemiBold, fontSize = 15.sp)
                                    }
                                }
                            }
                        ) {
                            SongRow(song, playing = player.current?.id == song.id) {
                                player.queue = shown
                                player.play(song)
                            }
                        }
                    }
                }
            }
        }

        // Mini player, raised above the floating + menu's space (iOS BottomRow)
        player.current?.let { current ->
            AnimatedVisibility(
                visible = !showFull,
                modifier = Modifier.align(Alignment.BottomCenter),
                enter = fadeIn(tween(800, easing = CubicBezierEasing(0.42f, 0f, 0.58f, 1f))),
                exit = fadeOut(tween(800, easing = CubicBezierEasing(0.42f, 0f, 0.58f, 1f)))
            ) {
                MiniPlayer(
                    song = current,
                    isPlaying = player.isPlaying,
                    onToggle = { player.togglePlayPause() },
                    onOpen = { showFull = true },
                    modifier = Modifier.navigationBarsPadding().padding(start = 12.dp, end = 12.dp, bottom = 130.dp)
                )
            }
        }

        // iOS uses easeInOut over 0.8 s for opening and closing the full player; same here, both ways
        val ease = CubicBezierEasing(0.42f, 0f, 0.58f, 1f)
        AnimatedVisibility(
            visible = showFull && player.current != null,
            modifier = Modifier.fillMaxSize(),
            enter = fadeIn(tween(800, easing = ease)) + slideInVertically(tween(800, easing = ease)) { it / 6 },
            exit = fadeOut(tween(800, easing = ease)) + slideOutVertically(tween(800, easing = ease)) { it / 6 }
        ) {
            FullPlayer(player = player, onClose = { showFull = false })
        }
        // Tell the app shell when the full player is open, so the + menu hides (iOS hides its tab bar here)
        LaunchedEffect(showFull) { onFullPlayerChange(showFull) }
    }
}

@Composable
private fun Chip(label: String, selected: Boolean, onClick: () -> Unit) {
    Text(
        text = label,
        color = if (selected) Color(0xFF73FDFF) else Color.White.copy(alpha = 0.6f),
        fontSize = 13.sp,
        fontWeight = FontWeight.SemiBold,
        modifier = Modifier
            .clip(RoundedCornerShape(50))
            .background(if (selected) Color.White.copy(alpha = 0.18f) else Color.Transparent)
            .clickable(onClick = onClick)
            .padding(horizontal = 14.dp, vertical = 7.dp)
    )
}

@Composable
private fun SongRow(song: Song, playing: Boolean, onTap: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(if (playing) Color.White.copy(alpha = 0.08f) else Color.Transparent)
            .clickable(onClick = onTap)
            .padding(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Image(
            painter = painterResource(R.drawable.esraj),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier.size(61.dp).clip(RoundedCornerShape(12.dp))
        )
        Spacer(Modifier.width(12.dp))
        Column(Modifier.weight(1f)) {
            Text(song.name, color = Color.White, fontWeight = FontWeight.SemiBold, fontSize = 13.sp)
            song.artist?.takeIf { it.isNotBlank() }?.let {
                Text(it, color = Color.White.copy(alpha = 0.7f), fontSize = 13.sp)
            }
        }
        if (playing) Icon(Icons.Filled.PlayArrow, contentDescription = "Playing", tint = CyanEdge)
    }
}

@Composable
private fun MiniPlayer(
    song: Song,
    isPlaying: Boolean,
    onToggle: () -> Unit,
    onOpen: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(PlayerFill)
            .clickable(onClick = onOpen)
            .padding(12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Image(
            painter = painterResource(R.drawable.esraj),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier.size(56.dp).clip(RoundedCornerShape(12.dp))
        )
        Spacer(Modifier.width(12.dp))
        Column(Modifier.weight(1f)) {
            Text(song.name, color = Color.White, fontWeight = FontWeight.SemiBold, fontSize = 13.sp)
            song.artist?.takeIf { it.isNotBlank() }?.let {
                Text(it, color = Color.White.copy(alpha = 0.7f), fontSize = 13.sp)
            }
        }
        SymbolButton(if (isPlaying) "⏸" else "▶", size = 30, onClick = onToggle)
    }
}

@Composable
private fun FullPlayer(player: SongPlayer, onClose: () -> Unit) {
    val song = player.current ?: return
    // Back closes the full player, like the iOS Back button
    androidx.activity.compose.BackHandler(onBack = onClose)
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xF2110A40))
            .windowInsetsPadding(WindowInsets.safeDrawing.only(WindowInsetsSides.Top))
            .navigationBarsPadding()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        // Back in the centre, with no arrow
        Text(
            text = "Back",
            color = CyanEdge,
            fontWeight = FontWeight.SemiBold,
            fontSize = 19.sp,
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth().clickable(onClick = onClose).padding(8.dp)
        )
        Spacer(Modifier.height(12.dp))
        Image(
            painter = painterResource(R.drawable.esraj),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier.size(260.dp).clip(RoundedCornerShape(12.dp))
        )
        Spacer(Modifier.height(20.dp))
        Text(song.name, color = Color.White, fontWeight = FontWeight.SemiBold, fontSize = 16.sp)
        song.artist?.takeIf { it.isNotBlank() }?.let {
            Text(it, color = Color.White.copy(alpha = 0.7f), fontSize = 14.sp)
        }

        Spacer(Modifier.height(20.dp))
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text(format(player.positionMs), color = Color.White, fontSize = 12.sp)
            Text(format(player.durationMs), color = Color.White, fontSize = 12.sp)
        }
        Slider(
            value = player.positionMs.toFloat(),
            onValueChange = { player.seekTo(it.toInt()) },
            valueRange = 0f..(player.durationMs.coerceAtLeast(1)).toFloat(),
            colors = SliderDefaults.colors(thumbColor = Color.White, activeTrackColor = Color.White),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(24.dp))
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(36.dp)) {
            SymbolButton("⏮", size = 34) { player.previous() }
            SymbolButton(if (player.isPlaying) "⏸" else "▶", size = 52) { player.togglePlayPause() }
            SymbolButton("⏭", size = 34) { player.next() }
        }

        Spacer(Modifier.height(30.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(40.dp), verticalAlignment = Alignment.CenterVertically) {
            Text(
                text = "⇄ Shuffle",
                color = if (player.shuffle) CyanEdge else Color.White.copy(alpha = 0.6f),
                fontSize = 14.sp,
                modifier = Modifier.clickable { player.toggleShuffle() }
            )
            Text(
                text = when (player.repeat) {
                    SongPlayer.Repeat.OFF -> "↻ Repeat"
                    SongPlayer.Repeat.ALL -> "↻ All"
                    SongPlayer.Repeat.ONE -> "↻ One"
                },
                color = if (player.repeat == SongPlayer.Repeat.OFF) Color.White.copy(alpha = 0.6f) else CyanEdge,
                fontSize = 14.sp,
                modifier = Modifier.clickable { player.cycleRepeat() }
            )
        }
    }
}

private fun format(ms: Int): String {
    val total = ms / 1000
    return "%d:%02d".format(total / 60, total % 60)
}

@Composable
private fun SymbolButton(symbol: String, size: Int, onClick: () -> Unit) {
    Text(
        text = symbol,
        color = Color.White,
        fontSize = size.sp,
        textAlign = TextAlign.Center,
        modifier = Modifier.clip(CircleShape).clickable(onClick = onClick).padding(8.dp)
    )
}
