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

class Background(
    context: Context,
) : Zone(1, 1, 14, 6, 0, 0) {
    val images: Images = Images()

    init {
        images.add(R.raw.background_0, 6, 3, this, context)
        images.add(R.raw.background_1, 6, 3, this, context)
        images.add(R.raw.background_2, 6, 3, this, context)
        images.add(R.raw.background_3, 6, 3, this, context)
    }

    fun draw() {
        for (xCase in 0..<xCases) {
            for (yCase in 0..<yCases) {
                val nSheet: Int

                if (yCase == 0) {
                    nSheet = 0
                } else if (yCase == 1) {
                    if (xCase in 1..<xCases - 1) {
                        nSheet = 3
                    } else {
                        nSheet = 1
                    }
                } else if (yCase == yCases - 2) {
                    if (xCase in 1..<xCases - 1) {
                        nSheet = 5
                    } else {
                        nSheet = 1
                    }
                } else if (yCase == yCases - 1) {
                    nSheet = 2
                } else if (xCase in 1..<xCases - 1) {
                    nSheet = 4
                } else {
                    nSheet = 1
                }

                val nSprite: Int

                if (nSheet < 3) {
                    if (xCase == 0) {
                        nSprite = 0
                    } else if (xCase == xCases - 1) {
                        nSprite = 2
                    } else {
                        nSprite = 1
                    }
                } else if (xCase == 1 || xCase == xCases / 2) {
                    nSprite = 0
                } else if (xCase == xCases - 2 || xCase == xCases / 2 - 1) {
                    nSprite = 2
                } else {
                    nSprite = 1
                }

                images.setImage(nSheet, nSprite)
                images.setCases(xCase, yCase, this)
                images.draw()
            }
        }
    }
}
