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

open class Images {
    var images: MutableList<MutableList<MutableList<Bitmap>>> = mutableListOf()
    var nSheet: Int = 0
    var nSprite: Int = 0
    var x: Int = 0
    var y: Int = 0

    open fun reinit() {
        nSheet = 0
        nSprite = 0
        x = 0
        y = 0
    }

    fun add(
        idSpriteSheet: Int,
        nSheets: Int,
        nSprites: Int,
        zone: Zone,
        context: Context,
    ) {
        images.add(mutableListOf())

        val spriteSheet = Utility.loadBitmap(idSpriteSheet, context)
        val wSprite = spriteSheet.width / nSprites
        val hSprite = spriteSheet.height / nSheets

        for (nSheet in 0..<nSheets) {
            val sprites: MutableList<Bitmap> = mutableListOf()

            for (nSprite in 0..<nSprites) {
                val iSprite = nSprite * wSprite
                val jSprite = nSheet * hSprite
                var sprite = Bitmap.createBitmap(spriteSheet, iSprite, jSprite, wSprite, hSprite)
                sprite = Utility.scaleBitmap(sprite, zone.wCase, zone.hCase)
                sprites.add(sprite)
            }

            images[images.size - 1].add(sprites)
        }
    }

    fun setImage(
        nSheetInit: Int,
        nSpriteInit: Int,
    ) {
        nSheet = nSheetInit
        nSprite = nSpriteInit
    }

    fun getBitmap(): Bitmap = images[Clock.mode][getSheet()][getSprite()]

    open fun getSheet(): Int = nSheet

    open fun getSprite(): Int = nSprite

    fun getXMax(zone: Zone): Int = x + zone.wCase - 1

    fun getYMax(zone: Zone): Int = y + zone.hCase - 1

    fun getXCase(zone: Zone): Int = (x - zone.x) / zone.wCase

    fun setXCase(
        xCase: Int,
        zone: Zone,
    ) {
        x = zone.x + xCase * zone.wCase
    }

    fun setYCase(
        yCase: Int,
        zone: Zone,
    ) {
        y = zone.y + yCase * zone.hCase
    }

    fun setCases(
        xCase: Int,
        yCase: Int,
        zone: Zone,
    ) {
        setXCase(xCase, zone)
        setYCase(yCase, zone)
    }

    open fun draw() {
        Utility.drawBitmap(getBitmap(), x, y)
    }

    fun drawOnZone(zone: Zone) {
        if (y < zone.y && getYMax(zone) >= zone.y) {
            val yImage = zone.hCase - 1 - (getYMax(zone) - zone.y)
            val hImage = getYMax(zone) - zone.y + 1
            val bitmap = Utility.extractBitmap(getBitmap(), 0, yImage, zone.wCase, hImage)
            Utility.drawBitmap(bitmap, x, zone.y)
        } else if (getYMax(zone) > zone.getYMax() && y <= zone.getYMax()) {
            val yImage = 0
            val hImage = zone.hCase - (getYMax(zone) - zone.getYMax())
            val bitmap = Utility.extractBitmap(getBitmap(), 0, yImage, zone.wCase, hImage)
            Utility.drawBitmap(bitmap, x, y)
        } else if (getYMax(zone) >= zone.y && y <= zone.getYMax()) {
            draw()
        }
    }
}
