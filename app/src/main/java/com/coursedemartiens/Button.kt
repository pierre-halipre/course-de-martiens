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

class Button(
    context: Context,
) : Zone(6, 4, 2, 1, 1, 1) {
    val images: Images = Images()
    var play: Boolean = false
    var menu: Boolean = true
    var over: Boolean = true
    var quit: Boolean = false

    init {
        images.add(R.raw.button_0, 1, 5, this, context)
        images.add(R.raw.button_1, 1, 5, this, context)
        images.add(R.raw.button_2, 1, 5, this, context)
        images.add(R.raw.button_3, 1, 5, this, context)
    }

    fun checkPlay(
        xCase: Int,
        yCase: Int,
    ) {
        if (xCase == 0 && yCase == 0) {
            play = !play
        }
    }

    fun checkQuit(
        xCase: Int,
        yCase: Int,
    ) {
        if (xCase == 1 && yCase == 0) {
            if (!menu) {
                menu = true
            } else {
                quit = true
            }
        }
    }

    fun willQuit(
        xEvent: Int,
        yEvent: Int,
    ): Boolean = menu && toXCase(xEvent) == 1 && toCaseY(yEvent) == 0

    fun draw() {
        val nSheet = 0
        var nSprite: Int

        if (!menu && !over) {
            if (play) {
                nSprite = 1
            } else {
                nSprite = 2
            }
        } else {
            nSprite = 0
        }

        images.setImage(nSheet, nSprite)
        images.setCases(0, 0, this)
        images.draw()

        if (!menu) {
            nSprite = 3
        } else {
            nSprite = 4
        }

        images.setImage(nSheet, nSprite)
        images.setCases(1, 0, this)
        images.draw()
    }
}
