package com.grappenmaker.aoc.year26

import com.grappenmaker.aoc.*
import com.grappenmaker.aoc.ksp.PuzzleEntry

@PuzzleEntry
fun PuzzleSet.day08() = puzzle(day = 8) {
    val seed = inputLines[0].substringAfter(": ")
    val start = inputLines[1].ints().single().toLong()
    val len = inputLines[2].ints().single()

    // before step n
    // s.length = 8 + (n-1) * (n-2) / 2

    // after step n
    // s.length = 8 + n * (n-1) / 2
    // inserted at 8 + (n-1) * (n-2) / 2
    // char at idx came from 2n - (idx - n(n-1) / 2)
    // want to find n such that n-1 does not contain idx but n does.

    fun after(n: Long) = seed.length + n * (n + 1) / 2
    fun find(idx: Long): Char {
        if (idx - 1 < seed.length) return seed[idx.toInt() - 1]

        var l = 1L
        var h = 100000000L

        while (l < h) {
            val mid = (l + h) / 2
            if (after(mid) >= idx) {
                h = mid
            } else {
                l = mid + 1
            }
        }

        return find(2 * l - (idx - after(l - 1)))
    }

    fun solve(start: Long) = buildString { repeat(len) { append(find(start + it)) } }
    partOne = solve(start)
    partTwo = solve(start + 100000000000000)

    // this used start - 1
//    while (s.length < start + len) {
//        val slice = s.slice(0..<n)
//        s += slice.reversed()
//        s = s.drop(1)
//        start--
//        n++
//    }

//    partOne = s.slice(start..<start + len)
}