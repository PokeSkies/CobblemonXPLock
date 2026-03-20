package com.pokeskies.cobblemonxplock.utils

import com.pokeskies.cobblemonxplock.CobblemonXPLock
import net.minecraft.network.chat.Component

object TextUtils {
    fun toNative(text: String): Component {
        return CobblemonXPLock.INSTANCE.adventure.toNative(CobblemonXPLock.MINI_MESSAGE.deserialize(text))
    }

    fun toComponent(text: String): net.kyori.adventure.text.Component {
        return CobblemonXPLock.MINI_MESSAGE.deserialize(text)
    }
}
