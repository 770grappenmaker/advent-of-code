package com.grappenmaker.aoc.year20

import com.grappenmaker.aoc.*
import com.grappenmaker.aoc.ksp.PuzzleEntry

@PuzzleEntry
fun PuzzleSet.day11() = puzzle(11) {
    val initial = inputLines.asCharGrid()

    fun solve(partTwo: Boolean, dist: Int) = initial.automaton { p, s ->
        val adj = if (partTwo) buildList {
            for (dx in -1..1) for (dy in -1..1) {
                if (dx == 0 && dy == 0) continue

                val dir = Point(dx, dy)
                add(generateSequence(p) { it + dir }.drop(1).takeWhile { it in this@automaton }
                    .map { this@automaton[it] }.firstOrNull { it != '.' } ?: continue)
            }
        } else p.allAdjacentElements()

        when {
            s == 'L' && '#' !in adj -> '#'
            s == '#' && adj.countContains('#') >= dist -> 'L'
            else -> s
        }
    }.firstNotDistinctBy { it.elements }.countContains('#').toString()

    partOne = solve(false, 4)
    partTwo = solve(true, 5)
}