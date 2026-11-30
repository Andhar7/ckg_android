package com.andrejkling.ckg.ui.screens.club

import android.content.Context
import android.graphics.Bitmap
import android.graphics.pdf.PdfRenderer
import android.os.ParcelFileDescriptor
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.produceState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.andrejkling.ckg.model.SheetPack
import com.andrejkling.ckg.ui.components.CKGBackground
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.File

// The original exercise sheet (iOS ClubPDFView): all pages, scrollable, with Close.
// The sheets are assets named exer_N.pdf.
@Composable
fun ClubPdfView(number: Int, onClose: () -> Unit) {
    val context = LocalContext.current
    BackHandler(onBack = onClose)

    var status by remember { mutableStateOf("Preparing the exercise sheet…") }

    // null = still loading; empty = no sheet for this exercise
    val pages by produceState<List<Bitmap>?>(initialValue = null, number) {
        val folder = SheetPack.folder(context) { status = it }
        value = if (folder == null) emptyList()
        else withContext(Dispatchers.IO) { renderSheet(context, File(folder, "exer_$number.pdf")) }
    }

    CKGBackground {
        Column(Modifier.fillMaxSize().statusBarsPadding().navigationBarsPadding()) {
            Row(
                Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 14.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    "Daily exercise $number",
                    color = Color.White,
                    fontFamily = FontFamily.Serif,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 17.sp
                )
                Spacer(Modifier.weight(1f))
                Text(
                    "Close",
                    color = Color.White.copy(alpha = 0.8f),
                    fontFamily = FontFamily.Serif,
                    fontSize = 15.sp,
                    modifier = Modifier.clickable(onClick = onClose).padding(8.dp)
                )
            }

            val loaded = pages
            when {
                loaded == null -> Column(
                    Modifier.fillMaxSize().padding(20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    CircularProgressIndicator(color = Color.White)
                    Text(
                        status,
                        color = Color.White.copy(alpha = 0.8f),
                        fontFamily = FontFamily.Serif,
                        fontSize = 14.sp
                    )
                }
                loaded.isEmpty() -> Text(
                    "This exercise sheet is not available.",
                    color = Color.White.copy(alpha = 0.7f),
                    fontFamily = FontFamily.Serif,
                    modifier = Modifier.padding(20.dp)
                )
                else -> LazyColumn(Modifier.fillMaxSize()) {
                    items(loaded) { page ->
                        Image(
                            bitmap = page.asImageBitmap(),
                            contentDescription = null,
                            contentScale = ContentScale.FillWidth,
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                }
            }
        }
    }
}

// Renders each page of the sheet to a bitmap, one screen-width wide
private fun renderSheet(context: Context, file: File): List<Bitmap> {
    if (!file.exists()) return emptyList()
    val width = context.resources.displayMetrics.widthPixels
    val descriptor = ParcelFileDescriptor.open(file, ParcelFileDescriptor.MODE_READ_ONLY)
    return PdfRenderer(descriptor).use { renderer ->
        (0 until renderer.pageCount).map { index ->
            renderer.openPage(index).use { page ->
                val height = (width * page.height / page.width.toFloat()).toInt()
                val bitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888)
                bitmap.eraseColor(android.graphics.Color.WHITE)
                page.render(bitmap, null, null, PdfRenderer.Page.RENDER_MODE_FOR_DISPLAY)
                bitmap
            }
        }
    }
}
