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

abstract class Opponent(
    scrolling: Scrolling,
    context: Context,
) : Character(scrolling, context) {
    var vMin: Int = 0
    var vMax: Int = 0
    var canReset: Boolean = false
    var cameOut: Boolean = false

    override fun getSheet(): Int {
        var nSheet = super.getSheet()

        if (isBump) {
            nSheet++
        }

        return nSheet
    }

    override fun reinit(board: Board) {
        loop = true
        endless = true
        super.reinit(board)
        setYCase(board.caseOut, board)
        setXCase(board.caseUnknown, board)
        canReset = false
        cameOut = false
    }

    override fun update(board: Board) {
        super.update(board)
        y += v

        if (isFree(board) && !warp.isStart()) {
            if (y < board.y && getYMax(board) >= board.y) {
                warp.start(getStepsEnter(board), this)
            } else if (!isOut(board) && isLeave(board)) {
                warp.start(getStepsLeave(board), this)
            }
        }
    }

    override fun updateMaxCounter() {
        if (!isBump) {
            super.updateMaxCounter()
        }
    }

    override fun drawOnBoardAndScrolling(
        board: Board,
        scrolling: Scrolling,
    ) {
        if (isFree(board) && (!isBump || counter.value % 2 == 0)) {
            super.drawOnZone(board)
        }

        if (warp.isStart()) {
            warp.drawOnScrolling(this, board, scrolling)
        }
    }

    fun reset(
        player: Player,
        opponent: Opponent,
        board: Board,
    ) {
        setYCase(board.caseIn, board)
        loop = true
        endless = true
        Game.updateNSheet(this)
        isBump = false
        maxCounterBump = player.maxCounterBump
        counter.reinit(getMaxCounter())
        counter.start()
        warp.reinit(this)

        updateV()
        update(board)
        resetXCase(player, opponent, board)
    }

    fun updateV() {
        v = vMin + floor((vMax - vMin) * Game.getSpeed())
    }

    fun resetXCase(
        player: Player,
        opponent: Opponent,
        board: Board,
    ) {
        val xCasesAvailable: MutableList<Int> = mutableListOf()

        for (xCaseAvailable in 0..<board.xCases) {
            if (
                (!opponent.isFree(board) || opponent.getXCase(board) != xCaseAvailable) &&
                getXCase(board) != xCaseAvailable
            ) {
                xCasesAvailable.add(xCaseAvailable)
            }
        }

        val xCasePlayer = player.getXCaseMove(board)
        var xCase = board.caseUnknown

        if (xCasePlayer in xCasesAvailable) {
            xCase = xCasePlayer
        } else {
            for (xCaseAvailable in xCasesAvailable) {
                if (xCase == board.caseUnknown) {
                    xCase = xCaseAvailable
                } else {
                    val sign = player.getSignXCases(xCaseAvailable, xCase, board)

                    if (sign == -1 || (sign == 0 && xCaseAvailable >= xCase)) {
                        xCase = xCaseAvailable
                    }
                }
            }
        }

        setXCase(xCase, board)
        checkXCase(player, opponent, board)
    }

    fun checkXCase(
        player: Player,
        opponent: Opponent,
        board: Board,
    ) {
        val isGood: Boolean

        if (
            opponent.willFree(board) &&
            getXCase(board) == player.getXCaseMove(board) &&
            opponent.getXCase(board) == board.caseCenter
        ) {
            val stepsLastOpponent = opponent.getStepsYCaseLast(board)
            val stepsMovePlayer = player.getStepsXCase(player.getXCaseMove(board), board)
            val isBeforeLastOpponent: Boolean

            if (opponent.isBump) {
                isBeforeLastOpponent = true
            } else {
                isBeforeLastOpponent = stepsLastOpponent - stepsMovePlayer >= 0
            }

            val stepsMoveOnePlayer = player.getStepsMoveOne(board)
            val stepsMoveTwoPlayer = player.getStepsMoveTwo(board)
            val isAfterLastOpponent = stepsLastOpponent - stepsMoveTwoPlayer - stepsMovePlayer >= 0

            val stepsLast = getStepsYCaseLast(board)
            val isBeforeLast = stepsLast - stepsMoveOnePlayer - stepsMovePlayer >= 0

            val stepsFreeOpponent: Int

            if (opponent.isBump && opponent.getStepsBump() < opponent.getStepsOut(board)) {
                stepsFreeOpponent = opponent.getStepsBump() - 1
            } else {
                stepsFreeOpponent = opponent.getStepsOut(board) - 1
            }

            val isAfterFree = stepsLast - stepsMoveOnePlayer - stepsFreeOpponent >= 0

            isGood = isBeforeLast && ((isBeforeLastOpponent && isAfterFree) || isAfterLastOpponent)
        } else {
            isGood = true
        }

        if (!isGood) {
            val xCase: Int

            if (getXCase(board) == board.caseRight) {
                xCase = board.caseLeft
            } else {
                xCase = board.caseRight
            }

            setXCase(xCase, board)
        }
    }

    fun setBump(board: Board) {
        loop = false
        endless = false
        isBump = true
        counter.reinit(maxCounterBump)
        counter.start()

        if (warp.isStart()) {
            val maxCounter: Int

            if (isLeave(board)) {
                maxCounter = getStepsLeave(board)
            } else {
                maxCounter = getStepsEnter(board)
            }

            warp.updateMaxCounter(maxCounter)
        }
    }

    fun isFree(board: Board): Boolean = !((isBump && !isDisappear()) || isOut(board))

    fun willFree(board: Board): Boolean {
        val result = !(!isFree(board) || getStepsOut(board) == 1 || getStepsBump() == 1)

        return result
    }

    fun isLeave(board: Board): Boolean = getYMax(board) > board.getYMax()

    fun isOut(board: Board): Boolean = y > board.getYMax()

    fun isDisappear(): Boolean = isBump && counter.isOn

    fun getStepsBump(): Int {
        val steps: Int

        if (isDisappear()) {
            steps = counter.max - counter.value
        } else {
            steps = 0
        }

        return steps
    }

    fun getStepsEnter(board: Board): Int = getSteps(board.y - y)

    fun getStepsYCaseLast(board: Board): Int {
        val steps: Int
        val lastY = board.y + (board.yCases - 1) * board.hCase

        if (getYMax(board) >= lastY) {
            steps = 0
        } else {
            steps = getSteps(lastY - getYMax(board))
        }

        return steps
    }

    fun getStepsLeave(board: Board): Int {
        val steps: Int
        val stepsOut = getStepsOut(board)

        if (isDisappear() && counter.max - counter.value < stepsOut) {
            steps = counter.max - counter.value
        } else {
            steps = stepsOut
        }

        return steps
    }

    fun getStepsOut(board: Board): Int {
        val steps: Int

        if (isOut(board)) {
            steps = 0
        } else {
            steps = getSteps(board.getYMax() + 1 - y)
        }

        return steps
    }

    fun performUpdate(
        opponent: Opponent,
        board: Board,
        scene: Scene,
    ) {
        if (!isOut(board)) {
            update(board)

            if (isOut(board)) {
                cameOut = true
                Game.updateCountOut()

                if (isBump) {
                    Game.updateCountBump()
                } else {
                    Game.updateCountSpeed()
                }

                if (canReset(opponent)) {
                    scene.checkMoveWrongDemo()
                    Game.updateCountReset()
                    canReset = true
                }
            }
        } else if (canReset(opponent)) {
            scene.checkMoveWrongDemo()
            Game.updateCountReset()
            canReset = true
        }
    }

    fun canReset(opponent: Opponent): Boolean {
        val canResetExtra = Game.isExtra && Game.countBump == 0 && !opponent.isBump

        return !Game.isCountMaxReset() || canResetExtra
    }

    fun performReset(
        player: Player,
        opponent: Opponent,
        board: Board,
    ) {
        if (canReset) {
            canReset = false
            reset(player, opponent, board)
        }
    }

    fun performOut(
        player: Player,
        opponent: Opponent,
        scrolling: Scrolling,
    ) {
        if (cameOut) {
            cameOut = false
            player.updateMaxCounter()
            updateMaxCounter()
            opponent.updateMaxCounter()
            scrolling.updateV()
        }
    }

    fun needMoveDemo(
        player: Player,
        opponent: Opponent,
        board: Board,
    ): Boolean {
        val playerXCase: Int = player.getXCaseBest(board)
        val playerMoveOne: Int = player.getStepsMoveOne(board)
        val playerMoveTwo: Int = player.getStepsMoveTwo(board)

        val xCase: Int = getXCase(board)
        val yCaseLast: Int = getStepsYCaseLast(board)
        val canAlone = xCase == playerXCase && yCaseLast == playerMoveOne
        val canBoth = xCase == board.caseCenter && yCaseLast == playerMoveTwo

        val xCaseOpponent: Int = opponent.getXCase(board)
        val isOnOpponent = xCaseOpponent == playerXCase && xCaseOpponent != board.caseCenter
        val isSlowerOpponent = opponent.getStepsYCaseLast(board) >= playerMoveOne
        val canOpponent = opponent.willFree(board) && isOnOpponent && isSlowerOpponent

        return willFree(board) && ((canOpponent && canBoth) || canAlone)
    }

    fun canMoveWrongDemo(
        player: Player,
        board: Board,
    ): Boolean {
        val stepsMovePlayer: Int

        if (player.getXCaseBest(board) == board.caseCenter || getXCase(board) == board.caseCenter) {
            stepsMovePlayer = 1
        } else {
            stepsMovePlayer = player.getStepsMoveTwo(board) - player.getStepsMoveOne(board) + 1
        }

        return willFree(board) && stepsMovePlayer < getStepsOut(board)
    }
}
