package com.grappenmaker.aoc.year26

import com.grappenmaker.aoc.*

fun main() = simplePuzzle(4, 2026) {
    fun solve(l: String): Int {
        outer@ for (p in 1..<l.length) {
            val sol = l.take(p).toMutableList()
            for (i in sol.indices) {
                for (j in i..<l.length step p) {
                    if (l[j] != '?') {
                        sol[i] = l[j]
                        break
                    }
                }
            }

            for (i in sol.indices) {
                if (sol[i] == '?') continue
                for (j in i..<l.length step p) {
                    if (l[j] == '?') continue
                    if (sol[i] != l[j]) continue@outer
                }
            }

            return p
        }

        return l.length
    }

    partOne = inputLines.sumOf { solve(it) }
    partTwo = solve(inputLines.joinToString(""))
}