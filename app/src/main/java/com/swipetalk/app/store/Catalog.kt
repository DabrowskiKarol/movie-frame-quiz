package com.swipetalk.app.store

import androidx.compose.ui.graphics.Color
import com.swipetalk.app.model.AccessTier
import com.swipetalk.app.model.CategoryPalette
import com.swipetalk.app.model.CommunityDeck
import com.swipetalk.app.model.QuestionCard
import com.swipetalk.app.model.QuestionCategory
import com.swipetalk.app.model.QuestionKind
import com.swipetalk.app.model.QuestionSource
import kotlin.math.absoluteValue

enum class PromptStyle {
    WARM,
    PLAYFUL,
    ROMANTIC,
    REFLECTIVE,
    SPICY,
    ENERGETIC,
    PARTY,
    WOULD_YOU_RATHER,
    TRUTH,
    CHALLENGE,
    COZY,
    CAMPUS,
    CORPORATE,
    TEAM,
    TRAVEL,
    RETRO,
    PHILOSOPHY,
    RELATIONSHIP,
    CHAOTIC,
}

data class DeckBlueprint(
    val category: QuestionCategory,
    val style: PromptStyle,
    val anchors: List<String>,
    val followUps: List<String>,
)

object Catalog {
    const val UltimateMixId = "ultimate-mix"

    private fun ultimateMixCategory(lang: String) = QuestionCategory(
        id = UltimateMixId,
        title = Translations.translateCategory(UltimateMixId, lang, "Ultimate Mix"),
        description = Translations.get("ultimate_mix_desc", lang),
        iconKey = "all_inclusive",
        accessTier = AccessTier.PREMIUM,
        badge = Translations.get("ultimate_mix_badge", lang),
        isSpicyDeck = false,
        palette = CategoryPalette(
            cardStart = Color(0xFF11172A),
            cardEnd = Color(0xFF6558FF),
            accent = Color(0xFF8D89FF),
            chipBackground = Color(0x22FFFFFF),
            pageGlow = Color(0x558D89FF),
        ),
    )

    fun categories(lang: String): List<QuestionCategory> {
        return blueprints.map { bp ->
            bp.category.copy(
                title = Translations.translateCategory(bp.category.id, lang, bp.category.title),
                description = Translations.translateDesc(bp.category.id, lang, bp.category.description)
            )
        } + ultimateMixCategory(lang)
    }

    val blueprints: List<DeckBlueprint> by lazy {
        DeckSeedsOne.value + DeckSeedsTwo.value
    }

    fun categoryById(id: String, lang: String): QuestionCategory? = categories(lang).firstOrNull { it.id == id }

    fun deckForCategory(categoryId: String, lang: String): List<QuestionCard> {
        val blueprint = blueprints.firstOrNull { it.category.id == categoryId } ?: return emptyList()
        return blueprint.anchors.flatMapIndexed { anchorIndex, anchor ->
            blueprint.followUps.mapIndexed { followUpIndex, followUp ->
                createCard(
                    categoryId = blueprint.category.id,
                    style = blueprint.style,
                    anchor = anchor,
                    followUp = followUp,
                    position = anchorIndex * blueprint.followUps.size + followUpIndex,
                    accentSpicy = blueprint.category.isSpicyDeck,
                    lang = lang
                )
            }
        }
    }

    fun ultimateMixDeck(allDecks: Map<String, List<QuestionCard>>): List<QuestionCard> {
        val mixed = blueprints.flatMapIndexed { index, blueprint ->
            allDecks[blueprint.category.id].orEmpty()
                .drop((index * 3) % 10)
                .take(if (index < 5) 6 else 5)
        }
        return mixed.take(100).mapIndexed { index, card ->
            card.copy(id = "ultimate-$index-${card.id}", categoryId = UltimateMixId, source = QuestionSource.CURATED)
        }
    }

    fun communityDecks(): List<CommunityDeck> = listOf(
        CommunityDeck(
            id = "community-campus",
            title = "Campus Chaos",
            description = "Community favorites from dorm stories, all-nighters and first-week chaos.",
            categoryId = "college-mode",
            accent = Color(0xFFFF7A4E),
        ),
        CommunityDeck(
            id = "community-soft-launch",
            title = "Soft Launch",
            description = "A relationship-first mix made for dating app matches and first dates.",
            categoryId = "relationship-questions",
            accent = Color(0xFFEC845B),
        ),
        CommunityDeck(
            id = "community-boardroom",
            title = "Boardroom Banter",
            description = "Sharper-than-usual prompts for founders, teams and work trips.",
            categoryId = "corporate-edition",
            accent = Color(0xFF5C76D6),
        ),
        CommunityDeck(
            id = "community-sunrise",
            title = "Sunrise Stories",
            description = "Travel-leaning stories, chance encounters and view-chasing questions.",
            categoryId = "travel-stories",
            accent = Color(0xFF19B7BC),
        ),
    )

    fun trendingCards(allDecks: Map<String, List<QuestionCard>>): List<QuestionCard> {
        return blueprints.mapIndexedNotNull { index, blueprint ->
            val deck = allDecks[blueprint.category.id].orEmpty()
            deck.getOrNull((index * 11 + 7).absoluteValue % deck.size.coerceAtLeast(1))
        }.take(8).map { it.copy(source = QuestionSource.TRENDING) }
    }

    internal fun palette(start: Long, end: Long, accent: Long, chip: Long = 0xE6FFFFFF): CategoryPalette {
        return CategoryPalette(
            cardStart = Color(start),
            cardEnd = Color(end),
            accent = Color(accent),
            chipBackground = Color(chip),
            pageGlow = Color(accent).copy(alpha = 0.28f),
        )
    }

    private fun createCard(
        categoryId: String,
        style: PromptStyle,
        anchor: String,
        followUp: String,
        position: Int,
        accentSpicy: Boolean,
        lang: String,
    ): QuestionCard {
        val kind = QuestionKind.entries[position % QuestionKind.entries.size]
        val translatedAnchor = Translations.translateAnchor(anchor, lang)
        val translatedFollowUp = Translations.translateFollowUp(followUp, lang)
        
        val prompt = Translations.translatePrompt(style, translatedAnchor, translatedFollowUp, position % 4, lang)
            ?: buildPrompt(style, anchor, followUp, position)

        val spicy = accentSpicy || (style in setOf(PromptStyle.COZY, PromptStyle.RELATIONSHIP) && position % 5 == 0)
        val safe = !spicy
        return QuestionCard(
            id = "$categoryId-$position",
            categoryId = categoryId,
            prompt = prompt,
            detail = buildDetail(style, kind, anchor, followUp),
            kind = kind,
            spicy = spicy,
            safe = safe,
            source = QuestionSource.CURATED,
        )
    }

    private fun buildPrompt(style: PromptStyle, anchor: String, followUp: String, position: Int): String {
        val variant = position % 4
        return when (style) {
            PromptStyle.WARM -> when (variant) {
                0 -> "Share $anchor and explain $followUp."
                1 -> "Talk about $anchor and tell us $followUp."
                2 -> "Pick $anchor and unpack $followUp."
                else -> "Open up about $anchor and reveal $followUp."
            }
            PromptStyle.PLAYFUL -> when (variant) {
                0 -> "Tell the group about $anchor and decide $followUp."
                1 -> "Who's linked to $anchor, and $followUp?"
                2 -> "Break down $anchor and tell us $followUp."
                else -> "Drop the story behind $anchor and explain $followUp."
            }
            PromptStyle.ROMANTIC -> when (variant) {
                0 -> "In a relationship, talk about $anchor and share $followUp."
                1 -> "For couples, unpack $anchor and reveal $followUp."
                2 -> "Choose $anchor and explain $followUp."
                else -> "Open up about $anchor and say $followUp."
            }
            PromptStyle.REFLECTIVE -> when (variant) {
                0 -> "Reflect on $anchor and explore $followUp."
                1 -> "Go deeper on $anchor and explain $followUp."
                2 -> "Talk honestly about $anchor and name $followUp."
                else -> "Slow down and unpack $anchor, then share $followUp."
            }
            PromptStyle.SPICY -> when (variant) {
                0 -> "Turn up the flirt on $anchor and say $followUp."
                1 -> "Get bold about $anchor and explain $followUp."
                2 -> "Play with $anchor and reveal $followUp."
                else -> "Give the spicy version of $anchor and share $followUp."
            }
            PromptStyle.ENERGETIC -> when (variant) {
                0 -> "Quick one: choose $anchor and tell us $followUp."
                1 -> "Start easy with $anchor and explain $followUp."
                2 -> "Warm the room up with $anchor and tell us $followUp."
                else -> "Break the ice with $anchor and say $followUp."
            }
            PromptStyle.PARTY -> when (variant) {
                0 -> "Party check: pick $anchor and tell us $followUp."
                1 -> "Hype up $anchor and explain $followUp."
                2 -> "In party mode, unpack $anchor and say $followUp."
                else -> "Before the next round, choose $anchor and share $followUp."
            }
            PromptStyle.WOULD_YOU_RATHER -> "Would you rather $anchor if $followUp?"
            PromptStyle.TRUTH -> when (variant) {
                0 -> "Tell the truth about $anchor and reveal $followUp."
                1 -> "Truth round: unpack $anchor and say $followUp."
                2 -> "Be honest about $anchor and explain $followUp."
                else -> "Drop the polished version and tell us $anchor with $followUp."
            }
            PromptStyle.CHALLENGE -> when (variant) {
                0 -> "Challenge card: $anchor, $followUp."
                1 -> "Do this now: $anchor, then handle $followUp."
                2 -> "Your move: $anchor, plus $followUp."
                else -> "Step up and $anchor, while $followUp."
            }
            PromptStyle.COZY -> when (variant) {
                0 -> "Late-night card: talk about $anchor and say $followUp."
                1 -> "After dark, unpack $anchor and explain $followUp."
                2 -> "In a softer room, share $anchor and tell us $followUp."
                else -> "Take the midnight route on $anchor and reveal $followUp."
            }
            PromptStyle.CAMPUS -> when (variant) {
                0 -> "Campus confession: choose $anchor and tell us $followUp."
                1 -> "Student life round: unpack $anchor and explain $followUp."
                2 -> "Drop the college story behind $anchor and share $followUp."
                else -> "Relive $anchor and tell us $followUp."
            }
            PromptStyle.CORPORATE -> when (variant) {
                0 -> "Work it through: pick $anchor and explain $followUp."
                1 -> "Retrospective mode: unpack $anchor and share $followUp."
                2 -> "Boardroom honesty: choose $anchor and tell us $followUp."
                else -> "Professional edition: discuss $anchor and reveal $followUp."
            }
            PromptStyle.TEAM -> when (variant) {
                0 -> "Team check-in: discuss $anchor and explain $followUp."
                1 -> "Collaboration round: unpack $anchor and share $followUp."
                2 -> "If the group is honest, what about $anchor and $followUp?"
                else -> "Talk through $anchor and tell the room $followUp."
            }
            PromptStyle.TRAVEL -> when (variant) {
                0 -> "Travel story time: unpack $anchor and say $followUp."
                1 -> "Take us back to $anchor and tell us $followUp."
                2 -> "Choose $anchor and explain $followUp."
                else -> "Tell the cinematic version of $anchor and reveal $followUp."
            }
            PromptStyle.RETRO -> when (variant) {
                0 -> "Nostalgia hit: talk about $anchor and tell us $followUp."
                1 -> "Go retro with $anchor and reveal $followUp."
                2 -> "Bring back $anchor and explain $followUp."
                else -> "Time-travel to $anchor and share $followUp."
            }
            PromptStyle.PHILOSOPHY -> when (variant) {
                0 -> "Philosophy mode: unpack $anchor and share $followUp."
                1 -> "Think aloud about $anchor and explain $followUp."
                2 -> "Debate $anchor and tell us $followUp."
                else -> "Stay abstract for a second: choose $anchor and reveal $followUp."
            }
            PromptStyle.RELATIONSHIP -> when (variant) {
                0 -> "Relationship card: talk about $anchor and say $followUp."
                1 -> "Open the connection topic around $anchor and explain $followUp."
                2 -> "Choose $anchor and reveal $followUp."
                else -> "Talk through $anchor and share $followUp."
            }
            PromptStyle.CHAOTIC -> when (variant) {
                0 -> "Random madness says: pick $anchor and explain $followUp."
                1 -> "Cause playful chaos with $anchor and reveal $followUp."
                2 -> "Go full wildcard on $anchor and share $followUp."
                else -> "Break the room a little: choose $anchor and say $followUp."
            }
        }
    }

    private fun buildDetail(style: PromptStyle, kind: QuestionKind, anchor: String, followUp: String): String {
        val base = when (kind) {
            QuestionKind.ICEBREAKER -> "Keep the first answer short, then invite two more voices in immediately."
            QuestionKind.FUNNY -> "Push for the funniest version first, then ask for the real answer underneath."
            QuestionKind.EMBARRASSING -> "Let people pass if needed; playful pressure works better than forced honesty."
            QuestionKind.DEEP -> "Give the speaker space before reacting so the room stays open and thoughtful."
            QuestionKind.HYPOTHETICAL -> "No safe middle ground here. Pick a side and defend it with conviction."
            QuestionKind.STORY -> "Ask for the scene details: where it happened, who was there and what came next."
            QuestionKind.CHALLENGE -> "Set a 15-second timer and commit fully. Half-effort kills the fun."
            QuestionKind.DEBATE -> "Split the room on purpose for one round, then let the best argument win."
            QuestionKind.CONFESSION -> "Honesty lands best when the room answers with curiosity instead of judgment."
        }

        val styleLine = when (style) {
            PromptStyle.SPICY -> "Keep it flirty, mutual and fun. The goal is chemistry, not discomfort."
            PromptStyle.CORPORATE -> "Great for team socials, offsites or retros where honesty still needs polish."
            PromptStyle.PHILOSOPHY -> "Try a concrete example after the first answer so the discussion does not float away."
            PromptStyle.CHALLENGE -> "If the room hesitates, let the boldest player go first and everyone else follows faster."
            PromptStyle.PARTY -> "This one works best when answers are loud, fast and a little dramatic."
            PromptStyle.COZY -> "Let silence breathe for a beat before anyone jumps in with advice."
            else -> "Tap again after the answer if you want a second round with a new player."
        }
        return "$base $styleLine Cue: focus on $anchor and especially $followUp."
    }
}
