package com.pokeskies.cobblemonxplock.config

class CobblemonXPLockConfig(
    var debug: Boolean = false,
    val id: String = "XPLock",
    val messages: MessageOptions = MessageOptions(),
) {
    override fun toString(): String {
        return "CobblemonXPLockConfig(debug=$debug, id=$id, messages=$messages)"
    }
}
