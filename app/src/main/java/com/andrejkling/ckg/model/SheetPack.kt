package com.andrejkling.ckg.model

import android.content.Context
import com.google.android.play.core.assetpacks.AssetPackState
import com.google.android.play.core.assetpacks.AssetPackStateUpdateListener
import com.google.android.play.core.assetpacks.model.AssetPackStatus
import com.google.android.play.core.assetpacks.AssetPackManagerFactory
import java.io.File
import kotlin.coroutines.resume
import kotlinx.coroutines.suspendCancellableCoroutine

// The exercise sheets come from the on-demand asset pack "exercise_sheets" (module :sheets).
// The first time, Play downloads the pack; after that it is already on the phone.
object SheetPack {

    const val NAME = "exercise_sheets"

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

            val listener = object : AssetPackStateUpdateListener {
                override fun onStateUpdate(state: AssetPackState) {
                    if (state.name() != NAME) return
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
            manager.fetch(listOf(NAME))
            cont.invokeOnCancellation { manager.unregisterListener(listener) }
        }
}
