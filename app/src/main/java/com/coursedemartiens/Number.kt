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

class Number(
    context: Context,
) : Zone(1, 2, 12, 6, 1, 7) {
    var images: Images = Images()

    init {
        images.add(R.raw.number_0, 1, 12, this, context)
        images.add(R.raw.number_1, 1, 12, this, context)
        images.add(R.raw.number_2, 1, 12, this, context)
        images.add(R.raw.number_3, 1, 12, this, context)
    }

    fun drawScore(yCase: Int) {
        val nSheet = 0
        val stringScore = getStringScore()

        for (xCase in 0..3) {
            val nSprite = stringScore[xCase].digitToInt()

            images.setImage(nSheet, nSprite)
            images.setCases(xCase, yCase, this)
            images.x += floor(float(wCase * 8) / 2)
            images.drawOnZone(this)
        }
    }

    fun drawTime(yCase: Int) {
        val nSheet = 0
        val stringTime = getStringTime()

        for (xCase in 0..6) {
            val nSprite: Int

            if (xCase == 1) {
                nSprite = 10
            } else if (xCase == 4) {
                nSprite = 11
            } else {
                nSprite = stringTime[xCase].digitToInt()
            }

            images.setImage(nSheet, nSprite)
            images.setCases(xCase, yCase, this)
            images.x += wCase * 5 / 2
            images.drawOnZone(this)
        }
    }

    fun getStringScore(): String {
        val score: Int

        if (Game.getScore() > Game.scoreMax) {
            score = Game.scoreMax
        } else {
            score = Game.getScore()
        }

        return "%04d".format(score)
    }

    fun getStringTime(): String {
        val stringMinutes: String
        val stringSeconds: String
        val stringCentiseconds: String

        if (Clock.ticks == Clock.ticksMax) {
            stringMinutes = "9"
            stringSeconds = "59"
            stringCentiseconds = "99"
        } else {
            val time = Clock.ticks * Clock.timeFrame
            stringMinutes = "%1d".format(time / 60000)
            stringSeconds = "%02d".format((time % 60000) / 1000)
            stringCentiseconds = "%02d".format((time % 1000) / 10)
        }

        return "$stringMinutes'$stringSeconds\"$stringCentiseconds"
    }
}
