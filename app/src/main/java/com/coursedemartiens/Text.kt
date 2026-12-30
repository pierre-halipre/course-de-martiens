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

class Text(
    context: Context,
) : Zone(12, 2, 1, 6, 1, 7) {
    val images: Images = Images()
    val number: Number = Number(context)

    init {
        images.add(R.raw.text_0, 1, 8, this, context)
        images.add(R.raw.text_1, 1, 8, this, context)
        images.add(R.raw.text_2, 1, 8, this, context)
        images.add(R.raw.text_3, 1, 8, this, context)
    }

    fun drawMenu() {
        images.setImage(0, 0)
        images.setCases(0, 2, this)
        images.drawOnZone(this)

        images.setImage(0, 1)
        images.setCases(0, 3, this)
        images.drawOnZone(this)
    }

    fun drawPause() {
        images.setImage(0, 2)
        images.setCases(0, 0, this)
        images.drawOnZone(this)

        images.setImage(0, 3)
        images.setCases(0, 1, this)
        images.drawOnZone(this)

        images.setImage(0, 7)
        images.setCases(0, 4, this)
        images.drawOnZone(this)

        number.drawTime(5)
    }

    fun drawEnd() {
        images.setImage(0, 4)
        images.setCases(0, 0, this)
        images.drawOnZone(this)

        images.setImage(0, 5)
        images.setCases(0, 1, this)
        images.drawOnZone(this)

        images.setImage(0, 6)
        images.setCases(0, 4, this)
        images.drawOnZone(this)

        number.drawScore(5)
    }
}
