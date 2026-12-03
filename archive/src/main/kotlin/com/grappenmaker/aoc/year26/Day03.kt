package com.grappenmaker.aoc.year26

import com.grappenmaker.aoc.*
import com.grappenmaker.aoc.ksp.PuzzleEntry

@PuzzleEntry
fun PuzzleSet.day03() = puzzle(day = 3) {
    var p1 by intAnswer()
    var p2 by intAnswer()
    val g = inputLines.asGrid { it == '#' }

    for (p in g.findPointsValued(true)) {
        for (dx in 0..(g.width - p.x)) {
            for (dy in -(g.height + p.y)..(g.height - p.y)) {
                if (dx == 0 && dy == 0) continue

                val tl = p
                val tr = Point(x = tl.x + dx, y = tl.y + dy)
                val br = Point(x = tr.x - dy, y = tr.y + dx)
                val bl = Point(x = tl.x - dy, y = tl.y + dx)

                if (tr !in g || bl !in g || br !in g) continue
                if (!g[tr] || !g[bl] || !g[br]) continue

                val corners = listOf(tl, tr, br, bl)
                if (p != corners.minWith(compareBy({ it.x }, { it.y }))) continue

                if (dy == 0) p1++
                p2++
            }
        }
    }
}