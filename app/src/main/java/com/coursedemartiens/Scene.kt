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

class Scene {
    var isIntro: Boolean = false
    var isOutro: Boolean = false
    var isExtra: Boolean = false
    var isDemo: Boolean = true

    var stepsMaxBase: Int = Clock.stepsReflex
    var stepsMax: Int = 0
    var steps: Int = 0
    var yScrolling: Int = 0
    var maxCounterPlayer: Int = 0
    var valueCounterPlace: Int = 0
    var maxCounterPlace: Int = 0

    var countMaxDemo: Int = 4
    var countDemo: Int = countMaxDemo - 1
    var xCaseStartDemo: Int = 0
    var needMoveWrongDemo: Boolean = false

    fun isPlay(): Boolean = isIntro || isOutro || isExtra

    fun startIntro(
        player: Player,
        scrolling: Scrolling,
    ) {
        isIntro = true
        start(player, scrolling)
    }

    fun startOutro(
        player: Player,
        scrolling: Scrolling,
    ) {
        isOutro = true
        start(player, scrolling)
    }

    fun startExtra(
        player: Player,
        scrolling: Scrolling,
    ) {
        isExtra = true
        start(player, scrolling)
    }

    fun start(
        player: Player,
        scrolling: Scrolling,
    ) {
        steps = 0
        needMoveWrongDemo = false

        stepsMax = stepsMaxBase

        if (isOutro) {
            stepsMax += ceil(float(10) / Clock.timeFrame) * Game.countBump
        } else if (isExtra) {
            stepsMax *= 2
        }

        yScrolling = scrolling.yScrolling
        maxCounterPlayer = player.counter.max
        valueCounterPlace = player.place.counter.value
        maxCounterPlace = player.place.counter.max
    }

    fun update(
        player: Player,
        board: Board,
        scrolling: Scrolling,
    ) {
        if (steps == 0) {
            scrolling.yScrolling = yScrolling
            player.place.counter.value = valueCounterPlace
            player.place.counter.max = maxCounterPlace
            maxCounterPlayer = player.counter.max

            Utility.sounds.setPlayEventCutscene()

            if (isIntro) {
                player.setYCase(board.caseOut, board)
                Utility.sounds.setPlayEventVacuum()
            }
        }

        if (
            isDemo &&
            !player.isMove &&
            player.getXCaseBest(board) != xCaseStartDemo &&
            steps >= stepsMax - player.getStepsXCase(xCaseStartDemo, board) - steps - 1
        ) {
            player.setEventMove(xCaseStartDemo, board)
        }

        steps++

        val ratio: Float
        val ratioInit = float(steps) / stepsMax

        if (isIntro) {
            ratio = ratioInit
            player.y = board.y + board.h - ceil(board.hCase * ratio)
        } else if (isOutro) {
            ratio = 1 - ratioInit
            player.y = board.y - board.hCase + ceil(board.h * ratio)
        } else if (steps < stepsMax / 2) {
            ratio = 1 - 2 * ratioInit
        } else {
            Game.isExtra = true
            ratio = 2 * (ratioInit - float(0.5))
        }

        if (
            steps != 0 &&
            steps != stepsMax &&
            !player.warp.isStart() &&
            (player.y < board.y || player.getYMax(board) > board.getYMax())
        ) {
            player.warp.start(stepsMax - steps, player)
        }

        val maxInitCounterPlayer: Int

        if (ratio > float(0)) {
            maxInitCounterPlayer = ceil(maxCounterPlayer / ratio)
        } else {
            maxInitCounterPlayer = Int.MAX_VALUE
        }

        player.counter.updateMax(maxInitCounterPlayer)
        player.place.counter.updateMax(maxInitCounterPlayer)

        scrolling.updateV()
        scrolling.v = ceil(scrolling.v * ratio)

        if (steps == stepsMax) {
            if (isIntro || isExtra) {
                Utility.sounds.setStopEventCutscene()
            } else {
                Utility.sounds.setStopEventVacuum()
            }

            isIntro = false
            isOutro = false
            isExtra = false
        }
    }

    fun updateCountDemo(board: Board) {
        if (isDemo) {
            countDemo = (countDemo + 1) % countMaxDemo
            xCaseStartDemo = (countDemo + 1) % board.xCases
        }
    }

    fun checkMoveWrongDemo() {
        if (isDemo) {
            val countWrong = ceil(float(Game.countMaxReset) / (countMaxDemo - 1))
            val countReset = (Game.countReset + countDemo) % countWrong

            if (
                (countDemo == countMaxDemo - 1 && Game.countOut == Game.countMaxOut) ||
                (countDemo < countMaxDemo - 1 && countReset == countWrong - 1)
            ) {
                needMoveWrongDemo = true
            }
        }
    }

    fun updateDemo(
        player: Player,
        enemy: Enemy,
        obstacle: Obstacle,
        board: Board,
    ) {
        if (isDemo) {
            val needMoveDemoEnemy = enemy.needMoveDemo(player, obstacle, board)
            val needMoveDemoObstacle = obstacle.needMoveDemo(player, enemy, board)

            if (!player.isMove && (needMoveDemoEnemy || needMoveDemoObstacle)) {
                player.setEventMove(getXCaseMoveDemo(player, enemy, obstacle, board), board)
            }

            if (player.isBump && needMoveWrongDemo) {
                needMoveWrongDemo = false
            }
        }
    }

    fun getXCaseMoveDemo(
        player: Player,
        enemy: Enemy,
        obstacle: Obstacle,
        board: Board,
    ): Int {
        val xCaseMoveDemo: Int

        val xCasePlayer = player.getXCaseBest(board)
        val xCaseEnemy = enemy.getXCase(board)
        val xCaseObstacle = obstacle.getXCase(board)
        val willFreeEnemy: Boolean = enemy.willFree(board)
        val willFreeObstacle: Boolean = obstacle.willFree(board)

        if (
            needMoveWrongDemo &&
            willFreeEnemy &&
            xCaseEnemy == xCasePlayer &&
            obstacle.canMoveWrongDemo(player, board)
        ) {
            xCaseMoveDemo = xCaseObstacle
        } else if (
            needMoveWrongDemo &&
            willFreeObstacle &&
            xCaseObstacle == xCasePlayer &&
            enemy.canMoveWrongDemo(player, board)
        ) {
            xCaseMoveDemo = xCaseEnemy
        } else if (willFreeEnemy && willFreeObstacle) {
            if (
                (xCaseEnemy == board.caseLeft && xCaseObstacle == board.caseCenter) ||
                (xCaseEnemy == board.caseCenter && xCaseObstacle == board.caseLeft)
            ) {
                xCaseMoveDemo = board.caseRight
            } else if (
                (xCaseEnemy == board.caseRight && xCaseObstacle == board.caseCenter) ||
                (xCaseEnemy == board.caseCenter && xCaseObstacle == board.caseRight)
            ) {
                xCaseMoveDemo = board.caseLeft
            } else {
                xCaseMoveDemo = board.caseCenter
            }
        } else if (willFreeEnemy) {
            if (xCaseEnemy != board.caseCenter) {
                xCaseMoveDemo = board.caseCenter
            } else {
                xCaseMoveDemo = board.caseRight
            }
        } else if (xCaseObstacle != board.caseCenter) {
            xCaseMoveDemo = board.caseCenter
        } else {
            xCaseMoveDemo = board.caseRight
        }

        return xCaseMoveDemo
    }
}
