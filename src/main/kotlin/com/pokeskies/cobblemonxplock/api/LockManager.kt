package com.pokeskies.cobblemonxplock.api

import com.cobblemon.mod.common.pokemon.Pokemon
import com.pokeskies.cobblemonxplock.config.ConfigManager

object LockManager {
    fun getLockID(): String = ConfigManager.CONFIG.id

    @JvmStatic
    fun isPokemonLocked(pokemon: Pokemon): Boolean {
        return pokemon.persistentData.getBoolean(getLockID())
    }

    @JvmStatic
    fun lockPokemon(pokemon: Pokemon) {
        pokemon.persistentData.putBoolean(getLockID(), true)
    }

    @JvmStatic
    fun unlockPokemon(pokemon: Pokemon) {
        pokemon.persistentData.remove(getLockID())
    }
}