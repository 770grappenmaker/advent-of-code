package com.grappenmaker.aoc.year26

import com.grappenmaker.aoc.*
import com.grappenmaker.aoc.ksp.PuzzleEntry
import kotlin.math.absoluteValue

@PuzzleEntry
fun PuzzleSet.day10() = puzzle(day = 10) {
    var p1 by longAnswer(1)
    var p2 by intAnswer(1)

    outer@ for (part in input.split("\n\n")) {
        val g = part.lines().asCharGrid()
        val robots = g.findPointsValued('@')
        val shelters = g.findPointsValued('S')

        val [a, b] = robots.zip(shelters)
            .filter { [a, b] -> (a.x - b.x).absoluteValue > 2 }
            .minBy { [a, b] -> (a.x - b.x).absoluteValue }

        val w = (a.x - b.x).absoluteValue
        val h = (a.y - b.y).absoluteValue

        val starts = robots.toList()
        val dests = starts.map { start -> start + Point(w, h) }

        data class Node2(val curr: List<Point>, val d: Int, val heur: Int)
        data class Node1(val curr: Point, val d: Int)

        val indivDists = mutableMapOf<Point, Int>()
        fun indiv(pt: Point): Int = indivDists.getOrPut(pt) {
            val queue = queueOf(Node1(pt, 0))
            val seen = hashSetOf(pt)

            while (queue.isNotEmpty()) {
                val (curr, d) = queue.removeLast()
                if (g[curr] == 'S') return@getOrPut d

                with(g) {
                    for (neigh in curr.adjacentSides()) {
                        if (g[neigh] == '#') continue
                        if (seen.add(neigh)) queue.add(Node1(neigh, d + 1))
                    }
                }
            }

            error("err")
        }

        p1 *= starts.sumOf { indiv(it) }.toLong()
        fun heuristic(pts: List<Point>) = pts.maxOf { indiv(it) }

        fun move(curr: List<Point>, dir: Direction) = curr.map { p ->
            val next = p + dir
            if (next in g && g[next] != '#') next else p
        }

        p2 *= astar(
            starts,
            isEnd = { it == dests },
            neighbors = { curr -> Direction.entries.map { move(curr, it) }.filter { it != curr } },
            findCost = { 1 },
            heuristic = { heuristic(it) }
        )!!.cost

//        val dists = hashMapOf(starts to 0)
//        val queue = PriorityQueue<Node2>(compareBy { it.d + it.heur })
//        queue.offer(Node2(starts, 0, heuristic(starts)))
//
//        while (queue.isNotEmpty()) {
//            val [curr, d, _] = queue.remove()
//            if (curr == dests) {
//                p2 *= d
//                continue@outer
//            }
//
//            for (dir in Direction.entries) {
//                val next = move(curr, dir)
//                if (next == curr) continue
//
//                val nd = d + 1
//                if (nd < (dists[next] ?: Int.MAX_VALUE)) {
//                    dists[next] = nd
//                    queue.offer(Node2(next, d + 1, heuristic(next)))
//                }
//            }
//        }
//
//        error("")
    }
}