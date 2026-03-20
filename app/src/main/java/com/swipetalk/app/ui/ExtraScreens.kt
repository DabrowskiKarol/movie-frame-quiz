package com.swipetalk.app.ui

import android.content.Context
import android.content.Intent
import android.graphics.Bitmap
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.Share
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.AssistChip
import androidx.compose.material3.AssistChipDefaults
import androidx.compose.material3.Button
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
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
import com.swipetalk.app.store.Translations
import com.swipetalk.app.viewmodel.MainUiState

@Composable
internal fun StoriesScreen(
    state: MainUiState,
    onShareQuestion: (QuestionCard) -> Unit,
    onShareInvite: () -> Unit,
) {
    val lang = state.settings.language
    val featured = state.favorites.firstOrNull() ?: state.dailyQuestion
    val qrBitmap = remember(state.inviteLink) { createQrBitmap(state.inviteLink) }

    LazyColumn(
        modifier = Modifier.statusBarsPadding(),
        contentPadding = PaddingValues(start = 20.dp, end = 20.dp, top = 12.dp, bottom = 120.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        item {
            SectionHeader(title = Translations.get("story_template", lang), subtitle = Translations.get("story_screenshot", lang))
            featured?.let { card ->
                StoryPreviewCard(card, lang)
                Spacer(Modifier.height(12.dp))
                Button(onClick = { onShareQuestion(card) }) {
                    Icon(Icons.Rounded.Share, contentDescription = null)
                    Spacer(Modifier.width(8.dp))
                    Text(Translations.get("share_question", lang))
                }
            }
        }
        item {
            SectionHeader(title = Translations.get("qr_invite", lang), subtitle = Translations.get("bring_more_players", lang))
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
                Button(onClick = onShareInvite) { Text(Translations.get("share_invite", lang)) }
            }
        }
        item { SectionHeader(title = Translations.get("favorites", lang), subtitle = Translations.get("saved_for_later", lang)) }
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
    onOpenLanguage: () -> Unit,
) {
    val lang = state.settings.language
    var showPlayersDialog by rememberSaveable { mutableStateOf(false) }
    var showQuestionDialog by rememberSaveable { mutableStateOf(false) }
    var selectedCategoryId by rememberSaveable { mutableStateOf(state.categories.firstOrNull()?.id ?: "") }

    if (showPlayersDialog) {
        var rawPlayers by rememberSaveable { mutableStateOf(state.settings.players.joinToString(", ")) }
        AlertDialog(
            onDismissRequest = { showPlayersDialog = false },
            title = { Text(Translations.get("multiplayer_order", lang)) },
            text = {
                OutlinedTextField(
                    value = rawPlayers,
                    onValueChange = { rawPlayers = it },
                    label = { Text(Translations.get("multiplayer", lang)) },
                    supportingText = { Text(Translations.get("players_sep", lang)) },
                )
            },
            confirmButton = {
                TextButton(onClick = {
                    onSavePlayers(rawPlayers)
                    showPlayersDialog = false
                }) { Text(Translations.get("save", lang)) }
            },
            dismissButton = {
                TextButton(onClick = { showPlayersDialog = false }) { Text(Translations.get("cancel", lang)) }
            },
        )
    }

    if (showQuestionDialog) {
        var prompt by rememberSaveable { mutableStateOf("") }
        var detail by rememberSaveable { mutableStateOf("") }
        var spicy by rememberSaveable { mutableStateOf(false) }
        AlertDialog(
            onDismissRequest = { showQuestionDialog = false },
            title = { Text(Translations.get("add_custom_question", lang)) },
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
                    OutlinedTextField(value = prompt, onValueChange = { prompt = it }, label = { Text(Translations.get("prompt", lang)) })
                    OutlinedTextField(value = detail, onValueChange = { detail = it }, label = { Text(Translations.get("details", lang)) })
                    SettingsRow(Translations.get("mark_as_spicy", lang), spicy, onChange = { spicy = it })
                }
            },
            confirmButton = {
                TextButton(onClick = {
                    onAddCustomQuestion(selectedCategoryId, prompt, detail, spicy)
                    showQuestionDialog = false
                }) { Text(Translations.get("add", lang)) }
            },
            dismissButton = {
                TextButton(onClick = { showQuestionDialog = false }) { Text(Translations.get("cancel", lang)) }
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
                Text(Translations.get("subscription", lang), color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(8.dp))
                Text(
                    if (state.premiumUnlocked) Translations.get("premium_preview_enabled", lang) else Translations.get("free_tier_active", lang),
                    style = MaterialTheme.typography.bodyLarge,
                )
                Spacer(Modifier.height(12.dp))
                Button(onClick = { onSetPremium(!state.premiumUnlocked) }) {
                    Text(if (state.premiumUnlocked) Translations.get("disable_premium", lang) else Translations.get("enable_premium", lang))
                }
            }
        }
        item {
            SectionHeader(title = Translations.get("general", lang), subtitle = Translations.get("app_preferences", lang))
            GlassPanel {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable(onClick = onOpenLanguage),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Text(Translations.get("app_language", lang), style = MaterialTheme.typography.bodyLarge)
                    Text(
                        text = state.settings.language.uppercase(),
                        color = MaterialTheme.colorScheme.primary,
                        fontWeight = FontWeight.Bold,
                    )
                }
            }
        }
        item {
            SectionHeader(title = Translations.get("modes", lang), subtitle = Translations.get("tune_the_vibe", lang))
            GlassPanel {
                SettingsRow(Translations.get("spicy_mode", lang), state.settings.spicyMode, onToggleSpicy)
                SettingsRow(Translations.get("drinking_mode", lang), state.settings.drinkingMode, onToggleDrinking)
                SettingsRow(Translations.get("safe_mode", lang), state.settings.safeMode, onToggleSafe)
            }
        }
        item {
            SectionHeader(title = Translations.get("multiplayer", lang), subtitle = Translations.get("turn_indicator", lang))
            GlassPanel {
                Text(state.settings.players.joinToString(" | "))
                Spacer(Modifier.height(12.dp))
                Button(onClick = { showPlayersDialog = true }) { Text(Translations.get("edit_players", lang)) }
            }
        }
        item {
            SectionHeader(title = Translations.get("custom_questions", lang), subtitle = Translations.get("host_created_cards", lang))
            GlassPanel {
                Button(onClick = { showQuestionDialog = true }) { Text(Translations.get("add_custom_card", lang)) }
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
internal fun LanguageScreen(
    currentLanguage: String,
    onLanguageSelected: (String) -> Unit,
    onBack: () -> Unit,
) {
    val languages = listOf(
        "en" to "English",
        "pl" to "Polski",
        "es" to "Español",
        "it" to "Italiano",
        "de" to "Deutsch",
        "ru" to "Русский",
        "uk" to "Українська",
    )

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .statusBarsPadding()
            .padding(horizontal = 20.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            IconButton(onClick = onBack) {
                Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back")
            }
            Text(Translations.get("select_language", currentLanguage), style = MaterialTheme.typography.headlineSmall)
        }

        LazyColumn(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            items(languages) { (code, name) ->
                LanguageItem(
                    name = name,
                    selected = currentLanguage == code,
                    onClick = { onLanguageSelected(code) },
                )
            }
        }
    }
}

@Composable
private fun LanguageItem(name: String, selected: Boolean, onClick: () -> Unit) {
    Surface(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        color = if (selected) MaterialTheme.colorScheme.primary.copy(alpha = 0.12f) else MaterialTheme.colorScheme.surface.copy(alpha = 0.7f),
        border = if (selected) null else androidx.compose.foundation.BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.12f)),
    ) {
        Row(
            modifier = Modifier.padding(20.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(name, style = MaterialTheme.typography.titleMedium, color = if (selected) MaterialTheme.colorScheme.primary else Color.Unspecified)
            if (selected) {
                Icon(Icons.Rounded.Check, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
            }
        }
    }
}

@Composable
internal fun PremiumScreen(
    isPremium: Boolean,
    onBack: () -> Unit,
    onUnlock: () -> Unit,
    lang: String,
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
                TextButton(onClick = onBack) { Text(Translations.get("close", lang)) }
                AssistChip(
                    onClick = {},
                    label = { Text(Translations.get("premium_access", lang)) },
                    colors = AssistChipDefaults.assistChipColors(
                        containerColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.14f),
                        labelColor = MaterialTheme.colorScheme.primary,
                    ),
                )
            }
        }
        item { Text(Translations.get("unlock_experience", lang), style = MaterialTheme.typography.headlineLarge) }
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
                Text(Translations.get("expansion_packs", lang), color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(8.dp))
                Text(Translations.get("expansion_desc", lang))
            }
        }
        item {
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                PricingCard(Translations.get("monthly", lang), "$4.99", "/month", false, lang, modifier = Modifier.weight(1f))
                PricingCard(Translations.get("yearly", lang), "$29.99", "/year", true, lang, modifier = Modifier.weight(1f))
            }
        }
        item {
            Button(
                onClick = onUnlock,
                modifier = Modifier.fillMaxWidth(),
            ) {
                Text(if (isPremium) Translations.get("premium_active", lang) else Translations.get("try_7_days", lang))
            }
        }
    }
}

@Composable
private fun StoryPreviewCard(card: QuestionCard, lang: String) {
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
            Text(Translations.get("swipetalk_story", lang), color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
            Text(card.prompt, style = MaterialTheme.typography.headlineMedium)
            Text(card.detail, color = MaterialTheme.colorScheme.secondary)
        }
    }
}

@Composable
private fun PricingCard(label: String, price: String, period: String, highlighted: Boolean, lang: String, modifier: Modifier = Modifier) {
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
                Text(Translations.get("best_value", lang), color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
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

internal fun shareText(context: Context, text: String, lang: String) {
    val intent = Intent(Intent.ACTION_SEND).apply {
        type = "text/plain"
        putExtra(Intent.EXTRA_TEXT, text)
    }
    context.startActivity(Intent.createChooser(intent, Translations.get("share_swipetalk", lang)))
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
