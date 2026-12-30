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

import android.app.Activity
import android.content.Context
import android.view.MotionEvent
import android.view.SurfaceView

class Screen(
    context: Context,
) : SurfaceView(context),
    Runnable {
    val thread: Thread = Thread(this)
    var needReinit: Boolean = false
    var hasEvent: Boolean = false
    var xEvent: Int = 0
    var yEvent: Int = 0
    var isReady: Boolean = false
    var hasFocus: Boolean = true

    lateinit var background: Background
    lateinit var button: Button
    lateinit var scrolling: Scrolling
    lateinit var board: Board
    lateinit var text: Text
    lateinit var scene: Scene
    lateinit var player: Player
    lateinit var enemy: Enemy
    lateinit var obstacle: Obstacle
    lateinit var opponents: List<Opponent>

    init {
        start()
    }

    fun start() {
        try {
            thread.start()
        } catch (_: IllegalThreadStateException) {
            exit()
        }
    }

    fun stop() {
        try {
            thread.join()
        } catch (_: InterruptedException) {
            exit()
        }
    }

    fun reinit() {
        scene.updateCountDemo(board)
        scene.startIntro(player, scrolling)

        Clock.resetTicks()
        Clock.resetTimePrevious()
        Utility.sounds.reinit()
        Game.reinit()

        scrolling.reinit()
        player.reinit(board)
        enemy.reinit(board)
        obstacle.reinit(board)
    }

    override fun run() {
        showLoading()
        Utility.initRatioMin()
        Utility.initSounds(context)

        background = Background(context)
        button = Button(context)
        scrolling = Scrolling(context)
        board = Board()
        text = Text(context)
        scene = Scene()
        player = Player(board, scrolling, context)
        enemy = Enemy(player, board, scrolling, context)
        obstacle = Obstacle(enemy, board, scrolling, context)
        opponents = listOf(enemy, obstacle)

        reinit()
        isReady = true
        Clock.isOn = true

        while (Clock.isOn) {
            if (Clock.notify() && hasFocus) {
                if (hasEvent) {
                    updateEvent()
                    hasEvent = false
                }

                if (button.play || scene.isDemo) {
                    if (needReinit) {
                        reinit()
                        needReinit = false
                    }

                    Clock.updateTicks()

                    if (scene.isPlay()) {
                        scene.update(player, board, scrolling)

                        if (
                            !scene.isPlay() &&
                            Game.isCountMaxOut() &&
                            (!Game.isExtra || Game.countBump > 0)
                        ) {
                            needReinit = true

                            if (!scene.isDemo) {
                                button.over = true
                                button.play = false
                                Utility.sounds.setPauseEvent()
                            }
                        }
                    }

                    player.performUpdate(board)

                    if (!scene.isPlay() && !needReinit) {
                        enemy.performUpdate(obstacle, board, scene)
                        obstacle.performUpdate(enemy, board, scene)

                        player.performBump(enemy, obstacle, board)

                        enemy.performReset(player, obstacle, board)
                        obstacle.performReset(player, enemy, board)

                        enemy.performOut(player, obstacle, scrolling)
                        obstacle.performOut(player, obstacle, scrolling)

                        if (Game.isCountMaxOut()) {
                            if (!Game.isExtra && Game.countBump == 0) {
                                scene.startExtra(player, scrolling)
                            } else if (
                                !Game.isExtra ||
                                (Game.countBump > 0 && enemy.isOut(board) && obstacle.isOut(board))
                            ) {
                                scene.startOutro(player, scrolling)
                            }
                        }
                    }

                    scrolling.update()

                    scene.updateDemo(player, enemy, obstacle, board)
                }

                draw()
                Utility.sounds.update()
            }
        }

        Utility.endSounds()
    }

    fun showLoading() {
        while (true) {
            if (holder.surface.isValid) {
                Utility.startDraw(holder)
                Utility.initGeometry(width, height)

                val isPortrait: Boolean
                val size: Int
                val xLeft: Int
                val yTop: Int
                val nImages: Int

                if (width > height) {
                    isPortrait = false
                    size = height
                    xLeft = (width - height) / 2
                    yTop = 0
                    nImages = ceil(float(xLeft) / height)
                } else {
                    isPortrait = true
                    size = width
                    xLeft = 0
                    yTop = (height - width) / 2
                    nImages = ceil(float(yTop) / width)
                }

                val foregroundId = R.raw.loading_foreground
                val foreground = Utility.createBitmap(foregroundId, size, size, context)
                val backgroundId = R.raw.loading_background
                val background = Utility.createBitmap(backgroundId, size, size, context)

                for (i in -nImages..<nImages + 1) {
                    val x: Int
                    val y: Int

                    if (isPortrait) {
                        x = xLeft
                        y = yTop + i * size
                    } else {
                        x = xLeft + i * size
                        y = yTop
                    }

                    Utility.drawBitmap(background, x, y)

                    if (i == 0) {
                        Utility.drawBitmap(foreground, x, y)
                    }
                }

                var title = Utility.loadBitmap(R.raw.loading_title, context)
                val wTitle = size
                val hTitle = size * title.height / title.width
                title = Utility.scaleBitmap(title, wTitle, hTitle)
                val xTitle = width - 1 - title.width
                val yTitle = 0
                Utility.drawBitmap(title, xTitle, yTitle)

                var copyright = Utility.loadBitmap(R.raw.loading_copyright, context)
                val wCopyright = size
                val hCopyright = size * copyright.height / copyright.width
                copyright = Utility.scaleBitmap(copyright, wCopyright, hCopyright)
                val xCopyright = width - 1 - copyright.width
                val yCopyright = height - 1 - copyright.height
                Utility.drawBitmap(copyright, xCopyright, yCopyright)

                Utility.endDraw(holder)
                break
            }
        }
    }

    private fun draw() {
        if (holder.surface.isValid) {
            Utility.startDraw(holder)

            scrolling.draw()
            player.drawPlaceOnBoard(board)
            enemy.drawOnBoardAndScrolling(board, scrolling)
            obstacle.drawOnBoardAndScrolling(board, scrolling)
            player.drawOnBoardAndScrolling(board, scrolling)
            background.draw()
            button.draw()

            if (!button.play) {
                scrolling.drawTransparency()

                if (button.menu) {
                    text.drawMenu()
                } else if (button.over) {
                    text.drawEnd()
                } else {
                    text.drawPause()
                }
            }

            Utility.endDraw(holder)
        }
    }

    fun updateEvent() {
        if (board.isInside(xEvent, yEvent)) {
            if (board.isInsidePlace(yEvent)) {
                if (button.play) {
                    player.setEventMove(board.toXCase(xEvent), board)
                }
            } else {
                Clock.checkSwitchMode()
            }
        } else if (button.isInside(xEvent, yEvent)) {
            val xCase = button.toXCase(xEvent)
            val yCase = button.toCaseY(yEvent)
            button.checkPlay(xCase, yCase)
            button.checkQuit(xCase, yCase)

            if (button.quit) {
                Clock.isOn = false
            } else if (button.menu || (button.play && button.over)) {
                needReinit = true

                if (button.play && button.over) {
                    if (button.menu) {
                        button.menu = false
                    }

                    button.over = false
                    scene.isDemo = false
                } else {
                    if (!button.over) {
                        button.over = true
                    }

                    if (button.play) {
                        button.play = false
                    }

                    scene.isDemo = true
                }
            } else {
                if (button.play) {
                    Utility.sounds.setResumeEvent()
                } else {
                    Utility.sounds.setPauseEvent()
                }

                Clock.resetTimePrevious()
            }
        }
    }

    override fun onTouchEvent(motionEvent: MotionEvent): Boolean {
        if (!hasEvent) {
            xEvent = int(motionEvent.x)
            yEvent = int(motionEvent.y)

            if (motionEvent.action == MotionEvent.ACTION_DOWN) {
                hasEvent = true

                if (button.willQuit(xEvent, yEvent)) {
                    stop()
                    (context as Activity).finish()
                }
            } else if (
                motionEvent.action == MotionEvent.ACTION_MOVE &&
                board.isInside(xEvent, yEvent) &&
                board.isInsidePlace(yEvent)
            ) {
                hasEvent = true
            }
        }

        return performClick()
    }

    override fun performClick(): Boolean {
        val result = super.performClick()

        return result
    }

    fun changeFocus(hasFocusInit: Boolean) {
        hasFocus = hasFocusInit

        if (isReady) {
            if (hasFocus) {
                Utility.soundPool.autoResume()
            } else {
                Utility.soundPool.autoPause()
            }
        }
    }
}
