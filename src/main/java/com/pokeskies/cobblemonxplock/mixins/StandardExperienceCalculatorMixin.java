package com.pokeskies.cobblemonxplock.mixins;

import com.cobblemon.mod.common.api.pokemon.experience.StandardExperienceCalculator;
import com.cobblemon.mod.common.battles.pokemon.BattlePokemon;
import com.pokeskies.cobblemonxplock.api.LockManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(StandardExperienceCalculator.class)
public class StandardExperienceCalculatorMixin {
    @ModifyVariable(method = "calculate", at = @At("STORE"), name = "term4", remap = false)
    private double injectedExpGainLock(double term4, BattlePokemon battlePokemon) {
        return (!LockManager.isPokemonLocked(battlePokemon.getOriginalPokemon())) ? term4 : 0.0;
    }
}
