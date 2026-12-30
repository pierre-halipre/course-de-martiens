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

class Bump(
    board: Board,
    context: Context,
) : Sprite(false, false) {
    init {
        add(R.raw.bump_0, 1, 8, board, context)
        add(R.raw.bump_1, 1, 5, board, context)
        add(R.raw.bump_2, 1, 4, board, context)
        add(R.raw.bump_3, 1, 4, board, context)
    }
}
