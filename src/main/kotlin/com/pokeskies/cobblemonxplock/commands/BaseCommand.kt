package com.pokeskies.cobblemonxplock.commands

import com.cobblemon.mod.common.Cobblemon
import com.mojang.brigadier.CommandDispatcher
import com.mojang.brigadier.arguments.IntegerArgumentType
import com.mojang.brigadier.context.CommandContext
import com.mojang.brigadier.tree.LiteralCommandNode
import com.pokeskies.cobblemonxplock.CobblemonXPLock
import com.pokeskies.cobblemonxplock.api.LockManager
import com.pokeskies.cobblemonxplock.commands.subcommands.DebugCommand
import com.pokeskies.cobblemonxplock.commands.subcommands.ReloadCommand
import com.pokeskies.cobblemonxplock.config.ConfigManager
import com.pokeskies.cobblemonxplock.utils.TextUtils
import me.lucko.fabric.api.permissions.v0.Permissions
import net.kyori.adventure.text.Component
import net.kyori.adventure.text.format.NamedTextColor
import net.minecraft.commands.CommandSourceStack
import net.minecraft.commands.Commands

class BaseCommand {
    private val aliases = listOf("cobblemonxplock", "explock", "xplock")

    fun register(dispatcher: CommandDispatcher<CommandSourceStack>) {
        val rootCommands: List<LiteralCommandNode<CommandSourceStack>> = aliases.map {
            Commands.literal(it)
                .requires(Permissions.require("${CobblemonXPLock.MOD_ID}.command.base", 2))
                .then(Commands.argument("slot", IntegerArgumentType.integer(1, 6))
                    .executes(::execute)
                )
                .build()
        }

        val subCommands: List<LiteralCommandNode<CommandSourceStack>> = listOf(
            ReloadCommand().build(),
            DebugCommand().build(),
        )

        rootCommands.forEach { root ->
            subCommands.forEach { sub -> root.addChild(sub) }
            dispatcher.root.addChild(root)
        }
    }

    companion object {
        fun execute(ctx: CommandContext<CommandSourceStack>): Int {
            val player = ctx.source.player ?: run {
                ctx.source.sendMessage(Component.text(
                    "You must be a player to use this command!",
                    NamedTextColor.RED
                ))
                return 0
            }

            val slot = IntegerArgumentType.getInteger(ctx, "slot")

            if (slot !in 1..6) {
                ConfigManager.CONFIG.messages.invalidSlot.forEach {
                    ctx.source.sendMessage(
                        TextUtils.toComponent(it.replace("%slot%", slot.toString()))
                    )
                }
                return 0
            }

            val party = Cobblemon.storage.getParty(player)
            val pokemon = party.get(slot - 1) ?: run {
                ConfigManager.CONFIG.messages.emptySlot.forEach {
                    ctx.source.sendMessage(
                        TextUtils.toComponent(it.replace("%slot%", slot.toString()))
                    )
                }
                return 0
            }

            if (LockManager.isPokemonLocked(pokemon)) {
                LockManager.unlockPokemon(pokemon)
                ConfigManager.CONFIG.messages.unlockedXP.forEach {
                    ctx.source.sendMessage(
                        TextUtils.toComponent(it.replace("%slot%", slot.toString())
                            .replace("%pokemon%", pokemon.species.name))
                    )
                }
            } else {
                LockManager.lockPokemon(pokemon)
                ConfigManager.CONFIG.messages.lockedXP.forEach {
                    ctx.source.sendMessage(
                        TextUtils.toComponent(it.replace("%slot%", slot.toString())
                            .replace("%pokemon%", pokemon.species.name))
                    )
                }
            }

            return 1
        }
    }
}
