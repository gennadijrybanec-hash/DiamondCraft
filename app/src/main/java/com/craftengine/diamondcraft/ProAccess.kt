package com.craftengine.diamondcraft

/** Single entitlement decision used by the screen and all file callbacks. */
internal object ProAccess {
    fun allowed(playPurchaseConfirmed: Boolean, trialRemainingMs: Long): Boolean =
        playPurchaseConfirmed || trialRemainingMs > 0

    const val MAX_WIDTH = 200
    const val MAX_COLORS = 120
}
