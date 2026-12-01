package com.grappenmaker.aoc.year26

import com.grappenmaker.aoc.*

fun main() = simplePuzzle(1, 2026) {
    val ns = inputLines.map(String::toInt)
    val freqs = ns.frequencies().toList().sortedBy { it.second }.map { it.first.toLong() }
    partOne = freqs.takeLast(3).product()
    partTwo = freqs.take(3).product()
}