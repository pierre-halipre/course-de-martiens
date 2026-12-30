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

abstract class Sprite(
    loopInit: Boolean,
    endlessInit: Boolean,
) : Images() {
    var loop: Boolean = loopInit
    var endless: Boolean = endlessInit
    val counter: Counter = Counter()
    var ratioCounter: Float = float(0)

    fun reinit(counterThreshold: Int) {
        super.reinit()
        counter.reinit(counterThreshold)

        if (endless) {
            counter.start()
        }

        ratioCounter = float(0)
    }

    override fun getSprite(): Int {
        val nSprite: Int
        val sheet = images[Clock.mode][nSheet]

        if (sheet.size > 1) {
            val imagesNumber = sheet.size

            if (loop) {
                val imagesIndices = imagesNumber - 1
                val spritesNumber = imagesIndices * 2
                val spriteIndice = floor(ratioCounter * spritesNumber)

                if (spriteIndice < imagesNumber) {
                    nSprite = spriteIndice
                } else {
                    nSprite = imagesIndices - spriteIndice % imagesIndices
                }
            } else {
                nSprite = floor(ratioCounter * imagesNumber)
            }
        } else {
            nSprite = 0
        }

        return nSprite
    }

    fun updateImage() {
        ratioCounter = counter.getRatio()
        counter.update()

        if (endless && !counter.isOn) {
            counter.start()
        }
    }
}
