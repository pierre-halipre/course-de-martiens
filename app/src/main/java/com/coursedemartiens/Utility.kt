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
import android.graphics.BitmapFactory
import android.graphics.Canvas
import android.graphics.Paint
import android.media.SoundPool
import android.view.SurfaceHolder
import androidx.core.graphics.scale
import kotlin.system.exitProcess

class Utility {
    companion object {
        var sizeCell: Int = 0
        var x: Int = 0
        var y: Int = 0

        var ratioMin: Float = float(0)

        lateinit var canvas: Canvas
        val options: BitmapFactory.Options = createOptions()
        val paint: Paint = createPaint()

        lateinit var sounds: Sounds
        var nSounds: Int = 0
        val soundPool: SoundPool = createSoundPool()

        fun createOptions(): BitmapFactory.Options {
            val options = BitmapFactory.Options()
            options.inScaled = false

            return options
        }

        fun createPaint(): Paint {
            val paint = Paint()
            paint.isAntiAlias = false
            paint.isDither = false
            paint.isFilterBitmap = false

            return paint
        }

        fun createSoundPool(): SoundPool {
            val builder = SoundPool.Builder()
            builder.setMaxStreams(5 * Clock.nModes)
            val soundPool = builder.build()
            soundPool.setOnLoadCompleteListener { _, _, _ -> nSounds += 1 }

            return soundPool
        }

        fun initGeometry(
            w: Int,
            h: Int,
        ) {
            val wCell = w / 14
            val hCell = h / 24

            if (wCell < hCell) {
                sizeCell = wCell
            } else {
                sizeCell = hCell
            }

            x = (w - 14 * sizeCell) / 2
            y = (h - 24 * sizeCell) / 2
        }

        fun initRatioMin() {
            var valueMin = Int.MAX_VALUE

            while (float(valueMin) / Int.MAX_VALUE >= float(1)) {
                valueMin--
            }

            ratioMin = float(valueMin) / Int.MAX_VALUE
        }

        fun initSounds(context: Context) {
            sounds = Sounds(context)

            while (true) {
                if (nSounds == 5 * Clock.nModes) {
                    break
                }
            }
        }

        fun toSize(nCells: Int): Int = nCells * sizeCell

        fun toX(nCells: Int): Int = x + toSize(nCells)

        fun toY(nCells: Int): Int = y + toSize(nCells)

        fun startDraw(holder: SurfaceHolder) {
            canvas = holder.lockHardwareCanvas()
            canvas.drawRGB(0, 0, 0)
        }

        fun endDraw(holder: SurfaceHolder) {
            holder.unlockCanvasAndPost(canvas)
        }

        fun drawBitmap(
            bitmap: Bitmap,
            x: Int,
            y: Int,
        ) {
            canvas.drawBitmap(bitmap, float(x), float(y), paint)
        }

        fun loadBitmap(
            idResource: Int,
            context: Context,
        ): Bitmap {
            val bitmap = BitmapFactory.decodeResource(context.resources, idResource, options)
            bitmap.density = Bitmap.DENSITY_NONE

            return bitmap
        }

        fun scaleBitmap(
            bitmap: Bitmap,
            w: Int,
            h: Int,
        ): Bitmap = bitmap.scale(w, h, false)

        fun createBitmap(
            idResource: Int,
            w: Int,
            h: Int,
            context: Context,
        ): Bitmap = scaleBitmap(loadBitmap(idResource, context), w, h)

        fun createBitmapEmpty(
            w: Int,
            h: Int,
        ): Bitmap = Bitmap.createBitmap(w, h, Bitmap.Config.ARGB_4444)

        fun extractBitmap(
            bitmap: Bitmap,
            x: Int,
            y: Int,
            w: Int,
            h: Int,
        ): Bitmap = Bitmap.createBitmap(bitmap, x, y, w, h)

        fun endSounds() {
            sounds.free()
        }
    }
}

class Clock {
    companion object {
        var isOn: Boolean = false
        val timeFrame: Int = ceil(1000F / 60)
        val timeReflex: Int = 1000
        val stepsReflex: Int = ceil(float(timeReflex) / timeFrame)
        var timePrevious: Long = 0
        var ticks: Int = 0
        val ticksMax: Int = ceil(float(600000) / timeFrame)
        val nModes: Int = 4
        var mode: Int = 0
        var timeSwitch1Mode: Long = long(0)
        var timeSwitch2Mode: Long = long(0)

        fun notify(): Boolean {
            val result: Boolean
            val currentTime = System.currentTimeMillis()

            if (currentTime - timePrevious >= timeFrame) {
                result = true
                timePrevious = currentTime
            } else {
                result = false
            }

            return result
        }

        fun updateTicks() {
            if (ticks < ticksMax) {
                ticks++
            }
        }

        fun resetTicks() {
            ticks = 0
        }

        fun resetTimePrevious() {
            timePrevious = System.currentTimeMillis()
        }

        fun checkSwitchMode() {
            val time: Long = System.currentTimeMillis()

            if (
                timeSwitch1Mode == long(0) ||
                (timeSwitch2Mode == long(0) && time - timeSwitch1Mode > timeReflex) ||
                (timeSwitch2Mode != long(0) && time - timeSwitch2Mode > timeReflex)
            ) {
                timeSwitch1Mode = time
                timeSwitch2Mode = long(0)
            } else if (timeSwitch2Mode == long(0)) {
                timeSwitch2Mode = time
            } else {
                timeSwitch1Mode = long(0)
                timeSwitch2Mode = long(0)

                mode = (mode + 1) % nModes
            }
        }
    }
}

class Game {
    companion object {
        val countMaxReset: Int = 25
        var countReset: Int = 0
        val scoreMax: Int = 9999
        val countMaxOut: Int = ceil(float(scoreMax) / (1000 / countMaxReset)) + 2
        var countOut: Int = 0
        var countBump: Int = 0
        var countSpeed: Int = 0

        var nSheet: Int = 0
        var isExtra: Boolean = false

        fun reinit() {
            countReset = 0
            countOut = 0
            countBump = 0
            countSpeed = 0
            nSheet = 0
            isExtra = false
        }

        fun isCountMaxReset(): Boolean = countReset >= countMaxReset

        fun updateCountReset() {
            if (countOut < countMaxOut) {
                countReset++
            }
        }

        fun getScore(): Int = (1000 / countMaxReset) * (countOut - countBump)

        fun isCountMaxOut(): Boolean = countOut >= countMaxReset

        fun updateCountOut() {
            if (countOut < countMaxOut) {
                countOut++
            }
        }

        fun updateCountBump() {
            countBump++
        }

        fun updateCountSpeed() {
            if (countSpeed < countMaxReset - 2) {
                countSpeed++
            }
        }

        fun getSpeed(): Float = float(countSpeed) / (countMaxReset - 2)

        fun updateNSheet(opponent: Opponent) {
            opponent.nSheet = 2 * nSheet
            nSheet = (nSheet + 1) % 3
        }
    }
}

fun int(number: Float): Int = number.toInt()

fun long(number: Int): Long = number.toLong()

fun float(number: Int): Float = number.toFloat()

fun float(number: Double): Float = number.toFloat()

fun floor(number: Float): Int = kotlin.math.floor(number).toInt()

fun ceil(number: Float): Int = kotlin.math.ceil(number).toInt()

fun round(number: Float): Int = kotlin.math.round(number).toInt()

fun abs(number: Int): Int = kotlin.math.abs(number)

fun sign(number: Int): Int = kotlin.math.sign(number.toDouble()).toInt()

fun exit() {
    exitProcess(0)
}
