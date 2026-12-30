/*
 * Copyright 2024, 2026 Pierre Halipré
 *
 * This file is part of Course de Martiens.
 *
 * Course de Martiens is free software: you can redistribute it and/or modify it under the terms of
 * the GNU General Public License as published by the Free Software Foundation, either version 3 of
 * the License, or (at your option) any later version.
 *
 * Course de Martiens is distributed in the hope that it will be useful, but WITHOUT ANY WARRANTY;
 * without even the implied warranty of MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE. See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License along with Course de Martiens.
 * If not, see <https://www.gnu.org/licenses/>.
 */

package com.coursedemartiens

import android.content.Context

class Sound {
    val effects: MutableList<Effect> = mutableListOf()
    var isAudible: Boolean = false
    var isPlay: Boolean = false
    var isMute: Boolean = false
    var isPause: Boolean = false
    var hasPlayEvent: Boolean = false
    var hasStopEvent: Boolean = false
    var hasMuteEvent: Boolean = false
    var hasUnmuteEvent: Boolean = false
    var hasPauseEvent: Boolean = false
    var hasResumeEvent: Boolean = false

    fun add(
        soundId: Int,
        context: Context,
    ) {
        effects.add(Effect(soundId, context))
    }

    fun reinit() {
        isAudible = false
        isPlay = false
        isMute = false
        isPause = false
        hasPlayEvent = false
        hasStopEvent = false
        hasMuteEvent = false
        hasUnmuteEvent = false
        hasPauseEvent = false
        hasResumeEvent = false

        for (i in 0..<effects.size) {
            val effect = effects[i]
            effect.setVolume(false)
            effect.reinit()
        }
    }

    fun free() {
        for (i in 0..<effects.size) {
            effects[i].free()
        }
    }

    fun setVolume() {
        if (hasStopEvent) {
            hasStopEvent = false
            isPlay = false
        }

        if (hasPlayEvent) {
            hasPlayEvent = false
            isPlay = true
        }

        if (hasUnmuteEvent) {
            hasUnmuteEvent = false
            isMute = false
        }

        if (hasMuteEvent) {
            hasMuteEvent = false
            isMute = true
        }

        if (hasResumeEvent) {
            hasResumeEvent = false
            isPause = false
        }

        if (hasPauseEvent) {
            hasPauseEvent = false
            isPause = true
        }

        if (!isAudible && isPlay && !isMute && !isPause) {
            isAudible = true

            for (i in 0..<effects.size) {
                effects[i].setVolume(isAudible)
            }
        } else if (isAudible && (!isPlay || isMute || isPause)) {
            isAudible = false

            for (i in 0..<effects.size) {
                effects[i].setVolume(isAudible)
            }
        }
    }

    fun update() {
        for (i in 0..<effects.size) {
            val isModeCurrent = i == Clock.mode
            effects[i].update(isModeCurrent)
        }
    }

    fun canPlay(): Boolean = (isPlay && !hasStopEvent) || hasPlayEvent

    fun setPlayEvent() {
        hasPlayEvent = true
    }

    fun setStopEvent() {
        hasStopEvent = true
    }

    fun setMuteEvent() {
        hasMuteEvent = true
    }

    fun setUnmuteEvent() {
        hasUnmuteEvent = true
    }

    fun setPauseEvent() {
        hasPauseEvent = true
    }

    fun setResumeEvent() {
        hasResumeEvent = true
    }
}

class Effect(
    idResource: Int,
    context: Context,
) {
    var listenable: Int = 0
    var id: Int = 0
    var volumeCurrent: Float = 0F

    init {
        listenable = Utility.soundPool.load(context, idResource, 1)
    }

    fun reinit() {
        if (id == 0) {
            id = Utility.soundPool.play(listenable, 0F, 0F, 1, -1, 1F)
        }
    }

    fun free() {
        if (id != 0) {
            Utility.soundPool.stop(id)
            id = 0
        }
    }

    fun setVolume(isAudible: Boolean) {
        val factorVolume: Int

        if (isAudible) {
            factorVolume = 1
        } else {
            factorVolume = 0
        }

        volumeCurrent = float(factorVolume)
    }

    fun update(isModeCurrent: Boolean) {
        if (id != 0) {
            val volume: Float

            if (isModeCurrent) {
                volume = volumeCurrent
            } else {
                volume = float(0)
            }

            Utility.soundPool.setVolume(id, volume, volume)
        }
    }
}

class Sounds(
    context: Context,
) {
    val cutscene: Sound = Sound()
    val bump: Sound = Sound()
    val move: Sound = Sound()
    val warp: Sound = Sound()
    val vacuum: Sound = Sound()
    var hasWarpPlayer: Boolean = false
    var hasWarpEnemy: Boolean = false
    var hasWarpObstacle: Boolean = false
    var hasPauseEvent: Boolean = false
    var hasResumeEvent: Boolean = false

    init {
        cutscene.add(R.raw.sound_cutscene_0, context)
        bump.add(R.raw.sound_bump_0, context)
        move.add(R.raw.sound_move_0, context)
        warp.add(R.raw.sound_warp_0, context)
        vacuum.add(R.raw.sound_vacuum_0, context)

        cutscene.add(R.raw.sound_cutscene_1, context)
        bump.add(R.raw.sound_bump_1, context)
        move.add(R.raw.sound_move_1, context)
        warp.add(R.raw.sound_warp_1, context)
        vacuum.add(R.raw.sound_vacuum_1, context)

        cutscene.add(R.raw.sound_cutscene_2, context)
        bump.add(R.raw.sound_bump_2, context)
        move.add(R.raw.sound_move_2, context)
        warp.add(R.raw.sound_warp_2, context)
        vacuum.add(R.raw.sound_vacuum_2, context)

        cutscene.add(R.raw.sound_cutscene_3, context)
        bump.add(R.raw.sound_bump_3, context)
        move.add(R.raw.sound_move_3, context)
        warp.add(R.raw.sound_warp_3, context)
        vacuum.add(R.raw.sound_vacuum_3, context)
    }

    fun reinit() {
        cutscene.reinit()
        bump.reinit()
        move.reinit()
        warp.reinit()
        vacuum.reinit()
        hasWarpPlayer = false
        hasWarpEnemy = false
        hasWarpObstacle = false
        hasPauseEvent = false
        hasResumeEvent = false
    }

    fun free() {
        cutscene.free()
        bump.free()
        move.free()
        warp.free()
        vacuum.free()
    }

    fun update() {
        if (hasResumeEvent) {
            hasResumeEvent = false
            cutscene.setResumeEvent()
            bump.setResumeEvent()
            move.setResumeEvent()
            warp.setResumeEvent()
            vacuum.setResumeEvent()
        }

        if (hasPauseEvent) {
            hasPauseEvent = false
            cutscene.setPauseEvent()
            bump.setPauseEvent()
            move.setPauseEvent()
            warp.setPauseEvent()
            vacuum.setPauseEvent()
        }

        checkStopEventCutscene()
        checkPlayEventCutscene()
        checkStopEventBump()
        checkPlayEventBump()
        checkStopEventMove()
        checkPlayEventMove()
        checkStopEventWarp()
        checkPlayEventWarp()
        checkStopEventVacuum()
        checkPlayEventVacuum()

        cutscene.setVolume()
        bump.setVolume()
        move.setVolume()
        warp.setVolume()
        vacuum.setVolume()

        cutscene.update()
        bump.update()
        move.update()
        warp.update()
        vacuum.update()
    }

    fun setPlayEventCutscene() {
        cutscene.setPlayEvent()
    }

    fun checkPlayEventCutscene() {
        if (cutscene.hasPlayEvent) {
            bump.setMuteEvent()
            move.setMuteEvent()
            warp.setMuteEvent()
            vacuum.setMuteEvent()
        }
    }

    fun setStopEventCutscene() {
        cutscene.setStopEvent()
    }

    fun checkStopEventCutscene() {
        if (cutscene.hasStopEvent) {
            bump.setUnmuteEvent()

            if (!bump.canPlay()) {
                move.setUnmuteEvent()

                if (!move.canPlay()) {
                    warp.setUnmuteEvent()

                    if (!warp.canPlay()) {
                        vacuum.setUnmuteEvent()
                    }
                }
            }
        }
    }

    fun setPlayEventBump() {
        bump.setPlayEvent()
    }

    fun checkPlayEventBump() {
        if (bump.hasPlayEvent) {
            if (cutscene.canPlay()) {
                bump.setMuteEvent()
            }

            move.setMuteEvent()
            warp.setMuteEvent()
            vacuum.setMuteEvent()
        }
    }

    fun setStopEventBump() {
        bump.setStopEvent()
    }

    fun checkStopEventBump() {
        if (bump.hasStopEvent) {
            if (!cutscene.canPlay()) {
                move.setUnmuteEvent()

                if (!move.canPlay()) {
                    warp.setUnmuteEvent()

                    if (!warp.canPlay()) {
                        vacuum.setUnmuteEvent()
                    }
                }
            }
        }
    }

    fun setPlayEventMove() {
        move.setPlayEvent()
    }

    fun checkPlayEventMove() {
        if (move.hasPlayEvent) {
            if (cutscene.canPlay() || bump.canPlay()) {
                move.setMuteEvent()
            }

            warp.setMuteEvent()
            vacuum.setMuteEvent()
        }
    }

    fun setStopEventMove() {
        move.setStopEvent()
    }

    fun checkStopEventMove() {
        if (move.hasStopEvent) {
            if (!cutscene.canPlay() && !bump.canPlay()) {
                warp.setUnmuteEvent()

                if (!warp.canPlay()) {
                    vacuum.setUnmuteEvent()
                }
            }
        }
    }

    fun setPlayEventWarp(character: Character) {
        if (!hasWarpPlayer && !hasWarpEnemy && !hasWarpObstacle) {
            warp.setPlayEvent()
        }

        if (character is Player) {
            hasWarpPlayer = true
        } else if (character is Enemy) {
            hasWarpEnemy = true
        } else {
            hasWarpObstacle = true
        }
    }

    fun checkPlayEventWarp() {
        if (warp.hasPlayEvent) {
            if (cutscene.canPlay() || bump.canPlay() || move.canPlay()) {
                warp.setMuteEvent()
            }

            vacuum.setMuteEvent()
        }
    }

    fun setStopEventWarp(character: Character) {
        if (character is Player) {
            hasWarpPlayer = false
        } else if (character is Enemy) {
            hasWarpEnemy = false
        } else {
            hasWarpObstacle = false
        }

        if (!hasWarpPlayer && !hasWarpEnemy && !hasWarpObstacle) {
            warp.setStopEvent()
        }
    }

    fun checkStopEventWarp() {
        if (warp.hasStopEvent) {
            if (!cutscene.canPlay() && !bump.canPlay() && !move.canPlay()) {
                vacuum.setUnmuteEvent()
            }
        }
    }

    fun setPlayEventVacuum() {
        vacuum.setPlayEvent()
    }

    fun checkPlayEventVacuum() {
        if (vacuum.hasPlayEvent) {
            if (cutscene.canPlay() || bump.canPlay() || move.canPlay() || warp.canPlay()) {
                vacuum.setMuteEvent()
            }
        }
    }

    fun setStopEventVacuum() {
        vacuum.setStopEvent()
    }

    fun checkStopEventVacuum() {
        if (vacuum.hasStopEvent) {
            vacuum.setStopEvent()
        }
    }

    fun setPauseEvent() {
        hasPauseEvent = true
    }

    fun setResumeEvent() {
        hasResumeEvent = true
    }
}
