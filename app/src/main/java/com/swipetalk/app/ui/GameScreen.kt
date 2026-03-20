package com.swipetalk.app.ui

import android.view.SoundEffectConstants
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.spring
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.Share
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.swipetalk.app.model.QuestionCard
import com.swipetalk.app.model.SwipeOutcome
import com.swipetalk.app.store.Translations
import com.swipetalk.app.viewmodel.GameUiState
import com.swipetalk.app.viewmodel.GameViewModel
import kotlinx.coroutines.launch

@Composable
internal fun GameRoute(
    viewModel: GameViewModel,
    onBack: () -> Unit,
    onOpenPremium: () -> Unit,
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val context = LocalContext.current
    val lang = uiState.settings.language

    if (uiState.showUpsell) {
        AlertDialog(
            onDismissRequest = viewModel::dismissUpsell,
            title = { Text(Translations.get("daily_limit_reached", lang)) },
            text = { Text(Translations.get("daily_limit_desc", lang)) },
            confirmButton = {
                TextButton(onClick = {
                    viewModel.unlockPreviewPremium()
                    viewModel.dismissUpsell()
                    onOpenPremium()
                }) {
                    Text(Translations.get("go_premium", lang))
                }
            },
            dismissButton = {
                TextButton(onClick = viewModel::dismissUpsell) { Text(Translations.get("later", lang)) }
            },
        )
    }

    GameScreen(
        uiState = uiState,
        onBack = onBack,
        onShare = { card -> shareText(context, "${card.prompt}\n\nSwipeTalk", lang) },
        onFavorite = { viewModel.toggleFavorite(it.id) },
        onReshuffle = viewModel::reshuffle,
        onToggleSpicy = viewModel::setSpicyMode,
        onToggleDrinking = viewModel::setDrinkingMode,
        onToggleSafe = viewModel::setSafeMode,
        canSwipe = viewModel::canSwipe,
        onSwipeCommitted = { viewModel.commitSwipe() },
        onRestart = viewModel::restart,
    )
}

@Composable
private fun GameScreen(
    uiState: GameUiState,
    onBack: () -> Unit,
    onShare: (QuestionCard) -> Unit,
    onFavorite: (QuestionCard) -> Unit,
    onReshuffle: () -> Unit,
    onToggleSpicy: (Boolean) -> Unit,
    onToggleDrinking: (Boolean) -> Unit,
    onToggleSafe: (Boolean) -> Unit,
    canSwipe: () -> Boolean,
    onSwipeCommitted: () -> Unit,
    onRestart: () -> Unit,
) {
    val currentCard = uiState.currentCard
    val lang = uiState.settings.language

    Column(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
            .padding(horizontal = 20.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            IconButton(onClick = onBack) {
                Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back")
            }
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(uiState.category?.title.orEmpty(), style = MaterialTheme.typography.titleLarge)
                Text(uiState.category?.badge.orEmpty(), color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
            }
            Surface(shape = RoundedCornerShape(18.dp), color = MaterialTheme.colorScheme.surface.copy(alpha = 0.9f)) {
                Text(uiState.questionCounter, modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp))
            }
        }

        LinearProgressIndicator(
            progress = { uiState.progress.coerceIn(0f, 1f) },
            modifier = Modifier
                .fillMaxWidth()
                .height(8.dp)
                .clip(RoundedCornerShape(999.dp)),
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
        ) {
            AssistPill(text = "${uiState.turnLabel}'s " + Translations.get("turn", lang))
            AssistPill(
                text = if (uiState.premiumUnlocked) Translations.get("unlimited_swipes", lang) else "${uiState.remainingDailySwipes} " + Translations.get("swipes_left", lang),
            )
        }

        if (uiState.completed || currentCard == null) {
            GlassPanel {
                Text(Translations.get("deck_complete", lang), style = MaterialTheme.typography.headlineMedium)
                Spacer(Modifier.height(8.dp))
                Text(Translations.get("deck_complete_desc", lang))
                Spacer(Modifier.height(14.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    Button(onClick = onRestart) { Text(Translations.get("replay", lang)) }
                    Button(onClick = onReshuffle) { Text(Translations.get("shuffle", lang)) }
                }
            }
        } else {
            SwipeDeck(
                uiState = uiState,
                onShare = { onShare(currentCard) },
                onFavorite = { onFavorite(currentCard) },
                canSwipe = canSwipe,
                onSwipeCommitted = onSwipeCommitted,
            )

            QuickActions(
                isFavorite = uiState.isFavorite,
                spicy = uiState.settings.spicyMode,
                drinking = uiState.settings.drinkingMode,
                safe = uiState.settings.safeMode,
                lang = lang,
                onShare = { onShare(currentCard) },
                onFavorite = { onFavorite(currentCard) },
                onReshuffle = onReshuffle,
                onToggleSpicy = onToggleSpicy,
                onToggleDrinking = onToggleDrinking,
                onToggleSafe = onToggleSafe,
            )
        }
    }
}

@Composable
private fun ColumnScope.SwipeDeck(
    uiState: GameUiState,
    onShare: () -> Unit,
    onFavorite: () -> Unit,
    canSwipe: () -> Boolean,
    onSwipeCommitted: () -> Unit,
) {
    val cards = uiState.queuedCards
    val topCard = cards.firstOrNull() ?: return
    val scope = rememberCoroutineScope()
    val offsetX = remember(topCard.id) { Animatable(0f) }
    val offsetY = remember(topCard.id) { Animatable(0f) }
    var expanded by rememberSaveable(topCard.id) { mutableStateOf(false) }
    val haptics = LocalHapticFeedback.current
    val view = LocalView.current
    val lang = uiState.settings.language

    BoxWithConstraints(
        modifier = Modifier
            .fillMaxWidth()
            .weight(1f),
    ) {
        val width = constraints.maxWidth.toFloat()
        val threshold = width * 0.24f
        val answerAlpha = (offsetX.value / threshold).coerceIn(0f, 1f)
        val skipAlpha = (-offsetX.value / threshold).coerceIn(0f, 1f)

        fun animateBack() {
            scope.launch {
                offsetX.animateTo(0f, spring(dampingRatio = 0.72f, stiffness = 420f))
                offsetY.animateTo(0f, spring(dampingRatio = 0.72f, stiffness = 420f))
            }
        }

        fun runSwipe(outcome: SwipeOutcome) {
            if (!canSwipe()) {
                animateBack()
                return
            }
            haptics.performHapticFeedback(HapticFeedbackType.LongPress)
            view.playSoundEffect(SoundEffectConstants.CLICK)
            scope.launch {
                offsetX.animateTo(
                    targetValue = if (outcome == SwipeOutcome.ANSWER) width * 1.2f else -width * 1.2f,
                    animationSpec = spring(stiffness = 220f),
                )
                onSwipeCommitted()
            }
        }

        Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
            cards.drop(1).take(2).reversed().forEachIndexed { index, _ ->
                Surface(
                    modifier = Modifier
                        .fillMaxWidth(0.94f + index * 0.03f)
                        .aspectRatio(0.78f)
                        .offset(y = (18 - index * 8).dp),
                    shape = RoundedCornerShape(34.dp),
                    color = MaterialTheme.colorScheme.surface.copy(alpha = 0.52f - index * 0.08f),
                    shadowElevation = 8.dp,
                ) {}
            }

            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(0.78f)
                    .graphicsLayer(
                        translationX = offsetX.value,
                        translationY = offsetY.value,
                        rotationZ = offsetX.value / 36f,
                    )
                    .pointerInput(topCard.id) {
                        detectDragGestures(
                            onDrag = { change, dragAmount ->
                                change.consume()
                                scope.launch {
                                    offsetX.snapTo(offsetX.value + dragAmount.x)
                                    offsetY.snapTo(offsetY.value + dragAmount.y)
                                }
                            },
                            onDragEnd = {
                                when {
                                    offsetX.value > threshold -> runSwipe(SwipeOutcome.ANSWER)
                                    offsetX.value < -threshold -> runSwipe(SwipeOutcome.SKIP)
                                    else -> animateBack()
                                }
                            },
                            onDragCancel = { animateBack() },
                        )
                    },
                shape = RoundedCornerShape(38.dp),
                color = MaterialTheme.colorScheme.surface.copy(alpha = 0.96f),
                shadowElevation = 18.dp,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.32f)),
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            brush = Brush.linearGradient(
                                colors = listOf(
                                    uiState.category?.palette?.cardStart ?: MaterialTheme.colorScheme.surface,
                                    uiState.category?.palette?.cardEnd ?: MaterialTheme.colorScheme.surface,
                                ),
                            ),
                        )
                        .background(Color.White.copy(alpha = 0.74f)),
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(22.dp),
                        verticalArrangement = Arrangement.SpaceBetween,
                    ) {
                        AssistPill(text = uiState.category?.title.orEmpty())
                        Column(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalAlignment = Alignment.CenterHorizontally,
                        ) {
                            Text("\"", fontSize = MaterialTheme.typography.headlineLarge.fontSize * 1.3f, color = MaterialTheme.colorScheme.primary.copy(alpha = 0.18f))
                            Spacer(Modifier.height(16.dp))
                            Text(
                                topCard.prompt,
                                style = MaterialTheme.typography.headlineMedium,
                                textAlign = TextAlign.Center,
                            )
                            AnimatedVisibility(visible = expanded) {
                                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                    Spacer(Modifier.height(16.dp))
                                    Text(
                                        topCard.detail + if (uiState.settings.drinkingMode) Translations.get("drinking_twist", lang) else "",
                                        color = MaterialTheme.colorScheme.secondary,
                                        textAlign = TextAlign.Center,
                                    )
                                }
                            }
                        }
                        Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                            ) {
                                ActionBubble(
                                    icon = Icons.AutoMirrored.Rounded.ArrowBack,
                                    label = Translations.get("skip", lang),
                                    tint = MaterialTheme.colorScheme.secondary,
                                    alpha = 0.5f + skipAlpha * 0.5f,
                                ) { runSwipe(SwipeOutcome.SKIP) }
                                ActionBubble(
                                    icon = Icons.AutoMirrored.Rounded.ArrowForward,
                                    label = Translations.get("answer", lang),
                                    tint = MaterialTheme.colorScheme.primary,
                                    alpha = 0.5f + answerAlpha * 0.5f,
                                ) { runSwipe(SwipeOutcome.ANSWER) }
                            }
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                            ) {
                                TextButton(onClick = onShare) { Text(Translations.get("share", lang)) }
                                TextButton(onClick = onFavorite) { Text(Translations.get("bookmark", lang)) }
                                TextButton(onClick = { expanded = !expanded }) { Text(if (expanded) Translations.get("hide_details", lang) else Translations.get("tap_to_expand", lang)) }
                            }
                        }
                    }

                    Text(
                        text = Translations.get("skip", lang).uppercase(),
                        modifier = Modifier
                            .align(Alignment.TopStart)
                            .padding(24.dp)
                            .alpha(skipAlpha),
                        color = Color(0xFFE8627A),
                        fontWeight = FontWeight.Black,
                    )
                    Text(
                        text = Translations.get("answer", lang).uppercase(),
                        modifier = Modifier
                            .align(Alignment.TopEnd)
                            .padding(24.dp)
                            .alpha(answerAlpha),
                        color = MaterialTheme.colorScheme.primary,
                        fontWeight = FontWeight.Black,
                    )
                }
            }
        }
    }
}

@Composable
private fun QuickActions(
    isFavorite: Boolean,
    spicy: Boolean,
    drinking: Boolean,
    safe: Boolean,
    lang: String,
    onShare: () -> Unit,
    onFavorite: () -> Unit,
    onReshuffle: () -> Unit,
    onToggleSpicy: (Boolean) -> Unit,
    onToggleDrinking: (Boolean) -> Unit,
    onToggleSafe: (Boolean) -> Unit,
) {
    GlassPanel {
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            IconButton(onClick = onShare) { Icon(Icons.Rounded.Share, contentDescription = "Share") }
            IconButton(onClick = onFavorite) { Icon(Icons.Rounded.Bookmark, contentDescription = "Favorite", tint = if (isFavorite) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.secondary) }
            IconButton(onClick = onReshuffle) { Icon(Icons.Rounded.Refresh, contentDescription = "Shuffle") }
        }
        Spacer(Modifier.height(10.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            ModePill(label = "Spicy", active = spicy, onClick = { onToggleSpicy(!spicy) })
            ModePill(label = "Drink", active = drinking, onClick = { onToggleDrinking(!drinking) })
            ModePill(label = "Safe", active = safe, onClick = { onToggleSafe(!safe) })
        }
    }
}

@Composable
private fun ActionBubble(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    label: String,
    tint: Color,
    alpha: Float,
    onClick: () -> Unit,
) {
    Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Surface(
            modifier = Modifier.alpha(alpha),
            shape = CircleShape,
            color = Color.White.copy(alpha = 0.68f),
            border = BorderStroke(2.dp, tint.copy(alpha = alpha)),
        ) {
            IconButton(onClick = onClick, modifier = Modifier.size(58.dp)) {
                Icon(icon, contentDescription = label, tint = tint)
            }
        }
        Text(label.uppercase(), color = tint, fontWeight = FontWeight.Bold)
    }
}

@Composable
private fun AssistPill(text: String) {
    Surface(shape = RoundedCornerShape(18.dp), color = MaterialTheme.colorScheme.surface.copy(alpha = 0.9f)) {
        Text(text, modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp), fontWeight = FontWeight.SemiBold)
    }
}

@Composable
private fun ModePill(label: String, active: Boolean, onClick: () -> Unit) {
    Surface(
        modifier = Modifier.clickable(onClick = onClick),
        shape = RoundedCornerShape(18.dp),
        color = if (active) MaterialTheme.colorScheme.primary.copy(alpha = 0.14f) else MaterialTheme.colorScheme.surface.copy(alpha = 0.88f),
        border = BorderStroke(1.dp, if (active) MaterialTheme.colorScheme.primary.copy(alpha = 0.35f) else MaterialTheme.colorScheme.outline.copy(alpha = 0.3f)),
    ) {
        Text(
            label,
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
            color = if (active) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.secondary,
            fontWeight = FontWeight.Bold,
        )
    }
}

@Composable
private fun GlassPanel(content: @Composable ColumnScope.() -> Unit) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        color = MaterialTheme.colorScheme.surface.copy(alpha = 0.7f),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.12f))
    ) {
        Column(
            modifier = Modifier.padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            content = content
        )
    }
}
