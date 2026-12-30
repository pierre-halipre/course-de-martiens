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

abstract class Character(
    scrolling: Scrolling,
    context: Context,
) : Sprite(true, true) {
    val maxCounterLow: Int = 2 * Clock.stepsReflex
    val maxCounterHigh: Int = Clock.stepsReflex
    var v: Int = 0
    var isBump: Boolean = false
    var maxCounterBump: Int = 0
    val warp: Warp = Warp(scrolling, context)

    open fun reinit(board: Board) {
        super.reinit(maxCounterLow)
        v = 0
        isBump = false
        warp.reinit(this)
    }

    open fun update(board: Board) {
        if (counter.isOn) {
            updateImage()
        }

        if (warp.isStart()) {
            warp.updateImageWithCharacter(this)
        }
    }

    fun getSteps(coordinate: Int): Int = ceil(float(abs(coordinate)) / v)

    fun getMaxCounter(): Int {
        val max = maxCounterHigh + ceil((maxCounterLow - maxCounterHigh) * (1 - Game.getSpeed()))

        return max
    }

    open fun updateMaxCounter() {
        counter.updateMax(getMaxCounter())
    }

    abstract fun drawOnBoardAndScrolling(
        board: Board,
        scrolling: Scrolling,
    )
}
