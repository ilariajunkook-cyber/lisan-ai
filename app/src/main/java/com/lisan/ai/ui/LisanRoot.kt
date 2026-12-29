package com.lisan.ai.ui

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.lisan.ai.data.AppSettings
import com.lisan.ai.ui.theme.LoghatiTheme

@Composable
fun LisanRoot(vm: LisanViewModel = viewModel()) {
    val settings by vm.settings.collectAsState()
    val s = settings
    if (s == null) {
        Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) { CircularProgressIndicator() }
        return
    }
    val dark = when (s.theme) {
        "dark" -> true
        "light" -> false
        else -> isSystemInDarkTheme()
    }
    LoghatiTheme(darkTheme = dark, uiLang = s.uiLang) {
        AppNav(vm, s)
    }
}

private data class NavItem(val route: String, val label: String, val emoji: String)

@Composable
fun AppNav(vm: LisanViewModel, settings: AppSettings) {
    val nav = rememberNavController()
    val backStack by nav.currentBackStackEntryAsState()
    val route = backStack?.destination?.route ?: ""
    val texts = remember(settings.uiLang) { textsFor(settings.uiLang) }
    val items = listOf(
        NavItem("home", texts.navHome, "🏠"),
        NavItem("books", texts.navBooks, "📚"),
        NavItem("watch", texts.navWatch, "🎬"),
        NavItem("scenarios", "مواقف", "🤝"),
        NavItem("settings", texts.navSettings, "⚙️")
    )
    val showBottom = items.any { it.route == route }

    Scaffold(
        bottomBar = {
            if (showBottom) {
                NavigationBar {
                    items.forEach { item ->
                        NavigationBarItem(
                            selected = route == item.route,
                            onClick = {
                                nav.navigate(item.route) {
                                    popUpTo(nav.graph.findStartDestination().id) { saveState = true }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            },
                            icon = { Text(item.emoji) },
                            label = { Text(item.label) }
                        )
                    }
                }
            }
        }
    ) { padding ->
        NavHost(
            navController = nav,
            startDestination = if (settings.learnLang.isBlank()) "picker" else "home",
            modifier = Modifier.padding(padding)
        ) {
            composable("picker") {
                LanguagePickerScreen(vm, texts, onDone = {
                    if (nav.previousBackStackEntry == null) {
                        nav.navigate("placement") {
                            popUpTo("picker") { inclusive = true }
                        }
                    } else {
                        nav.popBackStack()
                    }
                })
            }
            composable("placement") {
                PlacementScreen(
                    vm = vm,
                    texts = texts,
                    settings = settings,
                    onBack = {
                        if (!nav.popBackStack()) {
                            nav.navigate("home") {
                                popUpTo("placement") { inclusive = true }
                            }
                        }
                    },
                    onFinish = {
                        val prevRoute = nav.previousBackStackEntry?.destination?.route
                        if (prevRoute == "picker" || prevRoute == null) {
                            nav.navigate("home") {
                                popUpTo("picker") { inclusive = true }
                            }
                        } else {
                            nav.popBackStack()
                        }
                    }
                )
            }
            composable("home") {
                HomeScreen(
                    vm = vm,
                    texts = texts,
                    settings = settings,
                    onOpenLesson = { id -> nav.navigate("lesson/$id") },
                    onChangeLang = { nav.navigate("picker") },
                    onOpenTutor = { nav.navigate("tutor") },
                    onOpenWords = { nav.navigate("words") },
                    onOpenAbout = { nav.navigate("about") },
                    onOpenAchievements = { nav.navigate("achievements") },
                    onOpenProfiles = { nav.navigate("profiles") },
                    onOpenPlacement = { nav.navigate("placement") },
                    onOpenCall = { nav.navigate("call") },
                    onOpenMap = { nav.navigate("map") }
                )
            }
            composable("map") {
                ProgressMapScreen(vm, texts, settings, onOpenLesson = { id -> nav.navigate("lesson/$id") }, onBack = { nav.popBackStack() })
            }
            composable(
                route = "lesson/{lessonId}",
                arguments = listOf(navArgument("lessonId") { type = NavType.StringType })
            ) { entry ->
                val lessonId = entry.arguments?.getString("lessonId") ?: ""
                LessonScreen(vm, texts, settings, lessonId, onBack = { nav.popBackStack() })
            }
            composable("tutor") {
                TutorScreen(vm, texts, settings, onBack = { nav.popBackStack() }, onOpenSettings = { nav.navigate("settings") })
            }
            composable("books") {
                BooksScreen(vm, texts, settings, onOpenBook = { id -> nav.navigate("reader/$id") })
            }
            composable(
                route = "reader/{bookId}",
                arguments = listOf(navArgument("bookId") { type = NavType.StringType })
            ) { entry ->
                val bookId = entry.arguments?.getString("bookId") ?: ""
                ReaderScreen(vm, texts, settings, bookId, onBack = { nav.popBackStack() })
            }
            composable("watch") {
                WatchScreen(vm, texts, settings, onOpenMyVideo = { nav.navigate("myvideo") })
            }
            composable("myvideo") {
                MyVideoScreen(vm, texts, settings, onBack = { nav.popBackStack() })
            }
            composable("scenarios") {
                ScenarioScreen(vm, texts, settings, onOpenCharacterCalls = { nav.navigate("call") })
            }
            composable("call") {
                CallScreen(vm, texts, settings, onOpenSettings = { nav.navigate("settings") })
            }
            composable("settings") {
                SettingsScreen(
                    vm = vm,
                    texts = texts,
                    settings = settings,
                    onChangeLang = { nav.navigate("picker") },
                    onOpenAbout = { nav.navigate("about") },
                    onOpenPlacement = { nav.navigate("placement") }
                )
            }
            composable("about") {
                AboutScreen(texts, onBack = { nav.popBackStack() })
            }
            composable("words") {
                WordsScreen(vm, texts, settings, onBack = { nav.popBackStack() })
            }
            composable("achievements") {
                AchievementsScreen(vm, texts, settings, onBack = { nav.popBackStack() })
            }
            composable("profiles") {
                ProfilesScreen(vm, texts, onBack = { nav.popBackStack() })
            }
        }
    }
}
