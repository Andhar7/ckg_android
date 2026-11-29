package com.andrejkling.ckg.model

import android.media.MediaPlayer
import androidx.compose.runtime.Stable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue

// Playback for My Songs, like the iOS MusicModel: play/pause, previous and next, shuffle, repeat.
@Stable
class SongPlayer {

    enum class Repeat { OFF, ALL, ONE }

    var queue by mutableStateOf<List<Song>>(emptyList())
    var current by mutableStateOf<Song?>(null)
    var isPlaying by mutableStateOf(false)
    var positionMs by mutableStateOf(0)
    var durationMs by mutableStateOf(0)
    var shuffle by mutableStateOf(false)
    var repeat by mutableStateOf(Repeat.OFF)

    private var player: MediaPlayer? = null

    fun play(song: Song) {
        release()
        val mp = MediaPlayer()
        mp.setDataSource(song.file)
        mp.prepare()
        mp.setOnCompletionListener { onFinished() }
        mp.start()
        player = mp
        current = song
        durationMs = mp.duration
        positionMs = 0
        isPlaying = true
    }

    fun togglePlayPause() {
        val mp = player ?: current?.let { play(it); return } ?: return
        if (mp.isPlaying) {
            mp.pause(); isPlaying = false
        } else {
            mp.start(); isPlaying = true
        }
    }

    fun seekTo(ms: Int) {
        player?.seekTo(ms)
        positionMs = ms
    }

    /// Called by the screen once a second while a song plays
    fun tick() {
        player?.let { if (it.isPlaying) positionMs = it.currentPosition }
    }

    fun next() = step(+1)
    fun previous() = step(-1)

    private fun step(direction: Int) {
        val list = queue
        val index = list.indexOfFirst { it.id == current?.id }
        if (list.isEmpty() || index < 0) return
        val target = index + direction
        when {
            target in list.indices -> play(list[target])
            repeat == Repeat.ALL -> play(list[if (direction > 0) 0 else list.size - 1])
            else -> stop()
        }
    }

    private fun onFinished() {
        when (repeat) {
            Repeat.ONE -> current?.let { play(it) }
            else -> next()
        }
    }

    fun toggleShuffle() {
        shuffle = !shuffle
        queue = if (shuffle) queue.shuffled() else queue
    }

    fun cycleRepeat() {
        repeat = when (repeat) {
            Repeat.OFF -> Repeat.ALL
            Repeat.ALL -> Repeat.ONE
            Repeat.ONE -> Repeat.OFF
        }
    }

    fun stop() {
        release()
        isPlaying = false
    }

    private fun release() {
        player?.release()
        player = null
    }
}
