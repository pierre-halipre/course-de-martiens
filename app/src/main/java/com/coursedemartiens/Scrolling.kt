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
import android.graphics.Bitmap
import android.graphics.Color

class Scrolling(
    context: Context,
) : Zone(1, 1, 14, 18, 0, 6) {
    var v: Int = 0
    val vMin: Int = floor(float(hCase - 1) / 10)
    val vMax: Int = floor(float(hCase - 1) / 2)
    var yScrolling: Int = 0
    val images: Images = Images()
    val transparency: Bitmap = Utility.createBitmapEmpty(wCase * xCases, hCase * yCases)

    init {
        transparency.eraseColor(Color.argb(63, 0, 0, 0))

        images.add(R.raw.scrolling_0, 4, 6, this, context)
        images.add(R.raw.scrolling_1, 4, 6, this, context)
        images.add(R.raw.scrolling_2, 4, 6, this, context)
        images.add(R.raw.scrolling_3, 4, 6, this, context)
    }

    fun reinit() {
        v = 0
        yScrolling = 0
    }

    fun update() {
        yScrolling = (yScrolling + v) % (4 * hCase)
    }

    fun updateV() {
        v = vMin + floor((vMax - vMin) * Game.getSpeed())
    }

    fun draw() {
        for (xCase in 0..<xCases) {
            for (yCase in 0..yCases + 1) {
                val nSheet = yCase % 4
                val nSprite: Int

                if (xCase == 0) {
                    nSprite = 0
                } else if (xCase == xCases - 1) {
                    nSprite = 5
                } else {
                    nSprite = 1 + (xCase - 1) % 4
                }

                images.setImage(nSheet, nSprite)
                images.setCases(xCase, yCase, this)
                images.y += yScrolling
                images.drawOnZone(this)

                if (images.getYMax(this) > getYMax()) {
                    images.y -= h + 2 * hCase
                    images.drawOnZone(this)
                }
            }
        }
    }

    fun drawTransparency() {
        Utility.drawBitmap(transparency, x, y)
    }
}
