package com.grappenmaker.aoc.year26

import com.grappenmaker.aoc.*
import com.grappenmaker.aoc.ksp.PuzzleEntry

@PuzzleEntry
fun PuzzleSet.day04() = puzzle(day = 4) {
    fun solve(l: String): Int {
        outer@ for (p in 1..<l.length) {
            for (i in 0..<p) {
                for (j in i..<l.length step p) {
                    if (l[j] == '?') continue
                    val sol = l[j]

                    for (k in j..<l.length step p) {
                        if (l[k] == '?') continue
                        if (sol != l[k]) continue@outer
                    }

                    break
                }
            }

            return p
        }

        return l.length
    }

    partOne = inputLines.sumOf { solve(it) }
    partTwo = solve(inputLines.joinToString(""))
}