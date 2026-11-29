package com.andrejkling.ckg.model

import android.content.Context
import org.json.JSONArray
import org.json.JSONObject
import java.io.File
import java.util.UUID

// One song in My Songs. The audio is a file in the app's files folder, like the iOS SongModel data.
data class Song(
    val id: String = UUID.randomUUID().toString(),
    val name: String,
    val artist: String? = null,
    val album: String? = null,
    val file: String,                 // absolute path of the audio file
    val durationMs: Long = 0L
)

// Songs kept on the phone (the iOS app uses SwiftData). Audio bytes go to files; the list goes to songs.json.
class SongStore(private val context: Context) {

    private val listFile get() = File(context.filesDir, "songs.json")

    fun load(): List<Song> {
        if (!listFile.exists()) return emptyList()
        val array = JSONArray(listFile.readText())
        return (0 until array.length()).map {
            val o = array.getJSONObject(it)
            Song(
                id = o.getString("id"),
                name = o.getString("name"),
                artist = o.optString("artist", "").ifEmpty { null },
                album = o.optString("album", "").ifEmpty { null },
                file = o.getString("file"),
                durationMs = o.optLong("durationMs", 0L)
            )
        }
    }

    fun save(songs: List<Song>) {
        val array = JSONArray()
        songs.forEach { s ->
            array.put(
                JSONObject()
                    .put("id", s.id)
                    .put("name", s.name)
                    .put("artist", s.artist ?: "")
                    .put("album", s.album ?: "")
                    .put("file", s.file)
                    .put("durationMs", s.durationMs)
            )
        }
        listFile.writeText(array.toString())
    }

    /// Copies audio bytes into the app's files folder and returns the new file's path
    fun saveAudio(bytes: ByteArray, extension: String): String {
        val out = File(context.filesDir, "song-${UUID.randomUUID()}.$extension")
        out.writeBytes(bytes)
        return out.absolutePath
    }

    fun delete(song: Song) {
        File(song.file).delete()
    }
}

// Title, artist and length from the audio file itself (iOS ImportFileManager reads the same tags)
data class SongInfo(val title: String?, val artist: String?, val durationMs: Long)

fun readMetadata(path: String): SongInfo {
    val retriever = android.media.MediaMetadataRetriever()
    return try {
        retriever.setDataSource(path)
        SongInfo(
            title = retriever.extractMetadata(android.media.MediaMetadataRetriever.METADATA_KEY_TITLE)?.takeIf { it.isNotBlank() },
            artist = retriever.extractMetadata(android.media.MediaMetadataRetriever.METADATA_KEY_ARTIST)?.takeIf { it.isNotBlank() },
            durationMs = retriever.extractMetadata(android.media.MediaMetadataRetriever.METADATA_KEY_DURATION)?.toLongOrNull() ?: 0L
        )
    } catch (e: Exception) {
        SongInfo(null, null, 0L)
    } finally {
        retriever.release()
    }
}
