package com.andrejkling.ckg.ui.screens.club

import androidx.compose.foundation.layout.WindowInsetsSides
import androidx.compose.foundation.layout.only
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Build
import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.Crossfade
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.andrejkling.ckg.model.ClubCard
import com.andrejkling.ckg.model.clubExercises
import com.andrejkling.ckg.ui.components.CKGBackground
import com.andrejkling.ckg.ui.components.TipCard
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

private val ClubCyan = Color(0xFF00FFF2)
private val ClubCardBlue = Color(0xFF2B5FD9)
private val Serif = FontFamily.Serif

// The Club tab (iOS ClubChoosingView): reveal three blurred practices, pick one to read it.
@Composable
fun ClubScreen(onRevealChange: (Boolean) -> Unit) {
    val context = LocalContext.current
    val prefs = remember { context.getSharedPreferences("ckg_tips", Context.MODE_PRIVATE) }
    var tipDismissed by remember { mutableStateOf(prefs.getBoolean("club_tip_dismissed", false)) }
    val scope = rememberCoroutineScope()

    var pool by remember { mutableStateOf(clubExercises.shuffled()) }
    var found by remember { mutableStateOf<List<ClubCard>>(emptyList()) }
    var revealed by remember { mutableStateOf(false) }
    var chosen by remember { mutableStateOf<ClubCard?>(null) }
    var showDetail by remember { mutableStateOf(false) }

    // The tab bar hides while cards are showing, as on iOS
    LaunchedEffect(revealed) { onRevealChange(revealed) }

    Box(Modifier.fillMaxSize()) {

        Column(Modifier.fillMaxSize().windowInsetsPadding(WindowInsets.safeDrawing)) {

            // Reveal or shuffle again
            Text(
                text = if (revealed) "↺  Shuffle again" else "+  Reveal 3 practices",
                color = Color.White,
                fontFamily = Serif,
                fontWeight = FontWeight.SemiBold,
                fontSize = 16.sp,
                modifier = Modifier
                    .align(Alignment.CenterHorizontally)
                    .padding(top = 24.dp)
                    .clip(RoundedCornerShape(50))
                    .border(1.dp, Color.White.copy(alpha = 0.6f), RoundedCornerShape(50))
                    .clickable {
                        if (revealed) {
                            revealed = false
                            scope.launch {
                                delay(300)
                                found = emptyList()
                                pool = clubExercises.shuffled()
                            }
                        } else {
                            found = pool.take(3)
                            revealed = true
                        }
                    }
                    .padding(horizontal = 20.dp, vertical = 10.dp)
            )

            if (!tipDismissed) {
                TipCard(
                    title = "Choose your practice",
                    message = "Tap Reveal 3 practices to see three cards. Their images are blurred, so let your soul choose. Tap a card to read the practice, or tap its picture to open the original sheet. Shuffle again gives new cards.",
                    onDismiss = {
                        tipDismissed = true
                        prefs.edit().putBoolean("club_tip_dismissed", true).apply()
                    },
                    modifier = Modifier.padding(horizontal = 24.dp, vertical = 12.dp)
                )
            }

            Spacer(Modifier.weight(1f))

            AnimatedVisibility(
                visible = revealed,
                modifier = Modifier.fillMaxWidth(),
                enter = fadeIn(tween(500)) + scaleIn(tween(500), initialScale = 0.88f),
                exit = fadeOut(tween(400))
            ) {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(22.dp)
                ) {
                    Row(horizontalArrangement = Arrangement.spacedBy(12.dp), verticalAlignment = Alignment.CenterVertically) {
                        found.forEach { card ->
                            RevealCard(card) {
                                chosen = card
                                showDetail = true
                            }
                        }
                    }
                    Text(
                        text = "Please choose your practice",
                        color = Color.White.copy(alpha = 0.55f),
                        fontFamily = Serif,
                        fontStyle = FontStyle.Italic,
                        fontWeight = FontWeight.Light,
                        fontSize = 13.sp
                    )
                }
            }

            Spacer(Modifier.weight(1f))
        }

        // Detail overlay: the chosen card, opened from its tile
        val detail = chosen
        AnimatedVisibility(
            visible = showDetail && detail != null,
            // Swallow taps here, so the revealed cards underneath cannot be tapped through the detail view
            modifier = Modifier.fillMaxSize().clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = null
            ) {},
            enter = fadeIn(tween(300)),
            exit = fadeOut(tween(300))
        ) {
            if (detail != null) {
                ClubDetail(card = detail, onBack = { showDetail = false })
            }
        }
    }
}

// One blurred tile of the three revealed cards
@Composable
private fun RevealCard(card: ClubCard, onTap: () -> Unit) {
    val shape = RoundedCornerShape(16.dp)
    Box(
        Modifier
            .size(100.dp, 130.dp)
            .clip(shape)
            .background(Color.White.copy(alpha = 0.04f))
            .border(1.2.dp, ClubCyan.copy(alpha = 0.55f), shape)
            .clickable(onClick = onTap)
    ) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            // Android 12 and newer: the picture is blurred
            Image(
                painter = painterResource(clubPicture(card.imageRes)),
                contentDescription = card.title,
                contentScale = ContentScale.Fit,
                modifier = Modifier.fillMaxSize().padding(10.dp).blur(12.dp)
            )
        } else {
            // Older Android: blur is not available, so the card is shown as a blue tile
            Box(Modifier.fillMaxSize().background(ClubCardBlue))
        }
    }
}

// The card in full: front (picture, title, description) or back (practice and poem)
@Composable
private fun ClubDetail(card: ClubCard, onBack: () -> Unit) {
    var showPractice by remember(card.imageRes) { mutableStateOf(false) }
    var pdfNumber by remember(card.imageRes) { mutableStateOf<Int?>(null) }
    BackHandler(onBack = onBack)

    CKGBackground {
        BoxWithConstraints(Modifier.fillMaxSize().windowInsetsPadding(WindowInsets.safeDrawing)) {
            val screenWidth = maxWidth
            val screenHeight = maxHeight
            // Back, at the top in the centre, with no arrow
            Text(
                text = "Back",
                color = Color.White,
                fontFamily = Serif,
                fontWeight = FontWeight.SemiBold,
                fontSize = 17.sp,
                modifier = Modifier.align(Alignment.TopCenter).padding(top = 16.dp).clickable(onClick = onBack).padding(8.dp)
            )

            // The card or practice sits in the middle of the screen
            Column(
                Modifier.fillMaxSize().padding(top = 56.dp, bottom = 16.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(21.dp, Alignment.CenterVertically)
            ) {

                Crossfade(targetState = showPractice, label = "club-flip") { practice ->
                    if (!practice) {
                        ClubFront(
                            card,
                            width = screenWidth - 60.dp,
                            height = screenHeight / 2.5f,
                            onPictureTap = { pdfNumber = card.imageRes.removePrefix("exer_").toIntOrNull() }
                        )
                    } else {
                        ClubPractice(card, width = screenWidth - 40.dp, height = screenHeight / 2)
                    }
                }

                Text(
                    text = if (showPractice) "Back to Card" else "Show Practice & Poem",
                    color = Color.White,
                    fontFamily = Serif,
                    fontSize = 15.sp,
                    modifier = Modifier
                        .clip(RoundedCornerShape(50))
                        .border(1.dp, Color.White.copy(alpha = 0.4f), RoundedCornerShape(50))
                        .clickable { showPractice = !showPractice }
                        .padding(horizontal = 20.dp, vertical = 8.dp)
                )
            }
        }
    }
    // The original exercise sheet, on top of the card
    pdfNumber?.let { number -> ClubPdfView(number = number, onClose = { pdfNumber = null }) }
}

@Composable
private fun ClubFront(
    card: ClubCard,
    width: androidx.compose.ui.unit.Dp,
    height: androidx.compose.ui.unit.Dp,
    onPictureTap: () -> Unit
) {
    val shape = RoundedCornerShape(24.dp)
    Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Box(
            Modifier
                .size(width, height)
                .clip(shape)
                .border(1.5.dp, ClubCyan.copy(alpha = 0.6f), shape)
                .padding(24.dp)
        ) {
            Image(
                painter = painterResource(clubPicture(card.imageRes)),
                contentDescription = card.title,
                contentScale = ContentScale.Fit,
                modifier = Modifier.fillMaxSize().clickable(onClick = onPictureTap)
            )
        }
        Text(
            text = card.title,
            color = Color.White,
            fontFamily = Serif,
            fontWeight = FontWeight.SemiBold,
            fontSize = 22.sp,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(horizontal = 30.dp)
        )
        Text(
            text = card.description,
            color = Color.White.copy(alpha = 0.8f),
            fontFamily = Serif,
            fontWeight = FontWeight.Light,
            fontSize = 15.sp,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(horizontal = 30.dp)
        )
    }
}

@Composable
private fun ClubPractice(card: ClubCard, width: androidx.compose.ui.unit.Dp, height: androidx.compose.ui.unit.Dp) {
    val context = LocalContext.current
    Column(
        Modifier
            .size(width, height)
            .border(1.5.dp, ClubCyan.copy(alpha = 0.6f), RoundedCornerShape(16.dp))
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp)
    ) {
        Text("Today's Practice", color = ClubCyan.copy(alpha = 0.8f), fontFamily = Serif, fontWeight = FontWeight.SemiBold, fontSize = 14.sp)
        Text(card.practice, color = Color.White, fontFamily = Serif, fontSize = 15.sp)
        HorizontalDivider(color = ClubCyan.copy(alpha = 0.4f))
        Text("Inspiration", color = ClubCyan.copy(alpha = 0.8f), fontFamily = Serif, fontWeight = FontWeight.SemiBold, fontSize = 14.sp)
        Text(
            card.poem,
            color = Color.White,
            fontFamily = Serif,
            fontStyle = FontStyle.Italic,
            fontWeight = FontWeight.Light,
            fontSize = 14.sp
        )
        Text(
            "— ${card.source}",
            color = Color.White.copy(alpha = 0.5f),
            fontFamily = Serif,
            fontWeight = FontWeight.Light,
            fontSize = 12.sp,
            textAlign = TextAlign.End,
            modifier = Modifier.fillMaxWidth()
        )
        // Source links, as on the Self-Transcendence exercise: each opens its page in the browser
        card.sourceUrls.forEachIndexed { index, url ->
            Text(
                text = if (card.sourceUrls.size == 1) "Source link" else "Source link ${index + 1}",
                color = ClubCyan,
                fontFamily = Serif,
                fontSize = 14.sp,
                textDecoration = TextDecoration.Underline,
                modifier = Modifier.clickable {
                    context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url)))
                }
            )
        }
    }
}

// Card pictures are drawables named exer_N (copied from the iOS asset catalog)
@Composable
private fun clubPicture(name: String): Int {
    val context = LocalContext.current
    return remember(name) { context.resources.getIdentifier(name, "drawable", context.packageName) }
}
