package com.andrejkling.ckg.model

import android.content.Context
import android.os.Handler
import android.os.Looper
import com.google.android.play.core.assetpacks.AssetPackState
import com.google.android.play.core.assetpacks.AssetPackStateUpdateListener
import com.google.android.play.core.assetpacks.model.AssetPackStatus
import com.google.android.play.core.assetpacks.AssetPackManagerFactory
import java.io.File
import java.io.IOException
import kotlin.coroutines.resume
import kotlinx.coroutines.suspendCancellableCoroutine

// The exercise sheets come from the on-demand asset pack "exercise_sheets" (module :sheets).
// The first time, Play downloads the pack; after that it is already on the phone.
object SheetPack {

    const val NAME = "exercise_sheets"

    /// The PDF for one exercise: from the installed pack, else from the copy bundled in debug builds,
    /// else downloaded from the pack. Null if none of these work.
    suspend fun pdfFile(context: Context, number: Int, onProgress: (String) -> Unit): File? {
        val name = "exer_$number.pdf"
        val manager = AssetPackManagerFactory.getInstance(context)
        manager.getPackLocation(NAME)?.let { location ->
            File(location.assetsPath(), name).takeIf { it.exists() }?.let { return it }
        }
        bundledCopy(context, name)?.let { return it }
        val folder = folder(context, onProgress) ?: return null
        return File(folder, name).takeIf { it.exists() }
    }

    // Debug builds carry the sheets in their own assets, so a plain Run from Android Studio can show them
    private fun bundledCopy(context: Context, name: String): File? = try {
        val file = File(context.cacheDir, name)
        context.assets.open(name).use { input -> file.outputStream().use { input.copyTo(it) } }
        file
    } catch (e: IOException) {
        null
    }

    /// The folder holding exer_N.pdf, downloading the pack first if needed. Null if it could not be fetched.
    /// onProgress gets a short status line while downloading.
    suspend fun folder(context: Context, onProgress: (String) -> Unit): File? =
        suspendCancellableCoroutine { cont ->
            val manager = AssetPackManagerFactory.getInstance(context)
            fun ready(): File? = manager.getPackLocation(NAME)?.assetsPath()?.let { File(it) }

            ready()?.let {
                cont.resume(it)
                return@suspendCancellableCoroutine
            }

            var sawState = false
            val listener = object : AssetPackStateUpdateListener {
                override fun onStateUpdate(state: AssetPackState) {
                    if (state.name() != NAME) return
                    sawState = true
                    when (state.status()) {
                        AssetPackStatus.DOWNLOADING, AssetPackStatus.TRANSFERRING -> {
                            val total = state.totalBytesToDownload()
                            val percent = if (total > 0) state.bytesDownloaded() * 100 / total else 0
                            onProgress("Downloading the exercise sheets… $percent%")
                        }
                        AssetPackStatus.WAITING_FOR_WIFI -> onProgress("Waiting for Wi-Fi to download the exercise sheets…")
                        AssetPackStatus.COMPLETED -> {
                            manager.unregisterListener(this)
                            if (cont.isActive) cont.resume(ready())
                        }
                        AssetPackStatus.FAILED, AssetPackStatus.CANCELED -> {
                            manager.unregisterListener(this)
                            if (cont.isActive) cont.resume(null)
                        }
                    }
                }
            }
            manager.registerListener(listener)
            // Installs that did not come from Play (for example a plain Run from Android Studio) have no pack:
            // the request fails, or never reports back. Stop waiting in both cases.
            manager.fetch(listOf(NAME)).addOnFailureListener {
                manager.unregisterListener(listener)
                if (cont.isActive) cont.resume(null)
            }
            Handler(Looper.getMainLooper()).postDelayed({
                if (!sawState && cont.isActive) {
                    manager.unregisterListener(listener)
                    cont.resume(null)
                }
            }, 15_000)
            cont.invokeOnCancellation { manager.unregisterListener(listener) }
        }
}
