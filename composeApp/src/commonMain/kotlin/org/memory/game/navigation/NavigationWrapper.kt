package org.memory.game.navigation

import androidx.compose.runtime.Composable
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import org.memory.game.screens.GameScreen
import org.memory.game.screens.MenuScreen
import org.memory.game.screens.SaveScreen
import org.memory.game.screens.SettingsScreen
import org.memory.game.viewmodel.GameViewmodel

@Composable
fun NavigationWrapper(viewmodel: GameViewmodel){
   val backStack = rememberNavBackStack(navConfig, Routes.MenuScreen)
    NavDisplay(
        backStack = backStack,
        onBack = {backStack.removeLastOrNull()},
        entryProvider = entryProvider {
            entry<Routes.MenuScreen>{
                MenuScreen(
                    navigateToSave= { backStack.add(Routes.SaveScreen)},
                    navigateToSettings = { backStack.add(Routes.SettingsScreen)},
                    viewmodel
                )
            }
            entry<Routes.GameScreen>{
                GameScreen(
                    navigateBack = { backStack.removeLastOrNull()},
                    navigateToSave = { backStack.add(Routes.SaveScreen)},
                    viewmodel
                )
            }
            entry<Routes.SettingsScreen>{
                SettingsScreen(
                    navigateToMenu = { backStack.add(Routes.MenuScreen)},
                    viewmodel
                )
            }
            entry<Routes.SaveScreen>{
                SaveScreen(
                    navigateToGame = { backStack.add(Routes.GameScreen)},
                    viewmodel
                )
            }
        }
    )
}