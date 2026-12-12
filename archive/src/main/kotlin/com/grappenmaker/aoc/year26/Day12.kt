package com.grappenmaker.aoc.year26

import com.grappenmaker.aoc.*
import java.util.PriorityQueue
import com.grappenmaker.aoc.ksp.PuzzleEntry

@PuzzleEntry
fun PuzzleSet.day12() = puzzle(day = 12) {
    val gs = hashMapOf<Char, GridLike<Char>>()
    val mundane = hashMapOf<Char, GridLike<Char>>()

    for (part in input.split("\n\n\n")) {
        val parts = part.split("\n\n")
        val name = parts.first().substringAfter('"').substringBefore('"').single()
        val [g1, g2] = parts.drop(1).map { it.lines().asCharGrid() }
        gs[name] = g1
        mundane[name] = g2
    }

    val w = gs.values.first().width
    val h = gs.values.first().height

    fun Direction.toPt() = when (this) {
        Direction.UP -> Point(w / 2, 0)
        Direction.RIGHT -> Point(w - 1, h / 2)
        Direction.DOWN -> Point(w / 2, h - 1)
        Direction.LEFT -> Point(0, h / 2)
    }

    val memo = hashMapOf<Char, MutableMap<Direction, MutableMap<Direction, Long>>>()
    val memo2 = hashMapOf<Char, MutableMap<Direction, MutableMap<Direction, MutableMap<Int, Long>>>>()

    fun sp(name: Char, entry: Direction, exit: Direction): Long {
        if (entry == exit) error("")

        val nm = memo.getOrPut(name) { hashMapOf() }
        val em = nm.getOrPut(entry) { hashMapOf() }
        if (exit in em) return em.getValue(exit)

        val grid = mundane.getValue(name)
        val start = entry.toPt()
        val end = exit.toPt()

        val res = astar(
            start, isEnd = { it == end }, neighbors = { pt ->
                buildList {
                    with(grid) {
                        for (neigh in pt.adjacentSides()) {
                            if (grid[neigh] == '#') continue
                            add(neigh)
                        }
                    }
                }
            },
            findCost = { 1 },
            heuristic = { it manhattanDistanceTo end })?.cost?.toLong() ?: (Long.MAX_VALUE / 4)

        em[exit] = res
        return res
    }

    data class State(val point: Point, val going: Direction)
    data class AstarNode<T>(val curr: T, val d: Long, val heur: Int)

    fun recurse(depth: Int, name: Char, entry: Direction, exit: Direction): Long {
        if (depth == 0) return sp(name, entry, exit)

        val nm = memo2.getOrPut(name) { hashMapOf() }
        val em = nm.getOrPut(entry) { hashMapOf() }
        val em2 = em.getOrPut(exit) { hashMapOf() }
        if (depth in em2) return em2.getValue(depth)

        fun Point.heur() = when (exit) {
            Direction.UP -> y
            Direction.RIGHT -> w - 1 - x
            Direction.DOWN -> h - 1 - y
            Direction.LEFT -> x
        }

        val grid = gs.getValue(name)
        val dist = hashMapOf<State, Long>()
        val queue = PriorityQueue<AstarNode<State>>(compareBy { it.d + it.heur })

        val start = entry.toPt()
        val end = exit.toPt()

        val state = State(start, -entry)
        dist[state] = 0L
        queue.add(AstarNode(state, 0, start.heur()))

        var best = 999999999999999L

        queue.drain { [current, currentCost] ->
            if (currentCost + current.point.heur() >= best) return@drain
            if (current.point == end) {
                best = minOf(best, currentCost + recurse(depth - 1, grid[current.point], -current.going, exit))
            }

            val [pt, going] = current

            with(grid) {
                for (neigh in pt.adjacentSides()) {
                    if (grid[neigh] == '#') continue

                    val dir = (neigh - pt).asDirection()
                    if (-going == dir) continue

                    val ns = State(neigh, dir)
                    val nd = currentCost + recurse(depth - 1, grid[pt], -going, dir) + 1
                    if (nd >= (dist[ns] ?: Long.MAX_VALUE)) continue

                    dist[ns] = nd
                    queue.offer(AstarNode(ns, nd, neigh.heur()))
                }
            }
        }

        em2[depth] = best
        return best
    }

    partOne = recurse(9, 'T', Direction.LEFT, Direction.RIGHT)
}