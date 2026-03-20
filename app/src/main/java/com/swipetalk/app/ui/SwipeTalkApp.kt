package com.swipetalk.app.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoStories
import androidx.compose.material.icons.rounded.Explore
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.swipetalk.app.SwipeTalkApplication
import com.swipetalk.app.model.AccessTier
import com.swipetalk.app.viewmodel.GameViewModel
import com.swipetalk.app.viewmodel.MainViewModel

private const val PlayRoute = "play"
private const val ExploreRoute = "explore"
private const val StoriesRoute = "stories"
private const val ProfileRoute = "profile"
private const val PremiumRoute = "premium"
private const val GameRoute = "game"
private const val LanguageRoute = "language"

@Composable
fun SwipeTalkApp() {
    val context = LocalContext.current
    val application = context.applicationContext as SwipeTalkApplication
    val mainViewModel: MainViewModel = viewModel(factory = MainViewModel.factory(application))
    val uiState = mainViewModel.uiState.collectAsStateWithLifecycle()
    val navController = rememberNavController()
    val currentRoute = navController.currentBackStackEntryAsState().value?.destination?.route?.substringBefore("/")
    val tabRoutes = setOf(PlayRoute, ExploreRoute, StoriesRoute, ProfileRoute)

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        bottomBar = {
            if (currentRoute in tabRoutes) {
                BottomNavigationBar(
                    currentRoute = currentRoute ?: PlayRoute,
                    onNavigate = { route ->
                        navController.navigate(route) {
                            popUpTo(navController.graph.findStartDestination().id) {
                                saveState = true
                            }
                            launchSingleTop = true
                            restoreState = true
                        }
                    },
                )
            }
        },
    ) { padding ->
        ScreenBackdrop(modifier = Modifier.padding(padding)) {
            val lang = uiState.value.settings.language
            NavHost(navController = navController, startDestination = PlayRoute) {
                composable(PlayRoute) {
                    PlayScreen(
                        state = uiState.value,
                        onOpenCategory = { category ->
                            if (uiState.value.premiumUnlocked || category.accessTier == AccessTier.FREE) {
                                navController.navigate("$GameRoute/${category.id}")
                            } else {
                                navController.navigate(PremiumRoute)
                            }
                        },
                        onOpenPremium = { navController.navigate(PremiumRoute) },
                    )
                }
                composable(ExploreRoute) {
                    ExploreScreen(
                        state = uiState.value,
                        onSelectMood = mainViewModel::selectMood,
                        onGenerateAi = mainViewModel::generateAiQuestion,
                        onRandomDeck = { navController.navigate("$GameRoute/${mainViewModel.randomUnlockedCategoryId()}") },
                        onOpenCategory = { navController.navigate("$GameRoute/${it.id}") },
                    )
                }
                composable(StoriesRoute) {
                    StoriesScreen(
                        state = uiState.value,
                        onShareQuestion = { shareText(context, "${it.prompt}\n\nSwipeTalk", lang) },
                        onShareInvite = { shareText(context, "Join my SwipeTalk room: ${uiState.value.inviteLink}", lang) },
                    )
                }
                composable(ProfileRoute) {
                    ProfileScreen(
                        state = uiState.value,
                        onSetPremium = mainViewModel::setPremiumPreview,
                        onToggleSpicy = mainViewModel::setSpicyMode,
                        onToggleDrinking = mainViewModel::setDrinkingMode,
                        onToggleSafe = mainViewModel::setSafeMode,
                        onSavePlayers = mainViewModel::updatePlayers,
                        onAddCustomQuestion = mainViewModel::addCustomQuestion,
                        onOpenLanguage = { navController.navigate(LanguageRoute) }
                    )
                }
                composable(LanguageRoute) {
                    LanguageScreen(
                        currentLanguage = uiState.value.settings.language,
                        onLanguageSelected = mainViewModel::setLanguage,
                        onBack = { navController.popBackStack() }
                    )
                }
                composable(PremiumRoute) {
                    PremiumScreen(
                        isPremium = uiState.value.premiumUnlocked,
                        onBack = { navController.popBackStack() },
                        onUnlock = {
                            mainViewModel.setPremiumPreview(true)
                            navController.popBackStack()
                        },
                        lang = lang,
                    )
                }
                composable("$GameRoute/{categoryId}") {
                    val gameViewModel: GameViewModel = viewModel(factory = GameViewModel.factory(application))
                    GameRoute(
                        viewModel = gameViewModel,
                        onBack = { navController.popBackStack() },
                        onOpenPremium = { navController.navigate(PremiumRoute) },
                    )
                }
            }
        }
    }
}

@Composable
private fun ScreenBackdrop(modifier: Modifier = Modifier, content: @Composable () -> Unit) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
    ) {
        Box(
            modifier = Modifier
                .size(320.dp)
                .offset(x = (-70).dp, y = (-40).dp)
                .align(Alignment.TopStart)
                .background(
                    brush = Brush.radialGradient(
                        colors = listOf(MaterialTheme.colorScheme.primary.copy(alpha = 0.18f), Color.Transparent),
                        center = Offset.Zero,
                    ),
                ),
        )
        Box(
            modifier = Modifier
                .size(260.dp)
                .offset(x = 70.dp, y = 40.dp)
                .align(Alignment.BottomEnd)
                .background(
                    brush = Brush.radialGradient(
                        colors = listOf(MaterialTheme.colorScheme.tertiary.copy(alpha = 0.2f), Color.Transparent),
                    ),
                ),
        )
        content()
    }
}

@Composable
private fun BottomNavigationBar(currentRoute: String, onNavigate: (String) -> Unit) {
    BottomAppBar(
        modifier = Modifier.navigationBarsPadding(),
        containerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.92f),
    ) {
        listOf(
            Triple(PlayRoute, "Play", Icons.Rounded.Home),
            Triple(ExploreRoute, "Explore", Icons.Rounded.Explore),
            Triple(StoriesRoute, "Stories", Icons.Rounded.AutoStories),
            Triple(ProfileRoute, "Profile", Icons.Rounded.Person),
        ).forEach { (route, label, icon) ->
            NavigationBarItem(
                selected = currentRoute == route,
                onClick = { onNavigate(route) },
                icon = { Icon(icon, contentDescription = label) },
                label = { Text(label) },
            )
        }
    }
}
