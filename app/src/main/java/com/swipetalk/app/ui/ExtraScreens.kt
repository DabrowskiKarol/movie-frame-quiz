package com.swipetalk.app.ui

import android.content.Context
import android.content.Intent
import android.graphics.Bitmap
import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.weight
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Share
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.AssistChip
import androidx.compose.material3.AssistChipDefaults
import androidx.compose.material3.Button
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.google.zxing.BarcodeFormat
import com.google.zxing.MultiFormatWriter
import com.swipetalk.app.model.QuestionCard
import com.swipetalk.app.viewmodel.MainUiState

@Composable
internal fun StoriesScreen(
    state: MainUiState,
    onShareQuestion: (QuestionCard) -> Unit,
    onShareInvite: () -> Unit,
) {
    val featured = state.favorites.firstOrNull() ?: state.dailyQuestion
    val qrBitmap = remember(state.inviteLink) { createQrBitmap(state.inviteLink) }

    LazyColumn(
        modifier = Modifier.statusBarsPadding(),
        contentPadding = PaddingValues(start = 20.dp, end = 20.dp, top = 12.dp, bottom = 120.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        item {
            SectionHeader(title = "Story Template", subtitle = "Screenshot-ready")
            featured?.let { card ->
                StoryPreviewCard(card)
                Spacer(Modifier.height(12.dp))
                Button(onClick = { onShareQuestion(card) }) {
                    androidx.compose.material3.Icon(Icons.Rounded.Share, contentDescription = null)
                    Spacer(Modifier.width(8.dp))
                    Text("Share Question")
                }
            }
        }
        item {
            SectionHeader(title = "QR Invite", subtitle = "Bring more players in")
            GlassPanel(horizontalAlignment = Alignment.CenterHorizontally) {
                qrBitmap?.let {
                    androidx.compose.foundation.Image(
                        bitmap = it,
                        contentDescription = "QR invite",
                        modifier = Modifier
                            .size(210.dp)
                            .background(Color.White, RoundedCornerShape(28.dp))
                            .padding(18.dp),
                    )
                }
                Spacer(Modifier.height(12.dp))
                Text(state.inviteLink, textAlign = TextAlign.Center)
                Spacer(Modifier.height(12.dp))
                Button(onClick = onShareInvite) { Text("Share Invite") }
            }
        }
        item { SectionHeader(title = "Favorites", subtitle = "Saved for later") }
        items(state.favorites.take(6)) { MiniQuestionCard(card = it) }
    }
}

@Composable
internal fun ProfileScreen(
    state: MainUiState,
    onSetPremium: (Boolean) -> Unit,
    onToggleSpicy: (Boolean) -> Unit,
    onToggleDrinking: (Boolean) -> Unit,
    onToggleSafe: (Boolean) -> Unit,
    onSavePlayers: (String) -> Unit,
    onAddCustomQuestion: (String, String, String, Boolean) -> Unit,
) {
    var showPlayersDialog by rememberSaveable { mutableStateOf(false) }
    var showQuestionDialog by rememberSaveable { mutableStateOf(false) }
    var selectedCategoryId by rememberSaveable { mutableStateOf(state.categories.firstOrNull()?.id ?: "") }

    if (showPlayersDialog) {
        var rawPlayers by rememberSaveable { mutableStateOf(state.settings.players.joinToString(", ")) }
        AlertDialog(
            onDismissRequest = { showPlayersDialog = false },
            title = { Text("Multiplayer turn order") },
            text = {
                OutlinedTextField(
                    value = rawPlayers,
                    onValueChange = { rawPlayers = it },
                    label = { Text("Players") },
                    supportingText = { Text("Separate names with commas or new lines.") },
                )
            },
            confirmButton = {
                TextButton(onClick = {
                    onSavePlayers(rawPlayers)
                    showPlayersDialog = false
                }) { Text("Save") }
            },
            dismissButton = {
                TextButton(onClick = { showPlayersDialog = false }) { Text("Cancel") }
            },
        )
    }

    if (showQuestionDialog) {
        var prompt by rememberSaveable { mutableStateOf("") }
        var detail by rememberSaveable { mutableStateOf("") }
        var spicy by rememberSaveable { mutableStateOf(false) }
        AlertDialog(
            onDismissRequest = { showQuestionDialog = false },
            title = { Text("Add custom question") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Row(
                        modifier = Modifier.horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        state.categories.filter { it.id != "ultimate-mix" }.forEach { category ->
                            FilterChip(
                                selected = selectedCategoryId == category.id,
                                onClick = { selectedCategoryId = category.id },
                                label = { Text(category.title) },
                            )
                        }
                    }
                    OutlinedTextField(value = prompt, onValueChange = { prompt = it }, label = { Text("Prompt") })
                    OutlinedTextField(value = detail, onValueChange = { detail = it }, label = { Text("Details") })
                    SettingsRow("Mark as spicy", spicy, onChange = { spicy = it })
                }
            },
            confirmButton = {
                TextButton(onClick = {
                    onAddCustomQuestion(selectedCategoryId, prompt, detail, spicy)
                    showQuestionDialog = false
                }) { Text("Add") }
            },
            dismissButton = {
                TextButton(onClick = { showQuestionDialog = false }) { Text("Cancel") }
            },
        )
    }

    LazyColumn(
        modifier = Modifier.statusBarsPadding(),
        contentPadding = PaddingValues(start = 20.dp, end = 20.dp, top = 12.dp, bottom = 120.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        item {
            GlassPanel {
                Text("Subscription", color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(8.dp))
                Text(
                    if (state.premiumUnlocked) "Premium preview is enabled." else "Free tier active with 5 categories and a daily swipe cap.",
                    style = MaterialTheme.typography.bodyLarge,
                )
                Spacer(Modifier.height(12.dp))
                Button(onClick = { onSetPremium(!state.premiumUnlocked) }) {
                    Text(if (state.premiumUnlocked) "Disable Premium Preview" else "Enable Premium Preview")
                }
            }
        }
        item {
            SectionHeader(title = "Modes", subtitle = "Tune the vibe")
            GlassPanel {
                SettingsRow("Spicy mode", state.settings.spicyMode, onToggleSpicy)
                SettingsRow("Drinking mode", state.settings.drinkingMode, onToggleDrinking)
                SettingsRow("Safe mode", state.settings.safeMode, onToggleSafe)
            }
        }
        item {
            SectionHeader(title = "Multiplayer", subtitle = "Turn indicator")
            GlassPanel {
                Text(state.settings.players.joinToString(" | "))
                Spacer(Modifier.height(12.dp))
                Button(onClick = { showPlayersDialog = true }) { Text("Edit Players") }
            }
        }
        item {
            SectionHeader(title = "Custom Questions", subtitle = "Host-created cards")
            GlassPanel {
                Button(onClick = { showQuestionDialog = true }) { Text("Add Custom Card") }
                if (state.customQuestions.isNotEmpty()) {
                    Spacer(Modifier.height(12.dp))
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        state.customQuestions.take(6).forEach { MiniQuestionCard(card = it) }
                    }
                }
            }
        }
    }
}

@Composable
internal fun PremiumScreen(
    isPremium: Boolean,
    onBack: () -> Unit,
    onUnlock: () -> Unit,
) {
    LazyColumn(
        modifier = Modifier.statusBarsPadding(),
        contentPadding = PaddingValues(start = 20.dp, end = 20.dp, top = 12.dp, bottom = 40.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                TextButton(onClick = onBack) { Text("Close") }
                AssistChip(
                    onClick = {},
                    label = { Text("Premium Access") },
                    colors = AssistChipDefaults.assistChipColors(
                        containerColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.14f),
                        labelColor = MaterialTheme.colorScheme.primary,
                    ),
                )
            }
        }
        item { Text("Unlock the Full SwipeTalk Experience", style = MaterialTheme.typography.headlineLarge) }
        items(
            listOf(
                "All 20 categories and Ultimate Mix",
                "Unlimited daily swipes",
                "Spicy + late night decks",
                "AI generator and custom decks",
                "No ad interruptions",
            ),
        ) { feature ->
            GlassPanel { Text(feature, style = MaterialTheme.typography.titleMedium) }
        }
        item {
            GlassPanel {
                Text("Expansion Packs", color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(8.dp))
                Text("Weekly packs, seasonal decks and party expansions slot naturally into the premium flow.")
            }
        }
        item {
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                PricingCard("MONTHLY", "$4.99", "/month", false, modifier = Modifier.weight(1f))
                PricingCard("YEARLY", "$29.99", "/year", true, modifier = Modifier.weight(1f))
            }
        }
        item {
            Button(
                onClick = onUnlock,
                modifier = Modifier.fillMaxWidth(),
            ) {
                Text(if (isPremium) "Premium Active" else "Try 7 Days Free")
            }
        }
    }
}

@Composable
private fun StoryPreviewCard(card: QuestionCard) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(34.dp),
        color = MaterialTheme.colorScheme.surface.copy(alpha = 0.9f),
        shadowElevation = 14.dp,
    ) {
        Column(
            modifier = Modifier
                .background(
                    brush = Brush.linearGradient(
                        colors = listOf(MaterialTheme.colorScheme.primary.copy(alpha = 0.22f), Color.Transparent),
                    ),
                )
                .padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Text("SwipeTalk Story", color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
            Text(card.prompt, style = MaterialTheme.typography.headlineMedium)
            Text(card.detail, color = MaterialTheme.colorScheme.secondary)
        }
    }
}

@Composable
private fun PricingCard(label: String, price: String, period: String, highlighted: Boolean, modifier: Modifier = Modifier) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(28.dp),
        color = MaterialTheme.colorScheme.surface.copy(alpha = 0.9f),
        shadowElevation = 12.dp,
    ) {
        Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Text(label, color = MaterialTheme.colorScheme.secondary, fontWeight = FontWeight.Bold)
            Text(price, style = MaterialTheme.typography.headlineMedium)
            Text(period, color = MaterialTheme.colorScheme.secondary)
            if (highlighted) {
                Text("Best Value", color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Composable
internal fun SettingsRow(label: String, value: Boolean, onChange: (Boolean) -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(label, style = MaterialTheme.typography.bodyLarge)
        Switch(checked = value, onCheckedChange = onChange)
    }
}

internal fun shareText(context: Context, text: String) {
    val intent = Intent(Intent.ACTION_SEND).apply {
        type = "text/plain"
        putExtra(Intent.EXTRA_TEXT, text)
    }
    context.startActivity(Intent.createChooser(intent, "Share SwipeTalk"))
}

private fun createQrBitmap(content: String): ImageBitmap? {
    return runCatching {
        val size = 640
        val matrix = MultiFormatWriter().encode(content, BarcodeFormat.QR_CODE, size, size)
        val bitmap = Bitmap.createBitmap(size, size, Bitmap.Config.ARGB_8888)
        for (x in 0 until size) {
            for (y in 0 until size) {
                bitmap.setPixel(x, y, if (matrix[x, y]) android.graphics.Color.BLACK else android.graphics.Color.WHITE)
            }
        }
        bitmap.asImageBitmap()
    }.getOrNull()
}
