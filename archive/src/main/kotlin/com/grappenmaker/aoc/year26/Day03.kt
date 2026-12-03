package com.grappenmaker.aoc.year26

import com.grappenmaker.aoc.*
import com.grappenmaker.aoc.ksp.PuzzleEntry

@PuzzleEntry
fun PuzzleSet.day03() = puzzle(day = 3) {
    var p1 by intAnswer()
    var p2 by intAnswer()
    val g = inputLines.asGrid { it == '#' }

    for ([tl, tr] in g.filterTrue().permPairsOrdSeq()) {
        val d = tr - tl
        val br = Point(x = tr.x - d.y, y = tr.y + d.x)
        val bl = Point(x = tl.x - d.y, y = tl.y + d.x)

        if (bl !in g || br !in g) continue
        if (!g[bl] || !g[br]) continue

        if (d.y == 0) p1++
        p2++
    }

    p2 /= 2
}