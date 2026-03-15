# SwipeTalk

Premium-style Android party game prototype built with Kotlin, Jetpack Compose, Material 3 and MVVM.

## What's inside

- 20 themed categories
- 100 generated cards per category
- Tinder-style swipe gameplay
- tap-to-expand card details
- favorites, custom questions and daily limit logic
- premium upsell flow
- daily question, randomizer, local AI-style prompt generator
- QR invite card and share helpers
- dark mode friendly Compose theme

## Tech

- Kotlin
- Jetpack Compose
- Material 3
- MVVM
- DataStore for lightweight local persistence
- ZXing for QR generation

## Notes

- The repository started empty, so the project skeleton was created from scratch.
- There is no Gradle wrapper in this environment because `gradle` is not installed here.
- Premium is implemented as a local preview toggle, not real Play Billing.
- The AI generator is a local prompt composer, not a cloud model integration.

## Main packages

- `app/src/main/java/com/swipetalk/app/store`
- `app/src/main/java/com/swipetalk/app/viewmodel`
- `app/src/main/java/com/swipetalk/app/ui`

## Suggested next steps

1. Open the project in Android Studio.
2. Let Android Studio sync dependencies and generate local Gradle metadata.
3. Replace the premium preview toggle with Play Billing.
4. Add instrumentation/UI tests once the app is synced locally.
