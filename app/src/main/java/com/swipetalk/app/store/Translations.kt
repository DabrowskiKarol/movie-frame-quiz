package com.swipetalk.app.store

object Translations {
    private val strings = mapOf(
        "en" to mapOf(
            "play" to "Play",
            "explore" to "Explore",
            "stories" to "Stories",
            "profile" to "Profile",
            "premium" to "Premium",
            "go_premium" to "Go Premium",
            "daily_limit_reached" to "Daily limit reached",
            "daily_limit_desc" to "Free tier reached today's swipe cap. Unlock premium for unlimited play and all 20 decks.",
            "later" to "Later",
            "deck_complete" to "Deck complete",
            "deck_complete_desc" to "Shuffle again, switch category or add your own cards to keep the room going.",
            "replay" to "Replay",
            "shuffle" to "Shuffle",
            "skip" to "Skip",
            "answer" to "Answer",
            "share" to "Share",
            "bookmark" to "Bookmark",
            "hide_details" to "Hide details",
            "tap_to_expand" to "Tap to expand",
            "settings" to "Settings",
            "spicy_mode" to "Spicy mode",
            "drinking_mode" to "Drinking mode",
            "safe_mode" to "Safe mode",
            "edit_players" to "Edit Players",
            "add_custom_card" to "Add Custom Card",
            "subscription" to "Subscription",
            "premium_preview_enabled" to "Premium preview is enabled.",
            "free_tier_active" to "Free tier active with 5 categories and a daily swipe cap.",
            "enable_premium" to "Enable Premium Preview",
            "disable_premium" to "Disable Premium Preview",
            "app_language" to "App Language",
            "select_language" to "Select Language",
            "general" to "General",
            "app_preferences" to "App Preferences",
            "modes" to "Modes",
            "tune_the_vibe" to "Tune the vibe",
            "multiplayer" to "Multiplayer",
            "turn_indicator" to "Turn indicator",
            "custom_questions" to "Custom Questions",
            "host_created_cards" to "Host-created cards",
            "save" to "Save",
            "cancel" to "Cancel",
            "add" to "Add",
            "prompt" to "Prompt",
            "details" to "Details",
            "mark_as_spicy" to "Mark as spicy",
            "unlimited_swipes" to "Unlimited swipes",
            "swipes_left" to "swipes left",
            "turn" to "turn",
            "close" to "Close",
            "premium_access" to "Premium Access",
            "unlock_experience" to "Unlock the Full SwipeTalk Experience",
            "try_7_days" to "Try 7 Days Free",
            "premium_active" to "Premium Active",
            "best_value" to "Best Value",
            "monthly" to "MONTHLY",
            "yearly" to "YEARLY",
            "story_template" to "Story Template",
            "screenshot_ready" to "Screenshot-ready",
            "share_question" to "Share Question",
            "qr_invite" to "QR Invite",
            "bring_more_players" to "Bring more players in",
            "share_invite" to "Share Invite",
            "favorites" to "Favorites",
            "saved_for_later" to "Saved for later",
            "daily_mix" to "Daily Mix",
            "handpicked" to "Handpicked for today",
            "categories" to "Categories",
            "unlocked" to "Unlocked",
            "locked" to "Locked",
            "mood_lab" to "Mood Lab",
            "ai_generator" to "AI Generator",
            "generate" to "Generate",
            "random_deck" to "Random Deck",
            "quick_start" to "Quick Start",
            "community_decks" to "Community Decks",
            "trending" to "Trending Now",
            "hot_picks" to "Hot Picks",
            "ultimate_mix_desc" to "Best of every deck mixed into one addictive premium shuffle.",
            "ultimate_mix_badge" to "All-in",
            "multiplayer_order" to "Multiplayer turn order",
            "players_sep" to "Separate names with commas or new lines.",
            "add_custom_question" to "Add custom question",
            "swipetalk_story" to "SwipeTalk Story",
            "share_swipetalk" to "Share SwipeTalk",
            "expansion_packs" to "Expansion Packs",
            "expansion_desc" to "Weekly packs, seasonal decks and party expansions slot naturally into the premium flow.",
            "story_screenshot" to "Screenshot-ready",
            "welcome_back" to "WELCOME BACK",
            "ready_to_swipe" to "Ready to Swipe?",
            "free_today" to "Free Today",
            "free_desc" to "swipes left today. Premium unlocks all 20 categories and no daily limit.",
            "pro" to "PRO",
            "unlock_premium" to "Unlock Premium",
            "unlock" to "Unlock",
            "play_now" to "Play Now",
            "daily_question" to "Daily Question",
            "fresh_every_day" to "Fresh every day",
            "daily_mode" to "Daily Mode",
            "open_deck" to "Open Deck",
            "local_spark" to "Local mood-based spark",
            "generate_question" to "Generate Question",
            "party_randomizer" to "Party Randomizer",
            "jump_straight" to "Jump straight into a random unlocked deck when the room wants zero setup.",
            "spin_deck" to "Spin a Deck",
            "crowd_favorites" to "Crowd favorites",
            "built_social" to "Built to feel social",
            "drinking_twist" to " Drinking twist: loser of the group vote takes a sip.",
            "mood_playful" to "Playful",
            "mood_deep" to "Deep",
            "mood_flirty" to "Flirty",
            "mood_chaotic" to "Chaotic",
            "mood_cozy" to "Cozy",
        ),
        "pl" to mapOf(
            "play" to "Graj",
            "explore" to "Odkrywaj",
            "stories" to "Historie",
            "profile" to "Profil",
            "premium" to "Premium",
            "go_premium" to "Przejdź na Premium",
            "daily_limit_reached" to "Osiągnięto limit",
            "daily_limit_desc" to "Darmowa wersja osiągnęła limit na dziś. Odblokuj premium dla nielimitowanej gry.",
            "later" to "Później",
            "deck_complete" to "Talia ukończona",
            "deck_complete_desc" to "Potasuj ponownie, zmień kategorię lub dodaj własne karty.",
            "replay" to "Zagraj ponownie",
            "shuffle" to "Tasuj",
            "skip" to "Pomiń",
            "answer" to "Odpowiedz",
            "share" to "Udostępnij",
            "bookmark" to "Zakładka",
            "hide_details" to "Ukryj szczegóły",
            "tap_to_expand" to "Dotknij, aby rozwinąć",
            "settings" to "Ustawienia",
            "spicy_mode" to "Tryb pikantny",
            "drinking_mode" to "Tryb picia",
            "safe_mode" to "Tryb bezpieczny",
            "edit_players" to "Edytuj graczy",
            "add_custom_card" to "Dodaj własną kartę",
            "subscription" to "Subskrypcja",
            "premium_preview_enabled" to "Podgląd Premium aktywny.",
            "free_tier_active" to "Darmowa wersja z limitem swipe'ów.",
            "enable_premium" to "Włącz podgląd Premium",
            "disable_premium" to "Wyłącz podgląd Premium",
            "app_language" to "Język aplikacji",
            "select_language" to "Wybierz język",
            "general" to "Ogólne",
            "app_preferences" to "Preferencje",
            "modes" to "Tryby",
            "tune_the_vibe" to "Dopasuj klimat",
            "multiplayer" to "Wieloosobowy",
            "turn_indicator" to "Wskaźnik tury",
            "custom_questions" to "Własne pytania",
            "host_created_cards" to "Karty gospodarza",
            "save" to "Zapisz",
            "cancel" to "Anuluj",
            "add" to "Dodaj",
            "prompt" to "Pytanie",
            "details" to "Szczegóły",
            "mark_as_spicy" to "Oznacz jako pikantne",
            "unlimited_swipes" to "Nielimitowane swipe'y",
            "swipes_left" to "swipe'ów zostało",
            "turn" to "tura",
            "close" to "Zamknij",
            "premium_access" to "Dostęp Premium",
            "unlock_experience" to "Odblokuj pełny SwipeTalk",
            "try_7_days" to "Wypróbuj 7 dni za darmo",
            "premium_active" to "Premium Aktywne",
            "best_value" to "Najlepsza oferta",
            "monthly" to "MIESIĘCZNIE",
            "yearly" to "ROCZNIE",
            "story_template" to "Szablon Story",
            "screenshot_ready" to "Gotowe do screena",
            "share_question" to "Udostępnij pytanie",
            "qr_invite" to "Zaproszenie QR",
            "bring_more_players" to "Zaproś więcej graczy",
            "share_invite" to "Udostępnij zaproszenie",
            "favorites" to "Ulubione",
            "saved_for_later" to "Zapisane na później",
            "daily_mix" to "Dzienny Mix",
            "handpicked" to "Wybrane na dziś",
            "categories" to "Kategorie",
            "unlocked" to "Odblokowane",
            "locked" to "Zablokowane",
            "mood_lab" to "Lab Nastroju",
            "ai_generator" to "Generator AI",
            "generate" to "Generuj",
            "random_deck" to "Losowa talia",
            "quick_start" to "Szybki start",
            "community_decks" to "Talie społeczności",
            "trending" to "Na czasie",
            "hot_picks" to "Gorące wybory",
            "ultimate_mix_desc" to "Najlepsze ze wszystkich talii w jednym mixie premium.",
            "ultimate_mix_badge" to "Wszystko",
            "multiplayer_order" to "Kolejność graczy",
            "players_sep" to "Oddziel imiona przecinkami.",
            "add_custom_question" to "Dodaj własne pytanie",
            "swipetalk_story" to "SwipeTalk Story",
            "share_swipetalk" to "Udostępnij SwipeTalk",
            "expansion_packs" to "Pakiety rozszerzeń",
            "expansion_desc" to "Cotygodniowe pakiety i dodatki imprezowe.",
            "story_screenshot" to "Gotowe do udostępnienia",
            "welcome_back" to "WITAJ PONOWNIE",
            "ready_to_swipe" to "Gotowy na swipe?",
            "free_today" to "Dziś za darmo",
            "free_desc" to "swipe'ów zostało. Premium odblokowuje wszystko.",
            "pro" to "PRO",
            "unlock_premium" to "Odblokuj Premium",
            "unlock" to "Odblokuj",
            "play_now" to "Graj teraz",
            "daily_question" to "Pytanie dnia",
            "fresh_every_day" to "Nowe każdego dnia",
            "daily_mode" to "Tryb dzienny",
            "open_deck" to "Otwórz talię",
            "local_spark" to "Lokalny generator nastroju",
            "generate_question" to "Generuj pytanie",
            "party_randomizer" to "Imprezowy losownik",
            "jump_straight" to "Wskocz prosto do losowej talii.",
            "spin_deck" to "Losuj talię",
            "crowd_favorites" to "Ulubione",
            "built_social" to "Stworzone dla towarzystwa",
            "drinking_twist" -> " Dodatek alkoholowy: przegrany głosowania pije łyka.",
            "mood_playful" to "Zabawny",
            "mood_deep" to "Głęboki",
            "mood_flirty" to "Flirciarski",
            "mood_chaotic" to "Chaotyczny",
            "mood_cozy" to "Przytulny",
        ),
        "es" to mapOf(
            "play" to "Jugar",
            "explore" to "Explorar",
            "stories" to "Historias",
            "profile" to "Perfil",
            "premium" to "Premium",
            "go_premium" to "Hacerse Premium",
            "settings" to "Ajustes",
            "skip" to "Saltar",
            "answer" to "Responder",
            "share" to "Compartir",
            "app_language" to "Idioma",
            "select_language" to "Seleccionar idioma",
            "welcome_back" to "BIENVENIDO",
            "ready_to_swipe" to "¿Listo para jugar?",
            "deck_complete" to "Mazo completado",
            "shuffle" to "Barajar",
            "replay" to "Rejugar",
            "bookmark" to "Marcador",
            "save" to "Guardar",
            "cancel" to "Cancelar",
            "add" to "Añadir",
            "unlimited_swipes" to "Swipes ilimitados",
            "turn" to "turno",
        ),
        "it" to mapOf(
            "play" to "Gioca",
            "explore" to "Esplora",
            "stories" to "Storie",
            "profile" to "Profilo",
            "premium" to "Premium",
            "go_premium" to "Passa a Premium",
            "settings" to "Impostazioni",
            "skip" to "Salta",
            "answer" to "Rispondi",
            "share" to "Condividi",
            "app_language" to "Lingua",
            "select_language" to "Seleziona lingua",
            "welcome_back" to "BENTORNATO",
            "ready_to_swipe" to "Pronto per giocare?",
            "deck_complete" to "Mazzo completato",
            "shuffle" to "Mischia",
            "replay" to "Rigioca",
            "bookmark" to "Segnalibro",
            "save" to "Salva",
            "cancel" to "Annulla",
            "add" to "Aggiungi",
            "unlimited_swipes" to "Swipe illimitati",
            "turn" to "turno",
        ),
        "de" to mapOf(
            "play" to "Spielen",
            "explore" to "Entdecken",
            "stories" to "Storys",
            "profile" to "Profil",
            "premium" to "Premium",
            "go_premium" to "Premium holen",
            "settings" to "Einstellungen",
            "skip" to "Überspringen",
            "answer" to "Antworten",
            "share" to "Teilen",
            "app_language" to "Sprache",
            "select_language" to "Sprache wählen",
            "welcome_back" to "WILLKOMMEN",
            "ready_to_swipe" to "Bereit zu spielen?",
            "deck_complete" to "Deck abgeschlossen",
            "shuffle" to "Mischen",
            "replay" to "Wiederholen",
            "bookmark" to "Lesezeichen",
            "save" to "Speichern",
            "cancel" to "Abbrechen",
            "add" to "Hinzufügen",
            "unlimited_swipes" to "Unbegrenzte Swipes",
            "turn" to "dran",
        ),
        "ru" to mapOf(
            "play" to "Играть",
            "explore" to "Обзор",
            "stories" to "Истории",
            "profile" to "Профиль",
            "premium" to "Премиум",
            "go_premium" to "Стать Премиум",
            "settings" to "Настройки",
            "skip" to "Пропустить",
            "answer" to "Ответить",
            "share" to "Поделиться",
            "app_language" to "Язык приложения",
            "select_language" to "Выбрать язык",
            "welcome_back" to "С ВОЗВРАЩЕНИЕМ",
            "ready_to_swipe" to "Готовы играть?",
            "deck_complete" to "Колода пройдена",
            "shuffle" to "Перемешать",
            "replay" to "Сначала",
            "bookmark" to "Закладка",
            "save" to "Сохранить",
            "cancel" to "Отмена",
            "add" to "Добавить",
            "unlimited_swipes" to "Безлимит",
            "turn" to "ход",
        ),
        "uk" to mapOf(
            "play" to "Грати",
            "explore" to "Огляд",
            "stories" to "Історії",
            "profile" to "Профіль",
            "premium" to "Преміум",
            "go_premium" to "Стати Преміум",
            "settings" to "Налаштування",
            "skip" to "Пропустити",
            "answer" to "Відповісти",
            "share" to "Поділитися",
            "app_language" to "Мова додатка",
            "select_language" to "Вибрати мову",
            "welcome_back" to "З ПОВЕРНЕННЯМ",
            "ready_to_swipe" to "Готові грати?",
            "deck_complete" to "Колоду пройдено",
            "shuffle" to "Перемішати",
            "replay" to "Спочатку",
            "bookmark" to "Закладка",
            "save" to "Зберегти",
            "cancel" to "Скасувати",
            "add" to "Додати",
            "unlimited_swipes" to "Безліміт",
            "turn" to "хід",
        ),
    )

    fun get(key: String, lang: String): String {
        return strings[lang]?.get(key) ?: strings["en"]?.get(key) ?: key
    }

    fun translateCategory(id: String, lang: String, default: String): String {
        if (lang == "en") return default
        return when (lang) {
            "pl" -> when (id) {
                "family-fun" -> "Rodzinna zabawa"
                "friends-night" -> "Wieczór ze znajomymi"
                "couples" -> "Dla par"
                "deep-talk" -> "Głębokie rozmowy"
                "spicy-questions" -> "Pikantne pytania"
                "ice-breakers" -> "Lodołamacze"
                "party-mode" -> "Tryb imprezy"
                "would-you-rather" -> "Co wolisz?"
                "truth-questions" -> "Pytania prawdy"
                "challenges" -> "Wyzwania"
                "ultimate-mix" -> "Ultimate Mix"
                else -> default
            }
            "es" -> when (id) {
                "family-fun" -> "Diversión familiar"
                "friends-night" -> "Noche de amigos"
                "couples" -> "Parejas"
                "deep-talk" -> "Charla profunda"
                "spicy-questions" -> "Preguntas picantes"
                "ice-breakers" -> "Rompehielos"
                "party-mode" -> "Modo fiesta"
                "would-you-rather" -> "¿Qué prefieres?"
                "truth-questions" -> "Preguntas de verdad"
                "challenges" -> "Desafíos"
                "ultimate-mix" -> "Mezcla definitiva"
                else -> default
            }
            "it" -> when (id) {
                "family-fun" -> "Divertimento in famiglia"
                "friends-night" -> "Serata tra amici"
                "couples" -> "Coppie"
                "deep-talk" -> "Chiacchiere profonde"
                "spicy-questions" -> "Domande piccanti"
                "ice-breakers" -> "Rompighiaccio"
                "party-mode" -> "Modalità festa"
                "would-you-rather" -> "Cosa preferiresti?"
                "truth-questions" -> "Domande verità"
                "challenges" -> "Sfide"
                "ultimate-mix" -> "Mix definitivo"
                else -> default
            }
            "de" -> when (id) {
                "family-fun" -> "Familienspaß"
                "friends-night" -> "Freunde-Abend"
                "couples" -> "Paare"
                "deep-talk" -> "Tiefgründige Gespräche"
                "spicy-questions" -> "Pikante Fragen"
                "ice-breakers" -> "Eisbrecher"
                "party-mode" -> "Party-Modus"
                "would-you-rather" -> "Würdest du eher?"
                "truth-questions" -> "Wahrheitsfragen"
                "challenges" -> "Herausforderungen"
                "ultimate-mix" -> "Ultimativer Mix"
                else -> default
            }
            "ru" -> when (id) {
                "family-fun" -> "Семейное веселье"
                "friends-night" -> "Вечер с друзьями"
                "couples" -> "Для пар"
                "deep-talk" -> "Глубокие темы"
                "spicy-questions" -> "Пикантные вопросы"
                "ice-breakers" -> "Ледоколы"
                "party-mode" -> "Режим вечеринки"
                "would-you-rather" -> "Что бы вы выбрали?"
                "truth-questions" -> "Вопросы правды"
                "challenges" -> "Вызовы"
                "ultimate-mix" -> "Ультимативный микс"
                else -> default
            }
            "uk" -> when (id) {
                "family-fun" -> "Сімейні розваги"
                "friends-night" -> "Вечір з друзями"
                "couples" -> "Для пар"
                "deep-talk" -> "Глибокі розмови"
                "spicy-questions" -> "Пікантні питання"
                "ice-breakers" -> "Льодоколи"
                "party-mode" -> "Режим вечірки"
                "would-you-rather" -> "Що б ви обрали?"
                "truth-questions" -> "Питання правди"
                "challenges" -> "Виклики"
                "ultimate-mix" -> "Ультимативний мікс"
                else -> default
            }
            else -> default
        }
    }

    fun translateDesc(id: String, lang: String, default: String): String {
        if (lang == "en") return default
        return when (lang) {
            "pl" -> when (id) {
                "family-fun" -> "Ciepłe, zabawne pytania, które są bezpieczne, nostalgiczne i błyskawicznie zbliżają."
                "friends-night" -> "Jasne, zabawne pytania stworzone dla chaosu, opowieści i wspólnych żartów."
                "couples" -> "Romantyczne, szczere pytania dla chemii, komfortu i prawdziwej więzi."
                "deep-talk" -> "Refleksyjne pytania z dawką spokoju i głębi na późną noc."
                "spicy-questions" -> "Flirciarskie i premium z neonowym sznytem, zabawnym napięciem i bezpiecznymi granicami."
                "ice-breakers" -> "Pytania na szybki start z jasnym optymizmem i łatwymi tematami."
                "party-mode" -> "Neonowe pytania i wyzwania zaprojektowane, by natychmiast rozkręcić towarzystwo."
                "would-you-rather" -> "Zabawne dylematy nastawione na odważne wybory, szybki śmiech i debaty."
                "truth-questions" -> "Klasyczne, czyste i szczere pytania z redakcyjnym szlifem premium."
                "challenges" -> "Energetyczne mini-występy i szybkie wyzwania, które poruszają ludzi."
                else -> default
            }
            else -> default
        }
    }

    fun translatePrompt(style: PromptStyle, anchor: String, followUp: String, variant: Int, lang: String): String? {
        if (lang == "en") return null
        return when (lang) {
            "pl" -> when (style) {
                PromptStyle.WARM -> when (variant) {
                    0 -> "Podziel się $anchor i wyjaśnij $followUp."
                    1 -> "Opowiedz o $anchor i powiedz nam $followUp."
                    2 -> "Wybierz $anchor i rozwiń temat $followUp."
                    else -> "Otwórz się na temat $anchor i wyjaw $followUp."
                }
                PromptStyle.PLAYFUL -> when (variant) {
                    0 -> "Powiedz grupie o $anchor i zdecyduj $followUp."
                    1 -> "Kto jest powiązany z $anchor, i $followUp?"
                    2 -> "Przeanalizuj $anchor i powiedz nam $followUp."
                    else -> "Opowiedz historię stojącą za $anchor i wyjaśnij $followUp."
                }
                PromptStyle.ROMANTIC -> when (variant) {
                    0 -> "W związku, porozmawiaj o $anchor i podziel się $followUp."
                    1 -> "Dla par: rozpakuj temat $anchor i wyjaw $followUp."
                    2 -> "Wybierz $anchor i wyjaśnij $followUp."
                    else -> "Otwórz się na temat $anchor i powiedz $followUp."
                }
                PromptStyle.REFLECTIVE -> when (variant) {
                    0 -> "Zastanów się nad $anchor i zgłęb $followUp."
                    1 -> "Zanurz się głębiej w $anchor i wyjaśnij $followUp."
                    2 -> "Porozmawiaj szczerze o $anchor i nazwij $followUp."
                    else -> "Zwolnij i rozpakuj temat $anchor, a potem podziel się $followUp."
                }
                PromptStyle.SPICY -> when (variant) {
                    0 -> "Podkręć flirty przy $anchor i powiedz $followUp."
                    1 -> "Bądź odważny w temacie $anchor i wyjaśnij $followUp."
                    2 -> "Pobaw się tematem $anchor i wyjaw $followUp."
                    else -> "Podaj pikantną wersję $anchor i podziel się $followUp."
                }
                PromptStyle.ENERGETIC -> when (variant) {
                    0 -> "Szybka piłka: wybierz $anchor i powiedz nam $followUp."
                    1 -> "Zacznij łatwo od $anchor i wyjaśnij $followUp."
                    2 -> "Rozgrzej towarzystwo dzięki $anchor i powiedz nam $followUp."
                    else -> "Przełam lody z $anchor i powiedz $followUp."
                }
                PromptStyle.PARTY -> when (variant) {
                    0 -> "Party check: wybierz $anchor i powiedz nam $followUp."
                    1 -> "Rozkręć temat $anchor i wyjaśnij $followUp."
                    2 -> "W trybie imprezy rozpakuj $anchor i powiedz $followUp."
                    else -> "Przed kolejną kolejką wybierz $anchor i podziel się $followUp."
                }
                PromptStyle.WOULD_YOU_RATHER -> "Co byś wolał: $anchor czy $followUp?"
                PromptStyle.TRUTH -> when (variant) {
                    0 -> "Powiedz prawdę o $anchor i wyjaw $followUp."
                    1 -> "Runda prawdy: rozpakuj $anchor i powiedz $followUp."
                    2 -> "Bądź szczery co do $anchor i wyjaśnij $followUp."
                    else -> "Odrzuć wygładzoną wersję i powiedz o $anchor z $followUp."
                }
                PromptStyle.CHALLENGE -> when (variant) {
                    0 -> "Karta wyzwania: $anchor, $followUp."
                    1 -> "Zrób to teraz: $anchor, potem zajmij się $followUp."
                    2 -> "Twój ruch: $anchor, plus $followUp."
                    else -> "Podejmij wyzwanie i $anchor, podczas gdy $followUp."
                }
                PromptStyle.COZY -> when (variant) {
                    0 -> "Karta na późną noc: porozmawiaj o $anchor i powiedz $followUp."
                    1 -> "Po zmroku rozpakuj temat $anchor i wyjaśnij $followUp."
                    2 -> "W spokojniejszym gronie podziel się $anchor i powiedz nam $followUp."
                    else -> "Wybierz nocną trasę w temacie $anchor i wyjaw $followUp."
                }
                else -> null
            }
            // Basic translation logic for other languages to avoid English prompts if possible
            "es" -> when (style) {
                PromptStyle.WARM -> "Comparte $anchor y explica $followUp."
                PromptStyle.PLAYFUL -> "Cuéntale al grupo sobre $anchor y decide $followUp."
                PromptStyle.WOULD_YOU_RATHER -> "¿Preferirías $anchor o $followUp?"
                PromptStyle.TRUTH -> "Di la verdad sobre $anchor y revela $followUp."
                else -> null
            }
            "it" -> when (style) {
                PromptStyle.WARM -> "Condividi $anchor e spiega $followUp."
                PromptStyle.PLAYFUL -> "Racconta al gruppo di $anchor e decidi $followUp."
                PromptStyle.WOULD_YOU_RATHER -> "Preferiresti $anchor o $followUp?"
                PromptStyle.TRUTH -> "Di' la verità su $anchor e rivela $followUp."
                else -> null
            }
            "de" -> when (style) {
                PromptStyle.WARM -> "Teile $anchor und erkläre $followUp."
                PromptStyle.PLAYFUL -> "Erzähle der Gruppe von $anchor und entscheide $followUp."
                PromptStyle.WOULD_YOU_RATHER -> "Würdest du eher $anchor oder $followUp?"
                PromptStyle.TRUTH -> "Sag die Wahrheit über $anchor und verrate $followUp."
                else -> null
            }
            "ru" -> when (style) {
                PromptStyle.WARM -> "Поделись $anchor и объясни $followUp."
                PromptStyle.PLAYFUL -> "Расскажи группе о $anchor и реши $followUp."
                PromptStyle.WOULD_YOU_RATHER -> "Вы бы предпочли $anchor или $followUp?"
                PromptStyle.TRUTH -> "Скажи правду о $anchor и раскрой $followUp."
                else -> null
            }
            "uk" -> when (style) {
                PromptStyle.WARM -> "Поділися $anchor та поясни $followUp."
                PromptStyle.PLAYFUL -> "Розкажи групі про $anchor та виріши $followUp."
                PromptStyle.WOULD_YOU_RATHER -> "Ви б обрали $anchor чи $followUp?"
                PromptStyle.TRUTH -> "Скажи правду про $anchor та розкрий $followUp."
                else -> null
            }
            else -> null
        }
    }

    fun translateAnchor(anchor: String, lang: String): String {
        if (lang == "en") return anchor
        return when (lang) {
            "pl" -> when (anchor) {
                "the family ritual that instantly sets the mood" -> "rodzinny rytuał, który natychmiast buduje nastrój"
                "the relative who always steals the spotlight" -> "krewny, który zawsze kradnie show"
                "the meal that feels most like home" -> "posiłek, który najbardziej przypomina dom"
                "the childhood rule everyone still remembers" -> "zasada z dzieciństwa, którą wszyscy pamiętają"
                "the photo that says everything about your family" -> "zdjęcie, które mówi wszystko o twojej rodzinie"
                "the trip that became a legendary story" -> "wycieczka, która stała się legendą"
                "the inside joke that survived every reunion" -> "wewnętrzny żart, który przetrwał każde spotkanie"
                "the tiny habit you copied from home" -> "mały nawyk, który wyniosłeś z domu"
                "the celebration that always turns chaotic" -> "uroczystość, która zawsze kończy się chaosem"
                "the tradition you would pass on forever" -> "tradycja, którą przekazywałbyś w nieskończoność"
                
                "the friend habit that deserves a warning label" -> "nawyk przyjaciela, który zasługuje na ostrzeżenie"
                "the night out nobody can retell the same way" -> "wieczorne wyjście, którego nikt nie opowiada tak samo"
                "the group chat energy that defines your crew" -> "energia czatu grupowego, która definiuje waszą ekipę"
                "the friend most likely to accidentally start chaos" -> "przyjaciel, który najpewniej przypadkiem wywoła chaos"
                "the moment your friendship leveled up" -> "moment, w którym wasza przyjaźń weszła na wyższy poziom"
                "the tiny tradition that makes every hang better" -> "mała tradycja, która ulepsza każde spotkanie"
                "the backup plan your crew always ends up using" -> "plan awaryjny, z którego wasza ekipa zawsze korzysta"
                "the most iconic entrance someone in the group has made" -> "najbardziej ikoniczne wejście kogoś z grupy"
                "the dare that still gets mentioned" -> "wyzwanie, o którym wciąż się wspomina"
                "the reason your friend group actually works" -> "powód, dla którego wasza grupa znajomych naprawdę działa"

                "a belief you still question" -> "przekonanie, które wciąż kwestionujesz"
                "the version of success you no longer chase" -> "wersja sukcesu, za którą już nie gonisz"
                "the part of yourself you understand better now" -> "część siebie, którą teraz lepiej rozumiesz"
                "a fear that changed shape over the years" -> "strach, który zmienił formę przez lata"
                "the silence that taught you something important" -> "cisza, która nauczyła cię czegoś ważnego"
                "a moment that quietly redirected your life" -> "moment, który po cichu zmienił bieg twojego życia"
                "the expectation you had to release" -> "oczekiwanie, które musiałeś odpuścić"
                "the truth you learned the slow way" -> "prawda, której nauczyłeś się powoli"
                "the boundary that improved your peace" -> "granica, która poprawiła twój spokój"
                "the memory you interpret differently today" -> "wspomnienie, które dzisiaj interpretujesz inaczej"
                
                "the flirty move that usually works on you" -> "flirciarski ruch, który zwykle na ciebie działa"
                "the kind of tension that makes a room interesting" -> "rodzaj napięcia, który sprawia, że w pokoju robi się ciekawie"
                "the bold compliment you would love to hear" -> "odważny komplement, który chciałbyś usłyszeć"
                "the date vibe that instantly raises the stakes" -> "klimat randki, który natychmiast podnosi stawkę"
                "the playful risk you secretly enjoy" -> "zabawne ryzyko, które potajemnie lubisz"
                "the rule you'd break for chemistry" -> "zasada, którą złamałbyś dla chemii"
                "the look that tells you somebody is interested" -> "spojrzenie, które mówi ci, że ktoś jest zainteresowany"
                "the harmless fantasy that makes you grin" -> "niewinna fantazja, która sprawia, że się uśmiechasz"
                "the teasing energy you can handle all night" -> "przekorna energia, którą możesz znosić całą noc"
                "the confidence move that changes everything" -> "pewny siebie ruch, który zmienia wszystko"

                "the random skill people never guess you have" -> "losowa umiejętność, której ludzie nigdy by u ciebie nie zgadli"
                "the snack that could represent your personality" -> "przekąska, która mogłaby reprezentować twoją osobowość"
                "the tiny thing that guarantees a good mood" -> "mała rzecz, która gwarantuje dobry nastrój"
                "the fictional world you'd visit first" -> "fikcyjny świat, który odwiedziłbyś jako pierwszy"
                "the job you'd try for one day just for fun" -> "praca, której spróbowałbyś przez jeden dzień dla zabawy"
                "the weird talent that deserves more respect" -> "dziwny talent, który zasługuje na większy szacunek"
                "the playlist mood you default to" -> "nastrój playlisty, który wybierasz domyślnie"
                "the place you'd teleport to this weekend" -> "miejsce, do którego teleportowałbyś się w ten weekend"
                "the harmless hill you're willing to die on" -> "niewinna sprawa, której będziesz bronić do końca"
                "the everyday luxury you refuse to give up" -> "codzienny luksus, z którego nie zrezygnujesz"

                "the move that instantly raises the energy" -> "ruch, który natychmiast podnosi energię"
                "the party role you always end up playing" -> "rola imprezowa, którą zawsze kończysz grając"
                "the song that flips the whole room" -> "piosenka, która zmienia nastrój całego pokoju"
                "the chaos moment you secretly hope happens" -> "moment chaosu, na który potajemnie liczysz"
                "the drink or snack that defines the night" -> "napój lub przekąska, która definiuje noc"
                "the friend most likely to disappear and return legendary" -> "przyjaciel, który najpewniej zniknie i wróci jako legenda"
                "the last-minute decision that creates the best stories" -> "decyzja w ostatniej chwili, która tworzy najlepsze historie"
                "the dance move you can defend with confidence" -> "ruch taneczny, którego możesz bronić z pewnością siebie"
                "the party rule nobody says out loud" -> "zasada imprezowa, o której nikt nie mówi głośno"
                "the sign that the night officially peaked" -> "znak, że noc oficjalnie osiągnęła swój szczyt"

                "restart one amazing day from scratch" -> "zacząć jeden niesamowity dzień od nowa"
                "know every group chat secret from the last year" -> "znać każdy sekret z czatów grupowych z ostatniego roku"
                "swap lives with your funniest friend for a weekend" -> "zamienić się życiem z najzabawniejszym przyjacielem na weekend"
                "always choose the playlist or always choose the destination" -> "zawsze wybierać playlistę czy zawsze wybierać cel podrży"
                "relive your best vacation or your best birthday" -> "przeżyć ponownie najlepsze wakacje czy najlepsze urodziny"
                "win every debate or every dare" -> "wygrywać każdą debatę czy każde wyzwanie"
                "be the mystery guest or the last one to arrive" -> "być tajemniczym gościem czy ostatnią osobą, która przychodzi"
                "have perfect honesty or perfect timing" -> "mieć idealną szczerość czy idealne wyczucie czasu"
                "give up coffee or give up music for a month" -> "zrezygnować z kawy czy zrezygnować z muzyki na miesiąc"
                "know your future meet-cute or your future career move" -> "poznać swoje przyszłe spotkanie jak z filmu czy swój przyszły ruch zawodowy"

                "the opinion you soften because the room isn't ready" -> "opinia, którą łagodzisz, bo towarzystwo nie jest gotowe"
                "the habit you defend even though it makes no sense" -> "nawyk, którego bronisz, mimo że nie ma sensu"
                "the compliment you replay in your head" -> "komplement, który odtwarzasz w głowie"
                "the moment you pretended to know what you were doing" -> "moment, w którym udawałeś, że wiesz, co robisz"
                "the thing you wish people asked you more often" -> "rzecz, o którą chciałbyś, żeby ludzie pytali cię częściej"
                "the fear you disguise as being busy" -> "strach, który maskujesz byciem zajętym"
                "the last time you changed your mind publicly" -> "ostatni raz, kiedy publicznie zmieniłeś zdanie"
                "the part of your personality people misread" -> "część twojej osobowości, którą ludzie źle odczytują"
                "the secret goal you've barely said out loud" -> "ukryty cel, o którym ledwo wspomniałeś głośno"
                "the decision you're still quietly proud of" -> "decyzja, z której wciąż jesteś po cichu dumny"

                "describe your week like a movie trailer" -> "opisz swój tydzień jak zwiastun filmu"
                "roast your own taste in one affectionate sentence" -> "zażartuj ze swojego gustu w jednym czułym zdaniu"
                "pitch your dream vacation like a chaotic startup" -> "zaprezentuj wymarzone wakacje jak chaotyczny startup"
                "act out your morning routine without words" -> "odegraj swoją poranną rutynę bez słów"
                "give the table your best fake TED Talk opening" -> "zaprezentuj grupie swój najlepszy udawany wstęp do TED Talka"
                "recreate your most dramatic text using only gestures" -> "odtwórz swój najbardziej dramatyczny SMS używając tylko gestów"
                "make up a slogan for this group on the spot" -> "wymyśl slogan dla tej grupy na poczekaniu"
                "rank the room by who would survive a zombie movie" -> "oceń grupę pod kątem tego, kto przetrwałby film o zombie"
                "tell a humble brag so suspicious everyone laughs" -> "opowiedz o sukcesie w tak podejrzany sposób, żeby wszyscy się śmiali"
                "sell an everyday object like it's luxury tech" -> "sprzedaj codzienny przedmiot, jakby to była luksusowa technologia"

                else -> anchor
            }
            // Add other languages as needed. For brevity, only common anchors or partial translations
            else -> anchor
        }
    }

    fun translateFollowUp(followUp: String, lang: String): String {
        if (lang == "en") return followUp
        return when (lang) {
            "pl" -> when (followUp) {
                "what makes it unforgettable" -> "co sprawia, że jest to niezapomniane"
                "who would tell the story best" -> "kto najlepiej opowiedziałby tę historię"
                "what changed about it over time" -> "co zmieniło się w tym z biegiem czasu"
                "which detail people always leave out" -> "jaki szczegół ludzie zawsze pomijają"
                "why it still makes you laugh" -> "dlaczego wciąż cię to śmieszy"
                "what it reveals about your home life" -> "co to mówi o twoim życiu domowym"
                "who would defend it the hardest" -> "kto broniłby tego najbardziej"
                "how you'd remix it today" -> "jak byś to dzisiaj odświeżył"
                "what a new person would find surprising" -> "co nowa osoba uznałaby za zaskakujące"
                "what feeling comes back instantly" -> "jakie uczucie natychmiast wraca"
                
                "who owns that role the hardest" -> "kto najlepiej odnajduje się w tej roli"
                "what everyone secretly agrees about it" -> "co do czego wszyscy po cichu się zgadzają"
                "what made it hilarious in real time" -> "co sprawiło, że było to przezabawne w tamtej chwili"
                "how it would go wrong tonight" -> "jak mogłoby to pójść nie tak dzisiejszego wieczoru"
                "why it became part of the lore" -> "dlaczego stało się to częścią waszej legendy"
                "which person would deny it first" -> "kto zaprzeczyłby temu pierwszy"
                "how strangers would read your crew" -> "jak obcy ludzie odebraliby waszą ekipę"
                "what should never happen again" -> "co nigdy nie powinno się powtórzyć"
                "what the group learned from it" -> "czego grupa się z tego nauczyła"
                "what deserves a sequel" -> "co zasługuje na kontynuację"

                "what changed your mind" -> "co sprawiło, że zmieniłeś zdanie"
                "what it reveals about you now" -> "co to mówi o tobie dzisiaj"
                "why it took time to see clearly" -> "dlaczego zrozumienie tego zajęło czas"
                "what still feels unresolved" -> "co wciąż wydaje się nierozwiązane"
                "what you would tell your younger self" -> "co powiedziałbyś młodszemu sobie"
                "where it still shows up in daily life" -> "gdzie to wciąż objawia się w codziennym życiu"
                "what part is hardest to explain" -> "która część jest najtrudniejsza do wyjaśnienia"
                "what healing looked like there" -> "jak wyglądało uzdrawianie w tej kwestii"
                "why the answer keeps evolving" -> "dlaczego odpowiedź wciąż ewoluuje"
                "what question it left behind" -> "jakie pytanie po sobie zostawiło"

                "why it gets your attention" -> "dlaczego przyciąga twoją uwagę"
                "what makes it playful instead of awkward" -> "co sprawia, że jest to zabawne, a nie niezręczne"
                "where the line should stay" -> "gdzie powinna przebiegać granica"
                "what turns it from cute to unforgettable" -> "co zmienia to z uroczego w niezapomniane"
                "what vibe would ruin it fast" -> "jaki klimat szybko by to zepsuł"
                "how you'd answer in person" -> "jak odpowiedziałbyś osobiście"
                "what it says about your type" -> "co to mówi o twoim typie"
                "what part feels unexpectedly vulnerable" -> "która część wydaje się nieoczekiwanie wrażliwa"
                "when it becomes too much" -> "kiedy staje się tego za dużo"
                "how you would make it feel mutual" -> "jak sprawiłbyś, by było to obustronne"

                "why it fits you so well" -> "dlaczego tak dobrze do ciebie pasuje"
                "what people usually get wrong about it" -> "co ludzie zwykle w tym źle rozumieją"
                "who here would agree the fastest" -> "kto tutaj zgodziłby się najszybciej"
                "what makes it more fun than practical" -> "co sprawia, że jest to bardziej zabawne niż praktyczne"
                "how it would go in real life" -> "jak by to wyglądało w rzeczywistości"
                "what memory it connects to" -> "z jakim wspomnieniem się to łączy"
                "what version of you shows up there" -> "jaka wersja ciebie się tam ujawnia"
                "what would surprise the table about it" -> "co zaskoczyłoby grupę w tym temacie"
                "how you'd sell it in one sentence" -> "jak byś to sprzedał w jednym zdaniu"
                "what would make it even better" -> "co sprawiłoby, że byłoby jeszcze lepsze"

                "who in the room embodies it best" -> "kto w tym pokoju najlepiej to uosabia"
                "what makes it worth the risk" -> "co sprawia, że warto zaryzykować"
                "when it crosses from fun to messy" -> "kiedy przekracza granicę między zabawą a bałaganem"
                "what everyone remembers the next day" -> "co wszyscy pamiętają następnego dnia"
                "what should happen more often" -> "co powinno zdarzać się częściej"
                "what absolutely should not repeat" -> "co absolutnie nie powinno się powtórzyć"
                "how you'd escalate it one level" -> "jak byś to podkręcił o jeden poziom"
                "why it works every time" -> "dlaczego to działa za każdym razem"
                "what the host needs to know" -> "co gospodarz musi wiedzieć"
                "how the story gets told tomorrow" -> "jak ta historia zostanie opowiedziana jutro"

                "it guaranteed a story nobody would believe" -> "gwarantowało to historię, w którą nikt by nie uwierzył"
                "you had to explain the choice to the whole group" -> "musiałbyś wyjaśnić ten wybór całej grupie"
                "one friend could veto your answer" -> "jeden przyjaciel mógłby zawetować twoją odpowiedź"
                "you only got one sentence to defend it" -> "miałbyś tylko jedno zdanie na obronę"
                "it changed how people saw you" -> "zmieniło to, jak postrzegają cię ludzie"
                "you had to live with it for a year" -> "musiałbyś z tym żyć przez rok"
                "it became your new reputation" -> "stało się to twoją nową reputacją"
                "someone you admire judged the answer" -> "ktoś, kogo podziwiasz, ocenił tę odpowiedź"
                "it unlocked one unexpected bonus" -> "odblokowało to jeden nieoczekiwany bonus"
                "it came with one hilarious downside" -> "wiązało się to z jednym zabawnym minusem"

                "what the honest version sounds like" -> "jak brzmi szczera wersja"
                "why you don't always say it plainly" -> "dlaczego nie zawsze mówisz to wprost"
                "what it reveals beneath the surface" -> "co kryje się pod powierzchnią"
                "who would understand it quickest" -> "kto zrozumiałby to najszybciej"
                "what a bolder answer would be" -> "jaka byłaby odważniejsza odpowiedź"
                "when it became true for you" -> "kiedy stało się to dla ciebie prawdą"
                "what would surprise people most" -> "co najbardziej zaskoczyłoby ludzi"
                "what still feels risky to admit" -> "co wciąż wydaje się ryzykowne do przyznania"
                "how you'd explain it without performing" -> "jak byś to wyjaśnił bez udawania"
                "what you hope changes because of it" -> "co masz nadzieję, że się zmieni dzięki temu"

                "then commit to the bit for fifteen seconds" -> "potem kontynuuj to przez piętnaście sekund"
                "while keeping a straight face" -> "zachowując kamienną twarz"
                "and let the group score the performance" -> "i pozwól grupie ocenić występ"
                "before nominating the next player" -> "zanim wyznaczysz kolejnego gracza"
                "using the most serious voice possible" -> "używając najbardziej poważnego głosu, jak to możliwe"
                "with one extra plot twist" -> "z jednym dodatkowym zwrotem akcji"
                "and no backing out halfway" -> "i bez wycofywania się w połowie"
                "while the table tries not to laugh" -> "podczas gdy grupa stara się nie śmiać"
                "like you fully rehearsed it" -> "jakbyś to w pełni wyćwiczył"
                "ending with a dramatic closer" -> "kończąc dramatycznym akcentem"
                
                else -> followUp
            }
            else -> followUp
        }
    }
}
