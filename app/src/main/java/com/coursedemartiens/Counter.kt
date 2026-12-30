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

class Counter {
    var value: Int = 0
    var max: Int = 1
    var isOn: Boolean = false

    fun reinit(maxInit: Int) {
        value = 0
        max = maxInit
        isOn = false
    }

    fun start() {
        value = 0
        isOn = true
    }

    fun update() {
        if (isOn) {
            value++

            if (value == max) {
                isOn = false
            }
        }
    }

    fun updateMax(maxInit: Int) {
        value = round(value * float(maxInit) / max)

        if (value >= maxInit) {
            value = maxInit - 1
        }

        max = maxInit
    }

    fun getRatio(): Float {
        var ratio = float(value) / max

        if (ratio >= float(1)) {
            ratio = Utility.ratioMin
        }

        return ratio
    }
}
