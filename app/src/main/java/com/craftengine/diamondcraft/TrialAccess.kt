package com.craftengine.diamondcraft

import android.content.Context
import android.os.SystemClock

internal class TrialAccess(context: Context) {
    private val prefs = context.getSharedPreferences("diamondcraft_trial_v1", Context.MODE_PRIVATE)
    private var state = if (prefs.contains("remaining")) {
        TrialClock(prefs.getLong("remaining", 0L).coerceIn(0L, DURATION),
            prefs.getLong("wall", 0L), prefs.getLong("elapsed", 0L))
    } else TrialClock(DURATION, System.currentTimeMillis(), SystemClock.elapsedRealtime())
    private var lastSaved = -1L

    init { remainingMillis(true) }

    @Synchronized
    fun remainingMillis(forceSave: Boolean = false): Long {
        state = state.advance(System.currentTimeMillis(), SystemClock.elapsedRealtime())
        if (forceSave || lastSaved < 0 || lastSaved - state.remaining >= 30_000L ||
            (state.remaining == 0L && lastSaved != 0L)) {
            prefs.edit().putLong("remaining", state.remaining).putLong("wall", state.wall)
                .putLong("elapsed", state.elapsed).commit()
            lastSaved = state.remaining
        }
        return state.remaining
    }

    companion object { const val DURATION = 72L * 60 * 60 * 1000 }
}

internal data class TrialClock(val remaining: Long, val wall: Long, val elapsed: Long) {
    fun advance(nowWall: Long, nowElapsed: Long): TrialClock {
        val wallDelta = (nowWall - wall).coerceAtLeast(0L)
        val elapsedDelta = if (nowElapsed >= elapsed) nowElapsed - elapsed else 0L
        return TrialClock((remaining - maxOf(wallDelta, elapsedDelta)).coerceAtLeast(0L),
            maxOf(wall, nowWall), nowElapsed)
    }
}
