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

class Warp(
    scrolling: Scrolling,
    context: Context,
) : Sprite(true, false) {
    init {
        add(R.raw.warp_0, 1, 5, scrolling, context)
        add(R.raw.warp_1, 1, 3, scrolling, context)
        add(R.raw.warp_2, 1, 3, scrolling, context)
        add(R.raw.warp_3, 1, 4, scrolling, context)
    }

    fun reinit(character: Character) {
        super.reinit(1)
        Utility.sounds.setStopEventWarp(character)
    }

    fun start(
        counterThreshold: Int,
        character: Character,
    ) {
        super.reinit(counterThreshold)
        counter.start()

        Utility.sounds.setPlayEventWarp(character)
    }

    fun isStart(): Boolean = counter.isOn

    fun updateMaxCounter(newCounterMax: Int) {
        counter.updateMax(newCounterMax)
    }

    fun updateImageWithCharacter(character: Character) {
        updateImage()

        if (!isStart()) {
            Utility.sounds.setStopEventWarp(character)
        }
    }

    fun drawOnScrolling(
        character: Character,
        board: Board,
        scrolling: Scrolling,
    ) {
        val yCase: Int

        if (character.getYMax(board) > board.getYMax()) {
            yCase = scrolling.yCases - 1
        } else {
            yCase = 0
        }

        for (xCase in scrolling.toXCase(character.x)..scrolling.toXCase(character.getXMax(board))) {
            setCases(xCase, yCase, scrolling)
            drawOnZone(scrolling)
        }
    }
}
