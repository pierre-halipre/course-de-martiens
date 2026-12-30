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

abstract class Zone(
    nCellsForWCase: Int,
    nCellsForHCase: Int,
    nCasesForXCases: Int,
    nCasesForYCases: Int,
    nCellsForX: Int,
    nCellsForY: Int,
) {
    val wCase: Int = Utility.toSize(nCellsForWCase)
    val hCase: Int = Utility.toSize(nCellsForHCase)
    val xCases: Int = nCasesForXCases
    val yCases: Int = nCasesForYCases
    val x: Int = Utility.toX(nCellsForX)
    val y: Int = Utility.toY(nCellsForY)
    val w: Int = wCase * xCases
    val h: Int = hCase * yCases

    fun toXCase(xInit: Int): Int = floor(float(xInit - x) / wCase)

    fun toCaseY(yInit: Int): Int = floor(float(yInit - y) / hCase)

    fun getYMax(): Int = y + h - 1

    fun isInside(
        xInit: Int,
        yInit: Int,
    ): Boolean = xInit >= x && xInit < x + w && yInit >= y && yInit < y + h
}
