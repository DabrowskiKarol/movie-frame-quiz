package com.swipetalk.app.model

import androidx.compose.ui.graphics.Color
import kotlinx.serialization.Serializable

enum class AccessTier {
    FREE,
    PREMIUM,
}

enum class QuestionKind {
    ICEBREAKER,
    FUNNY,
    EMBARRASSING,
    DEEP,
    HYPOTHETICAL,
    STORY,
    CHALLENGE,
    DEBATE,
    CONFESSION,
}

enum class QuestionSource {
    CURATED,
    CUSTOM,
    DAILY,
    TRENDING,
    COMMUNITY,
    AI,
}

enum class SwipeOutcome {
    ANSWER,
    SKIP,
}

data class CategoryPalette(
    val cardStart: Color,
    val cardEnd: Color,
    val accent: Color,
    val chipBackground: Color,
    val pageGlow: Color,
)

data class QuestionCategory(
    val id: String,
    val title: String,
    val description: String,
    val iconKey: String,
    val accessTier: AccessTier,
    val palette: CategoryPalette,
    val badge: String,
    val isSpicyDeck: Boolean = false,
)

data class QuestionCard(
    val id: String,
    val categoryId: String,
    val prompt: String,
    val detail: String,
    val kind: QuestionKind,
    val spicy: Boolean,
    val safe: Boolean,
    val source: QuestionSource,
)

data class GameSettings(
    val spicyMode: Boolean = false,
    val drinkingMode: Boolean = false,
    val safeMode: Boolean = true,
    val players: List<String> = listOf("Alex", "Jamie", "Taylor"),
    val language: String = "en",
)

data class CommunityDeck(
    val id: String,
    val title: String,
    val description: String,
    val categoryId: String,
    val accent: Color,
)

@Serializable
data class StoredCustomQuestion(
    val id: String,
    val categoryId: String,
    val prompt: String,
    val detail: String,
    val spicy: Boolean = false,
)

@Serializable
data class PersistedState(
    val premiumUnlocked: Boolean = false,
    val spicyMode: Boolean = false,
    val drinkingMode: Boolean = false,
    val safeMode: Boolean = true,
    val favoriteIds: List<String> = emptyList(),
    val customQuestions: List<StoredCustomQuestion> = emptyList(),
    val playerNames: List<String> = listOf("Alex", "Jamie", "Taylor"),
    val dailySwipeDate: String = "",
    val dailySwipeCount: Int = 0,
    val language: String = "en",
)

fun PersistedState.asGameSettings(): GameSettings = GameSettings(
    spicyMode = spicyMode,
    drinkingMode = drinkingMode,
    safeMode = safeMode,
    players = playerNames.ifEmpty { listOf("Alex", "Jamie", "Taylor") },
    language = language,
)
