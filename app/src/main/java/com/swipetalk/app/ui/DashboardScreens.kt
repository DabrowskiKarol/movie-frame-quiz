package com.swipetalk.app.ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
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
import androidx.compose.material.icons.rounded.AllInclusive
import androidx.compose.material.icons.rounded.AutoStories
import androidx.compose.material.icons.rounded.Bedtime
import androidx.compose.material.icons.rounded.Casino
import androidx.compose.material.icons.rounded.Celebration
import androidx.compose.material.icons.rounded.CompareArrows
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.FamilyRestroom
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.FavoriteBorder
import androidx.compose.material.icons.rounded.Groups
import androidx.compose.material.icons.rounded.History
import androidx.compose.material.icons.rounded.LocalFireDepartment
import androidx.compose.material.icons.rounded.Psychology
import androidx.compose.material.icons.rounded.QuestionAnswer
import androidx.compose.material.icons.rounded.School
import androidx.compose.material.icons.rounded.Shuffle
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material.icons.rounded.TravelExplore
import androidx.compose.material.icons.rounded.WbSunny
import androidx.compose.material.icons.rounded.Work
import androidx.compose.material3.AssistChip
import androidx.compose.material3.AssistChipDefaults
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.swipetalk.app.model.AccessTier
import com.swipetalk.app.model.QuestionCard
import com.swipetalk.app.model.QuestionCategory
import com.swipetalk.app.store.Translations
import com.swipetalk.app.ui.theme.GlassWhite
import com.swipetalk.app.viewmodel.MainUiState

@Composable
internal fun PlayScreen(
    state: MainUiState,
    onOpenCategory: (QuestionCategory) -> Unit,
    onOpenPremium: () -> Unit,
) {
    val lang = state.settings.language
    LazyColumn(
        modifier = Modifier.statusBarsPadding(),
        contentPadding = PaddingValues(start = 20.dp, end = 20.dp, top = 12.dp, bottom = 120.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(14.dp)) {
                    Surface(
                        modifier = Modifier.size(54.dp),
                        shape = CircleShape,
                        color = MaterialTheme.colorScheme.surface,
                        shadowElevation = 10.dp,
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Text("S", fontWeight = FontWeight.Black, fontSize = 22.sp)
                        }
                    }
                    Column {
                        Text(Translations.get("welcome_back", lang), color = MaterialTheme.colorScheme.secondary, fontSize = 11.sp)
                        Text(Translations.get("ready_to_swipe", lang), style = MaterialTheme.typography.headlineMedium)
                    }
                }
                AssistChip(
                    onClick = onOpenPremium,
                    label = { Text(if (state.premiumUnlocked) "PREMIUM" else Translations.get("pro", lang)) },
                    colors = AssistChipDefaults.assistChipColors(
                        containerColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.14f),
                        labelColor = MaterialTheme.colorScheme.primary,
                    ),
                )
            }
        }

        if (!state.premiumUnlocked) {
            item {
                GlassPanel {
                    Text(Translations.get("free_today", lang), color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
                    Spacer(Modifier.height(10.dp))
                    Text(
                        "${state.remainingDailySwipes} " + Translations.get("free_desc", lang),
                        style = MaterialTheme.typography.bodyLarge,
                    )
                    Spacer(Modifier.height(14.dp))
                    Button(onClick = onOpenPremium) {
                        Text(Translations.get("unlock_premium", lang))
                    }
                }
            }
        }

        items(state.categories) { category ->
            CategoryCard(
                category = category,
                premiumUnlocked = state.premiumUnlocked,
                lang = lang,
                onClick = { onOpenCategory(category) },
            )
        }
    }
}

@Composable
internal fun ExploreScreen(
    state: MainUiState,
    onSelectMood: (String) -> Unit,
    onGenerateAi: () -> Unit,
    onRandomDeck: () -> Unit,
    onOpenCategory: (QuestionCategory) -> Unit,
) {
    val lang = state.settings.language
    val moods = listOf("Playful", "Deep", "Flirty", "Chaotic", "Cozy")

    LazyColumn(
        modifier = Modifier.statusBarsPadding(),
        contentPadding = PaddingValues(start = 20.dp, end = 20.dp, top = 12.dp, bottom = 120.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        item {
            SectionHeader(title = Translations.get("daily_question", lang), subtitle = Translations.get("fresh_every_day", lang))
            state.dailyQuestion?.let { card ->
                SpotlightCard(
                    title = Translations.get("daily_mode", lang),
                    subtitle = card.prompt,
                    accent = MaterialTheme.colorScheme.primary,
                ) {
                    Button(onClick = {
                        state.categories.firstOrNull { it.id == card.categoryId }?.let(onOpenCategory)
                    }) {
                        Text(Translations.get("open_deck", lang))
                    }
                }
            }
        }
        item {
            SectionHeader(title = Translations.get("ai_generator", lang), subtitle = Translations.get("local_spark", lang))
            GlassPanel {
                Row(
                    modifier = Modifier.horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    moods.forEach { mood ->
                        FilterChip(
                            selected = state.selectedMood == mood,
                            onClick = { onSelectMood(mood) },
                            label = { Text(mood) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.15f),
                            ),
                        )
                    }
                }
                Spacer(Modifier.height(14.dp))
                Button(onClick = onGenerateAi) { Text(Translations.get("generate_question", lang)) }
                state.generatedQuestion?.let {
                    Spacer(Modifier.height(14.dp))
                    Text(it.prompt, style = MaterialTheme.typography.titleMedium)
                    Spacer(Modifier.height(8.dp))
                    Text(it.detail, color = MaterialTheme.colorScheme.secondary)
                }
            }
        }
        item {
            GlassPanel {
                Text(Translations.get("party_randomizer", lang), style = MaterialTheme.typography.titleLarge)
                Spacer(Modifier.height(6.dp))
                Text(Translations.get("jump_straight", lang))
                Spacer(Modifier.height(12.dp))
                Button(onClick = onRandomDeck) {
                    Icon(Icons.Rounded.Shuffle, contentDescription = null)
                    Spacer(Modifier.width(8.dp))
                    Text(Translations.get("spin_deck", lang))
                }
            }
        }
        item { SectionHeader(title = Translations.get("trending", lang), subtitle = Translations.get("crowd_favorites", lang)) }
        items(state.trendingQuestions.take(4)) { MiniQuestionCard(card = it) }
        item { SectionHeader(title = Translations.get("community_decks", lang), subtitle = Translations.get("built_social", lang)) }
        items(state.communityDecks) { deck ->
            GlassPanel {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(deck.title, style = MaterialTheme.typography.titleLarge)
                        Spacer(Modifier.height(6.dp))
                        Text(deck.description, color = MaterialTheme.colorScheme.secondary)
                    }
                    Surface(
                        modifier = Modifier.size(54.dp),
                        shape = CircleShape,
                        color = deck.accent.copy(alpha = 0.14f),
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(Icons.Rounded.Star, contentDescription = null, tint = deck.accent)
                        }
                    }
                }
            }
        }
    }
}

@Composable
internal fun CategoryCard(
    category: QuestionCategory,
    premiumUnlocked: Boolean,
    lang: String,
    onClick: () -> Unit,
) {
    val locked = category.accessTier == AccessTier.PREMIUM && !premiumUnlocked
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(30.dp),
        color = MaterialTheme.colorScheme.surface.copy(alpha = 0.92f),
        shadowElevation = 12.dp,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.35f)),
    ) {
        Column(modifier = Modifier.clickable(onClick = onClick)) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(164.dp)
                    .background(
                        brush = Brush.linearGradient(
                            colors = listOf(category.palette.cardStart, category.palette.cardEnd),
                            start = Offset.Zero,
                            end = Offset(900f, 900f),
                        ),
                    ),
            ) {
                Surface(
                    modifier = Modifier
                        .padding(18.dp)
                        .align(Alignment.TopEnd),
                    shape = CircleShape,
                    color = GlassWhite.copy(alpha = 0.9f),
                ) {
                    Box(modifier = Modifier.padding(14.dp), contentAlignment = Alignment.Center) {
                        Icon(categoryIcon(category.iconKey), contentDescription = null, tint = category.palette.accent)
                    }
                }
                AssistChip(
                    onClick = {},
                    label = { Text(category.badge) },
                    modifier = Modifier.padding(18.dp),
                    colors = AssistChipDefaults.assistChipColors(
                        containerColor = category.palette.chipBackground,
                        labelColor = if (category.palette.cardStart.luminance() < 0.4f) Color.White else Color(0xFF131722),
                    ),
                )
            }
            Column(modifier = Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(category.title, style = MaterialTheme.typography.headlineMedium)
                Text(category.description, color = MaterialTheme.colorScheme.secondary)
                Button(
                    onClick = onClick,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = category.palette.accent,
                        contentColor = Color.White,
                    ),
                    shape = RoundedCornerShape(22.dp),
                ) {
                    Text(if (locked) Translations.get("unlock", lang) else Translations.get("play_now", lang))
                }
            }
        }
    }
}

@Composable
internal fun GlassPanel(
    modifier: Modifier = Modifier,
    horizontalAlignment: Alignment.Horizontal = Alignment.Start,
    content: @Composable ColumnScope.() -> Unit,
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(30.dp),
        color = MaterialTheme.colorScheme.surface.copy(alpha = 0.88f),
        shadowElevation = 10.dp,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.35f)),
    ) {
        Column(
            modifier = Modifier.padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp),
            horizontalAlignment = horizontalAlignment,
            content = content,
        )
    }
}

@Composable
internal fun SectionHeader(title: String, subtitle: String) {
    Column {
        Text(title, style = MaterialTheme.typography.titleLarge)
        Text(subtitle, color = MaterialTheme.colorScheme.secondary)
    }
}

@Composable
internal fun MiniQuestionCard(card: QuestionCard) {
    GlassPanel {
        Text(card.prompt, style = MaterialTheme.typography.titleMedium)
        Spacer(Modifier.height(6.dp))
        Text(card.detail, color = MaterialTheme.colorScheme.secondary)
    }
}

@Composable
internal fun SpotlightCard(
    title: String,
    subtitle: String,
    accent: Color,
    actions: @Composable () -> Unit,
) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(30.dp),
        color = MaterialTheme.colorScheme.surface.copy(alpha = 0.92f),
        shadowElevation = 12.dp,
    ) {
        Column(
            modifier = Modifier
                .background(
                    brush = Brush.linearGradient(
                        colors = listOf(accent.copy(alpha = 0.16f), Color.Transparent),
                    ),
                )
                .padding(22.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            Text(title, color = accent, fontWeight = FontWeight.Bold)
            Text(subtitle, style = MaterialTheme.typography.headlineMedium)
            actions()
        }
    }
}

internal fun categoryIcon(iconKey: String): ImageVector = when (iconKey) {
    "family" -> Icons.Rounded.FamilyRestroom
    "groups" -> Icons.Rounded.Groups
    "favorite" -> Icons.Rounded.Favorite
    "psychology" -> Icons.Rounded.Psychology
    "fire" -> Icons.Rounded.LocalFireDepartment
    "sun" -> Icons.Rounded.WbSunny
    "party" -> Icons.Rounded.Celebration
    "compare" -> Icons.Rounded.CompareArrows
    "chat" -> Icons.Rounded.QuestionAnswer
    "trophy" -> Icons.Rounded.EmojiEvents
    "moon" -> Icons.Rounded.Bedtime
    "school" -> Icons.Rounded.School
    "work" -> Icons.Rounded.Work
    "team" -> Icons.Rounded.Groups
    "travel" -> Icons.Rounded.TravelExplore
    "retro" -> Icons.Rounded.History
    "philosophy" -> Icons.Rounded.AutoStories
    "heart-outline" -> Icons.Rounded.FavoriteBorder
    "shuffle" -> Icons.Rounded.Casino
    "all_inclusive" -> Icons.Rounded.AllInclusive
    else -> Icons.Rounded.Star
}
