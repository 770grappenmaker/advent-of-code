package com.grappenmaker.aoc.year26

import com.grappenmaker.aoc.*
import com.grappenmaker.aoc.ksp.PuzzleEntry

@PuzzleEntry
fun PuzzleSet.day02() = puzzle(day = 2) {
    val cs = input.map { "roygbv".indexOf(it) }
    var p1 = 0
    var curr = 0

    for (c in cs) {
        p1 += (c - curr).let { if (it <= 0) it + 6 else it }
        curr = c
    }

    partOne = p1
    partTwo = cs.size * 6 - 5 // works if you have at least 1 (or 2?) occurrences of each letter
}