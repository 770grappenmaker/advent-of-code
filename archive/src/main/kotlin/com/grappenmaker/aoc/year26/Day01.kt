package com.grappenmaker.aoc.year26

import com.grappenmaker.aoc.*
import com.grappenmaker.aoc.ksp.PuzzleEntry

@PuzzleEntry
fun PuzzleSet.day01() = puzzle(day = 1) {
    val ns = inputLines.map(String::toInt)
    val freqs = ns.frequencies().entries.sortedBy { it.value }.map { it.key }
    partOne = freqs.takeLast(3).product()
    partTwo = freqs.take(3).product()
}