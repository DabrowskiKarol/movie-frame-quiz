package com.swipetalk.app.store

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.swipetalk.app.model.AccessTier
import com.swipetalk.app.model.PersistedState
import com.swipetalk.app.model.QuestionCard
import com.swipetalk.app.model.QuestionKind
import com.swipetalk.app.model.QuestionSource
import com.swipetalk.app.model.QuestionCategory
import com.swipetalk.app.model.StoredCustomQuestion
import com.swipetalk.app.model.asGameSettings
import java.time.LocalDate
import java.util.UUID
import kotlin.random.Random
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json

private val Context.dataStore by preferencesDataStore(name = "swipetalk_state")

class SwipeTalkRepository(private val context: Context) {
    companion object {
        private val StateKey = stringPreferencesKey("state_json")
        const val DailySwipeLimit = 18
        private const val InviteCode = "SWIPE-LUXE"
    }

    private val json = Json { ignoreUnknownKeys = true }
    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.IO)

    private val _state = MutableStateFlow(PersistedState())
    val state: StateFlow<PersistedState> = _state.asStateFlow()

    init {
        scope.launch {
            context.dataStore.data
                .map { preferences -> preferences[StateKey] }
                .collectLatest { raw ->
                    _state.value = normalize(
                        raw?.let { json.decodeFromString(PersistedState.serializer(), it) } ?: PersistedState(),
                    )
                }
        }
    }

    fun categories(state: PersistedState = normalizedState()): List<QuestionCategory> = 
        Catalog.categories(state.language)

    fun communityDecks() = Catalog.communityDecks()

    fun inviteLink(): String = "https://swipetalk.app/invite/$InviteCode"

    fun isUnlocked(category: QuestionCategory, state: PersistedState = normalizedState()): Boolean {
        return category.accessTier == AccessTier.FREE || state.premiumUnlocked
    }

    fun remainingDailySwipes(state: PersistedState = normalizedState()): Int {
        return if (state.premiumUnlocked) Int.MAX_VALUE else (DailySwipeLimit - state.dailySwipeCount).coerceAtLeast(0)
    }

    fun currentSettings() = normalizedState().asGameSettings()

    fun cardById(cardId: String, state: PersistedState = normalizedState()): QuestionCard? {
        return allCards(state).firstOrNull { it.id == cardId }
    }

    fun favoriteCards(state: PersistedState = normalizedState()): List<QuestionCard> {
        return state.favoriteIds.mapNotNull { cardById(it, state) }
    }

    fun trendingCards(state: PersistedState = normalizedState()): List<QuestionCard> {
        val allDecks = Catalog.blueprints.associate { it.category.id to Catalog.deckForCategory(it.category.id, state.language) }
        return Catalog.trendingCards(allDecks)
            .filter { card -> 
                val category = categoryFor(card.categoryId, state.language)
                category != null && isUnlocked(category, state) && canShowCard(card, state)
            }
    }

    fun dailyQuestion(state: PersistedState = normalizedState()): QuestionCard {
        val pool = allCards(state)
            .filter { it.source == QuestionSource.CURATED }
            .filter { categoryFor(it.categoryId, state.language)?.let { category -> isUnlocked(category, state) } == true }
            .filter { canShowCard(it, state) }
            .ifEmpty { Catalog.deckForCategory("family-fun", state.language).filter { !it.spicy } }
        val index = (LocalDate.now().toEpochDay() % pool.size).toInt()
        return pool[index].copy(id = "daily-${pool[index].id}", source = QuestionSource.DAILY)
    }

    fun generateAiQuestion(mood: String, state: PersistedState = normalizedState()): QuestionCard {
        // AI question generation could also be translated, but for now we keep it as a "composer" logic
        val moods = mapOf(
            "Playful" to ("the unexpected rule this group would invent tonight" to "what makes it instantly iconic"),
            "Deep" to ("the truth you would finally say if the room stayed gentle" to "why it matters right now"),
            "Flirty" to ("the energy that makes a conversation feel magnetic" to "how you keep it mutual"),
            "Chaotic" to ("the absurd situation this table would survive" to "who would somehow make it worse"),
            "Cozy" to ("the question that belongs to a slow midnight" to "what answer would feel most comforting"),
        )
        val pair = moods[mood] ?: moods.getValue("Playful")
        val spicy = mood == "Flirty" && state.spicyMode && !state.safeMode
        return QuestionCard(
            id = "ai-${mood.lowercase()}",
            categoryId = "ai-lab",
            prompt = "AI spark: unpack ${pair.first} and tell us ${pair.second}.",
            detail = "This is a local prompt composer, not cloud AI. Use it as a fresh conversation starter and riff from there.",
            kind = QuestionKind.HYPOTHETICAL,
            spicy = spicy,
            safe = !spicy,
            source = QuestionSource.AI,
        )
    }

    fun randomUnlockedCategoryId(state: PersistedState = normalizedState()): String {
        val available = Catalog.categories(state.language)
            .filter { it.id != Catalog.UltimateMixId }
            .filter { isUnlocked(it, state) }
        return available.random(Random(System.currentTimeMillis())).id
    }

    fun buildDeck(categoryId: String, shuffleSeed: Long, state: PersistedState = normalizedState()): List<QuestionCard> {
        val curated = if (categoryId == Catalog.UltimateMixId) {
            val allDecks = Catalog.blueprints.associate { bp -> 
                bp.category.id to Catalog.deckForCategory(bp.category.id, state.language) 
            }
            Catalog.ultimateMixDeck(allDecks)
        } else {
            Catalog.deckForCategory(categoryId, state.language)
        }
        
        val custom = state.customQuestions.mapNotNull { question ->
            if (categoryId == Catalog.UltimateMixId || question.categoryId == categoryId) {
                question.toCard()
            } else {
                null
            }
        }
        val combined = (curated + custom).filter { canShowCard(it, state) }
        return combined.shuffled(Random(shuffleSeed))
    }

    fun canSwipe(categoryId: String, state: PersistedState = normalizedState()): Boolean {
        val category = categoryFor(categoryId, state.language) ?: return false
        if (!isUnlocked(category, state)) return false
        if (state.premiumUnlocked) return true
        return remainingDailySwipes(state) > 0
    }

    fun commitSwipe() {
        updateState { current ->
            if (current.premiumUnlocked) current else current.copy(dailySwipeCount = current.dailySwipeCount + 1)
        }
    }

    fun toggleFavorite(cardId: String) {
        updateState { current ->
            val next = current.favoriteIds.toMutableSet()
            if (!next.add(cardId)) {
                next.remove(cardId)
            }
            current.copy(favoriteIds = next.toList().sorted())
        }
    }

    fun setSpicyMode(enabled: Boolean) {
        updateState { it.copy(spicyMode = enabled) }
    }

    fun setSafeMode(enabled: Boolean) {
        updateState { it.copy(safeMode = enabled) }
    }

    fun setDrinkingMode(enabled: Boolean) {
        updateState { it.copy(drinkingMode = enabled) }
    }

    fun setPremiumPreview(enabled: Boolean) {
        updateState { it.copy(premiumUnlocked = enabled) }
    }

    fun setLanguage(languageCode: String) {
        updateState { it.copy(language = languageCode) }
    }

    fun updatePlayers(raw: String) {
        val players = raw.split(",", "\n")
            .map { it.trim() }
            .filter { it.isNotEmpty() }
            .ifEmpty { listOf("Alex", "Jamie", "Taylor") }
        updateState { it.copy(playerNames = players) }
    }

    fun addCustomQuestion(categoryId: String, prompt: String, detail: String, spicy: Boolean) {
        if (prompt.isBlank()) return
        val stored = StoredCustomQuestion(
            id = UUID.randomUUID().toString(),
            categoryId = categoryId,
            prompt = prompt.trim(),
            detail = detail.ifBlank { "Custom card added by the host. Swipe right to answer, tap to expand." }.trim(),
            spicy = spicy,
        )
        updateState { current ->
            current.copy(customQuestions = current.customQuestions + stored)
        }
    }

    private fun categoryFor(categoryId: String, lang: String): QuestionCategory? = Catalog.categoryById(categoryId, lang)

    private fun normalizedState(): PersistedState = normalize(_state.value)

    private fun normalize(state: PersistedState): PersistedState {
        val today = LocalDate.now().toString()
        return if (state.dailySwipeDate == today) {
            state
        } else {
            state.copy(dailySwipeDate = today, dailySwipeCount = 0)
        }
    }

    private fun updateState(transform: (PersistedState) -> PersistedState) {
        val next = normalize(transform(normalizedState()))
        _state.value = next
        scope.launch {
            context.dataStore.edit { preferences ->
                preferences[StateKey] = json.encodeToString(next)
            }
        }
    }

    private fun canShowCard(card: QuestionCard, state: PersistedState): Boolean {
        val spicyAllowed = state.spicyMode && !state.safeMode
        return when {
            card.spicy && !spicyAllowed -> false
            state.safeMode && !card.safe -> false
            else -> true
        }
    }

    private fun allCards(state: PersistedState): List<QuestionCard> {
        val allCurated = Catalog.blueprints.flatMap { Catalog.deckForCategory(it.category.id, state.language) }
        return allCurated + state.customQuestions.map { it.toCard() }
    }

    private fun StoredCustomQuestion.toCard(): QuestionCard {
        return QuestionCard(
            id = "custom-$id",
            categoryId = categoryId,
            prompt = prompt,
            detail = detail,
            kind = QuestionKind.STORY,
            spicy = spicy,
            safe = !spicy,
            source = QuestionSource.CUSTOM,
        )
    }
}
