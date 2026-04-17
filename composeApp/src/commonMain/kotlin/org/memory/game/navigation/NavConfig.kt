package org.memory.game.navigation

import androidx.navigation3.runtime.NavKey
import androidx.savedstate.serialization.SavedStateConfiguration
import kotlinx.serialization.modules.SerializersModule
import kotlinx.serialization.modules.polymorphic

val navConfig = SavedStateConfiguration {
    serializersModule = SerializersModule {
        polymorphic(NavKey::class){
            subclass(Routes.MenuScreen::class, Routes.MenuScreen.serializer())
            subclass(Routes.GameScreen::class, Routes.GameScreen.serializer())
            subclass(Routes.SettingsScreen::class, Routes.SettingsScreen.serializer())
            subclass(Routes.SaveScreen::class, Routes.SaveScreen.serializer())
        }
    }
}