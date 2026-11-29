package com.andrejkling.ckg.model

import android.content.Context
import org.json.JSONArray
import org.json.JSONObject
import java.util.UUID

data class Book(
    val id: String = UUID.randomUUID().toString(),
    val title: String,
    val author: String,
    val synopsis: String = "",
    val coverPath: String? = null     // JPEG file in the app's files folder, like the iOS cover data
)

// Books saved on the phone as a JSON file (the iOS app uses SwiftData).
class BooksStore(private val context: Context) {

    /// Copies a picked picture into the app's files folder and returns its path
    fun saveCover(bytes: ByteArray, bookId: String): String {
        val out = java.io.File(context.filesDir, "cover-$bookId.jpg")
        out.writeBytes(bytes)
        return out.absolutePath
    }


    private val file get() = java.io.File(context.filesDir, "books.json")

    fun load(): List<Book> {
        if (!file.exists()) return emptyList()
        val array = JSONArray(file.readText())
        return (0 until array.length()).map {
            val o = array.getJSONObject(it)
            Book(
                id = o.getString("id"),
                title = o.getString("title"),
                author = o.getString("author"),
                synopsis = o.optString("synopsis", ""),
                coverPath = o.optString("cover", "").ifEmpty { null }
            )
        }
    }

    fun save(books: List<Book>) {
        val array = JSONArray()
        books.forEach { b ->
            array.put(
                JSONObject()
                    .put("id", b.id)
                    .put("title", b.title)
                    .put("author", b.author)
                    .put("synopsis", b.synopsis)
                    .put("cover", b.coverPath ?: "")
            )
        }
        file.writeText(array.toString())
    }
}
