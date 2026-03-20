package com.swipetalk.app.viewmodel

import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.createSavedStateHandle
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.swipetalk.app.SwipeTalkApplication
import com.swipetalk.app.model.CommunityDeck
import com.swipetalk.app.model.GameSettings
import com.swipetalk.app.model.QuestionCard
import com.swipetalk.app.model.QuestionCategory
import com.swipetalk.app.model.asGameSettings
import com.swipetalk.app.store.SwipeTalkRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn

data class MainUiState(
    val categories: List<QuestionCategory> = emptyList(),
    val premiumUnlocked: Boolean = false,
    val remainingDailySwipes: Int = 0,
    val favorites: List<QuestionCard> = emptyList(),
    val customQuestions: List<QuestionCard> = emptyList(),
    val trendingQuestions: List<QuestionCard> = emptyList(),
    val communityDecks: List<CommunityDeck> = emptyList(),
    val dailyQuestion: QuestionCard? = null,
    val generatedQuestion: QuestionCard? = null,
    val selectedMood: String = "Playful",
    val settings: GameSettings = GameSettings(),
    val inviteLink: String = "",
)

data class GameUiState(
    val category: QuestionCategory? = null,
    val deck: List<QuestionCard> = emptyList(),
    val currentIndex: Int = 0,
    val currentCard: QuestionCard? = null,
    val queuedCards: List<QuestionCard> = emptyList(),
    val progress: Float = 0f,
    val questionCounter: String = "0/0",
    val isFavorite: Boolean = false,
    val turnLabel: String = "",
    val settings: GameSettings = GameSettings(),
    val showUpsell: Boolean = false,
    val premiumUnlocked: Boolean = false,
    val remainingDailySwipes: Int = 0,
    val completed: Boolean = false,
)

class MainViewModel(application: SwipeTalkApplication) : AndroidViewModel(application) {
    private val repository: SwipeTalkRepository = application.repository
    private val selectedMood = MutableStateFlow("Playful")
    private val generatedQuestion = MutableStateFlow<QuestionCard?>(null)

    val uiState: StateFlow<MainUiState> = combine(
        repository.state,
        selectedMood,
        generatedQuestion,
    ) { state, mood, generated ->
        MainUiState(
            categories = repository.categories(),
            premiumUnlocked = state.premiumUnlocked,
            remainingDailySwipes = repository.remainingDailySwipes(state),
            favorites = repository.favoriteCards(state),
            customQuestions = state.customQuestions.mapNotNull { repository.cardById("custom-${it.id}", state) },
            trendingQuestions = repository.trendingCards(state),
            communityDecks = repository.communityDecks(),
            dailyQuestion = repository.dailyQuestion(state),
            generatedQuestion = generated,
            selectedMood = mood,
            settings = state.asGameSettings(),
            inviteLink = repository.inviteLink(),
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = MainUiState(),
    )

    fun toggleFavorite(cardId: String) = repository.toggleFavorite(cardId)

    fun setSpicyMode(enabled: Boolean) = repository.setSpicyMode(enabled)

    fun setSafeMode(enabled: Boolean) = repository.setSafeMode(enabled)

    fun setDrinkingMode(enabled: Boolean) = repository.setDrinkingMode(enabled)

    fun setPremiumPreview(enabled: Boolean) = repository.setPremiumPreview(enabled)

    fun setLanguage(languageCode: String) = repository.setLanguage(languageCode)

    fun updatePlayers(raw: String) = repository.updatePlayers(raw)

    fun addCustomQuestion(categoryId: String, prompt: String, detail: String, spicy: Boolean) {
        repository.addCustomQuestion(categoryId, prompt, detail, spicy)
    }

    fun selectMood(mood: String) {
        selectedMood.value = mood
    }

    fun generateAiQuestion() {
        generatedQuestion.value = repository.generateAiQuestion(selectedMood.value)
    }

    fun randomUnlockedCategoryId(): String = repository.randomUnlockedCategoryId()

    companion object {
        fun factory(application: SwipeTalkApplication): ViewModelProvider.Factory = viewModelFactory {
            initializer {
                MainViewModel(application)
            }
        }
    }
}

class GameViewModel(
    application: SwipeTalkApplication,
    savedStateHandle: SavedStateHandle,
) : AndroidViewModel(application) {
    private val repository: SwipeTalkRepository = application.repository
    private val categoryId: String = checkNotNull(savedStateHandle["categoryId"])
    private val shuffleSeed = MutableStateFlow(System.currentTimeMillis())
    private val currentIndex = MutableStateFlow(0)
    private val showUpsell = MutableStateFlow(false)

    val uiState: StateFlow<GameUiState> = combine(
        repository.state,
        shuffleSeed,
        currentIndex,
        showUpsell,
    ) { state, seed, index, upsell ->
        val category = repository.categories().firstOrNull { it.id == categoryId }
        val deck = repository.buildDeck(categoryId, seed, state)
        val current = deck.getOrNull(index)
        val players = state.playerNames.ifEmpty { listOf("Alex", "Jamie", "Taylor") }
        val turnLabel = players[index % players.size]
        val counter = if (deck.isEmpty()) "0/0" else "${(index + 1).coerceAtMost(deck.size)}/${deck.size}"

        GameUiState(
            category = category,
            deck = deck,
            currentIndex = index,
            currentCard = current,
            queuedCards = deck.drop(index).take(3),
            progress = if (deck.isEmpty()) 0f else index.toFloat() / deck.size.toFloat(),
            questionCounter = counter,
            isFavorite = current?.id in state.favoriteIds,
            turnLabel = turnLabel,
            settings = state.asGameSettings(),
            showUpsell = upsell,
            premiumUnlocked = state.premiumUnlocked,
            remainingDailySwipes = repository.remainingDailySwipes(state),
            completed = deck.isEmpty() || index >= deck.size,
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = GameUiState(),
    )

    fun canSwipe(): Boolean {
        val allowed = repository.canSwipe(categoryId)
        showUpsell.value = !allowed
        return allowed
    }

    fun commitSwipe() {
        repository.commitSwipe()
        currentIndex.value = currentIndex.value + 1
    }

    fun dismissUpsell() {
        showUpsell.value = false
    }

    fun reshuffle() {
        currentIndex.value = 0
        shuffleSeed.value = System.currentTimeMillis()
    }

    fun restart() {
        currentIndex.value = 0
        showUpsell.value = false
    }

    fun toggleFavorite(cardId: String) {
        repository.toggleFavorite(cardId)
    }

    fun setSpicyMode(enabled: Boolean) = repository.setSpicyMode(enabled)

    fun setSafeMode(enabled: Boolean) = repository.setSafeMode(enabled)

    fun setDrinkingMode(enabled: Boolean) = repository.setDrinkingMode(enabled)

    fun unlockPreviewPremium() = repository.setPremiumPreview(true)

    companion object {
        fun factory(application: SwipeTalkApplication): ViewModelProvider.Factory = viewModelFactory {
            initializer {
                GameViewModel(
                    application = application,
                    savedStateHandle = createSavedStateHandle(),
                )
            }
        }
    }
}
