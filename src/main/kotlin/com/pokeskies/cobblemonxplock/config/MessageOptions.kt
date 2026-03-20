package com.pokeskies.cobblemonxplock.config

import com.google.gson.annotations.JsonAdapter
import com.google.gson.annotations.SerializedName
import com.pokeskies.cobblemonxplock.utils.FlexibleListAdaptorFactory

class MessageOptions(
    @JsonAdapter(FlexibleListAdaptorFactory::class)
    @SerializedName("invalid_slot")
    val invalidSlot: List<String> = emptyList(),
    @JsonAdapter(FlexibleListAdaptorFactory::class)
    @SerializedName("empty_slot")
    val emptySlot: List<String> = emptyList(),
    @JsonAdapter(FlexibleListAdaptorFactory::class)
    @SerializedName("locked_xp")
    val lockedXP: List<String> = emptyList(),
    @JsonAdapter(FlexibleListAdaptorFactory::class)
    @SerializedName("unlocked_xp")
    val unlockedXP: List<String> = emptyList(),
) {
    override fun toString(): String {
        return "MessageOptions(invalidSlot=$invalidSlot, emptySlot=$emptySlot, lockedXP=$lockedXP, unlockedXP=$unlockedXP)"
    }
}