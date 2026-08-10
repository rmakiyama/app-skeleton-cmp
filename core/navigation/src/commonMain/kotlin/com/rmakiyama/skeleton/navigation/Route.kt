package com.rmakiyama.skeleton.navigation

import androidx.navigation3.runtime.NavKey
import androidx.savedstate.serialization.SavedStateConfiguration
import kotlinx.serialization.Serializable
import kotlinx.serialization.modules.SerializersModule
import kotlinx.serialization.modules.polymorphic
import kotlinx.serialization.modules.subclass

@Serializable
data object HomeRoute : NavKey

/**
 * Every Route must be registered here, otherwise saving the back stack fails at runtime with
 * `SerializationException: Serializer for subclass '<Route>' is not found`.
 *
 * The registration cannot be derived automatically: kotlinx.serialization resolves polymorphic
 * subtypes from the runtime type, and only does so without registration when the base type is a
 * sealed `@Serializable` one — which `NavKey` is not. The reflection-based alternative that skips
 * registration is Android-only and unusable in commonMain.
 */
val NavKeyConfiguration: SavedStateConfiguration = SavedStateConfiguration {
    serializersModule = SerializersModule {
        polymorphic(NavKey::class) {
            subclass(HomeRoute::class, HomeRoute.serializer())
        }
    }
}
