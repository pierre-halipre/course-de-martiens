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

class Obstacle(
    enemy: Enemy,
    board: Board,
    scrolling: Scrolling,
    context: Context,
) : Opponent(scrolling, context) {
    init {
        val ratio = float(0.9)
        vMin = floor(enemy.vMin * ratio)
        vMax = floor(enemy.vMax * ratio)

        add(R.raw.obstacle_0, 6, 8, board, context)
        add(R.raw.obstacle_1, 6, 4, board, context)
        add(R.raw.obstacle_2, 6, 4, board, context)
        add(R.raw.obstacle_3, 6, 4, board, context)
    }
}
