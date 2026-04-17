package org.memory.game.navigation

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

sealed class Routes: NavKey {
    @Serializable
    data object MenuScreen: Routes()
    @Serializable
    data object GameScreen: Routes()
    @Serializable
    data object SettingsScreen: Routes()
    @Serializable
    data object SaveScreen: Routes()

}