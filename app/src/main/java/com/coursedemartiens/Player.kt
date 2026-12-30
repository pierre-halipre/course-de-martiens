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

class Player(
    board: Board,
    scrolling: Scrolling,
    context: Context,
) : Character(scrolling, context) {
    val vInit: Int = ceil((board.xCases - 1) * float(board.wCase) / Clock.stepsReflex)
    var isMove: Boolean = false
    var hasEventMove: Boolean = false
    var xCaseEventMove: Int = board.caseUnknown
    var xNext: Int = x
    var xPrevious: Int = x
    var hasBump: Boolean = false
    val bump: Bump = Bump(board, context)
    val place: Place = Place(board, context)

    init {
        v = vInit
        maxCounterBump = getStepsMoveTwo(board) + 1

        add(R.raw.player_0, 2, 6, board, context)
        add(R.raw.player_1, 2, 5, board, context)
        add(R.raw.player_2, 2, 4, board, context)
        add(R.raw.player_3, 2, 4, board, context)
    }

    override fun reinit(board: Board) {
        super.reinit(board)
        v = vInit
        setXCase(board.caseCenter, board)
        setYCase(board.caseOut, board)
        isMove = false
        hasEventMove = false
        xCaseEventMove = board.caseUnknown
        xNext = x
        xPrevious = x
        hasBump = false
        bump.reinit(maxCounterBump)
        place.reinit(counter.max)
    }

    override fun update(board: Board) {
        super.update(board)
        place.updateImage()

        if (isMove) {
            val signMove = sign(xNext - xPrevious)
            x += signMove * v

            if (
                xPrevious == xNext ||
                (signMove == -1 && x < xNext) ||
                (signMove == 1 && x > xNext)
            ) {
                x = xNext
                xPrevious = x
                xCaseEventMove = board.caseUnknown
                isMove = false
                Utility.sounds.setStopEventMove()
            }
        }

        if (isBump) {
            bump.updateImage()

            if (!bump.counter.isOn) {
                isBump = false
                Utility.sounds.setStopEventBump()
            }
        }
    }

    override fun updateMaxCounter() {
        super.updateMaxCounter()
        place.counter.updateMax(counter.max)
    }

    override fun drawOnBoardAndScrolling(
        board: Board,
        scrolling: Scrolling,
    ) {
        if (!isBump || bump.counter.value % 2 == 1) {
            if (Game.isExtra) {
                if (Clock.mode == 0) {
                    setImage(1, getSprite())
                    super.drawOnZone(board)
                    setImage(0, getSprite())
                } else {
                    setImage(1, getSprite())
                }
            }

            super.drawOnZone(board)
        }

        if (isBump) {
            bump.x = x
            bump.y = y
            bump.drawOnZone(board)
        }

        if (warp.isStart()) {
            warp.drawOnScrolling(this, board, scrolling)
        }
    }

    fun drawPlaceOnBoard(board: Board) {
        for (xCase in 0..<board.xCases) {
            val nSheet: Int

            if ((isMove && xCaseEventMove == xCase) || (!isMove && getXCaseBest(board) == xCase)) {
                nSheet = 1
            } else {
                nSheet = 0
            }

            place.setImage(nSheet, place.getSprite())
            place.setCases(xCase, board.caseLast, board)
            place.drawOnZone(board)
        }
    }

    fun setEventMove(
        xCase: Int,
        board: Board,
    ) {
        val canMove = xCaseEventMove != xCase

        if (
            (!hasEventMove || canMove) &&
            ((!isMove && (getXCaseBest(board) != xCase || hasEventMove)) || (isMove && canMove))
        ) {
            hasEventMove = true
            xCaseEventMove = xCase
        }
    }

    fun getXCaseBest(zone: Zone): Int = zone.toXCase(x + round(float(zone.wCase - 1) / 2))

    fun getXCaseMove(board: Board): Int {
        val xCase: Int

        if (isMove) {
            xCase = xCaseEventMove
        } else {
            xCase = getXCase(board)
        }

        return xCase
    }

    fun getStepsMoveOne(board: Board): Int = getSteps(board.wCase)

    fun getStepsMoveTwo(board: Board): Int = getSteps(2 * board.wCase)

    fun getStepsXCase(
        xCase: Int,
        board: Board,
    ): Int = getSteps(board.x + xCase * board.wCase - x)

    fun getSignXCases(
        xCase1: Int,
        xCase2: Int,
        board: Board,
    ): Int = sign(abs(x - board.x - xCase1 * board.wCase) - abs(x - board.x - xCase2 * board.wCase))

    fun performUpdate(board: Board) {
        if (hasEventMove) {
            hasEventMove = false
            xNext = board.toX(xCaseEventMove)
            xPrevious = x

            if (!isMove && xPrevious != xNext) {
                Utility.sounds.setPlayEventMove()
            }

            isMove = true
        }

        update(board)
    }

    fun performBump(
        enemy: Enemy,
        obstacle: Obstacle,
        board: Board,
    ) {
        if (!isBump) {
            if (!enemy.isBump) {
                checkBump(enemy, board)
            }

            if (!obstacle.isBump) {
                checkBump(obstacle, board)
            }

            if (hasBump) {
                isBump = true
                hasBump = false
                bump.counter.start()
                Utility.sounds.setPlayEventBump()
            }
        }
    }

    fun checkBump(
        opponent: Opponent,
        board: Board,
    ) {
        if (
            x <= opponent.getXMax(board) && getXMax(board) >= opponent.x &&
            y <= opponent.getYMax(board) && getYMax(board) >= opponent.y
        ) {
            opponent.setBump(board)
            hasBump = true
        }
    }
}
