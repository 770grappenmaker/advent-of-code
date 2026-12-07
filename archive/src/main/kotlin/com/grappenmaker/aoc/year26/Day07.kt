package com.grappenmaker.aoc.year26

import com.grappenmaker.aoc.*
import com.grappenmaker.aoc.ksp.PuzzleEntry
import java.io.File
import kotlin.io.path.Path
import kotlin.io.path.useLines

// requires z3 in python environment
@PuzzleEntry
fun PuzzleSet.day07() = puzzle(day = 7) {
    val pts = hashMapOf<String, Point>()

    for (l in inputLines) {
        if ("is at" !in l) continue

        val [x, y] = l.substringAfterLast(' ').split(",").map(String::toInt)
        pts[l.substringBefore(' ')] = Point(x, y)
    }

    val need = hashMapOf<String, Set<String>>()
    fun addDep(k: String, v: Set<String>) {
        need[k] = (need[k] ?: emptySet()) + v
    }

    for (l in inputLines) {
        val parts = l.split(" ")
        val n = parts.first()

        if ("is between" in l) {
            val f = parts[3]
            val s = parts[5]
            addDep(n, setOf(f, s))
            addDep(f, setOf(n, s))
            addDep(s, setOf(n, f))
        }

        if ("from" in l) {
            val f = parts.last()
            addDep(n, setOf(f))
            addDep(f, setOf(n))
        }
    }

    val assoc = inputLines.associateBy { it.substringBefore(' ') }

    fun solve(k: String): Point {
        if (k in pts) return pts[k]!!

        val l = assoc[k]!!
        val parts = l.split(" ")
        val n = parts.first()

        if ("is between" in l) {
            val f = parts[3]
            val s = parts[5]
            return ((solve(f) + solve(s)) / 2).also { pts[n] = it }
        }

        if ("from" in l) {
            val f = parts.last()
            val [x, y] = parts[2].split(",").map(String::toInt)
            return (solve(f) + Point(x, y)).also { pts[n] = it }
        }

        error("don't know how to parse")
    }

//    while ("SHOVEL" !in pts) for (l in inputLines) {
//        val parts = l.split(" ")
//        val n = parts.first()
//
//        if ("is between" in l) {
//            val f = parts[3]
//            val s = parts[5]
//            if (f !in pts || s !in pts) continue
//
//            pts[n] = (pts[f]!! + pts[s]!!) / 2
//        }
//
//        if ("from" in l) {
//            val f = parts.last()
//            if (f !in pts) continue
//
//            val [x, y] = parts[2].split(",").map(String::toInt)
//            pts[n] = (pts[f]!! + Point(x, y))
//        }
//    }

    partOne = solve("SHOVEL").let { (x, y) -> "$x,$y" }

    fun resolve(k: String, target: MutableSet<String> = hashSetOf()): MutableSet<String> {
        if (!target.add(k)) return target
        for (kk in need[k] ?: emptySet()) resolve(kk, target)
        return target
    }

    val use = resolve("X")
    var p2 = ""

    var idx = 0
    for (l in inputLines) {
        val parts = l.split(" ")
        val n = parts.first()

        if ("is between" in l) {
            val f = parts[3]
            val s = parts[5]
            if (f !in use && s !in use && n !in use) continue

            p2 += """solver.assert_and_track(vx("$n") * 2 == vx("$f") + vx("$s"), "${n}_x_${idx++}")""" + "\n"
            p2 += """solver.assert_and_track(vy("$n") * 2 == vy("$f") + vy("$s"), "${n}_y_${idx++}")""" + "\n"
        }

        if ("from" in l) {
            val f = parts.last()
            if (f !in use && n !in use) continue

            val [x, y] = parts[2].split(",").map(String::toInt)
            p2 += """solver.assert_and_track(vx("$n") == vx("$f") + $x, "${n}_x_${idx++}")""" + "\n"
            p2 += """solver.assert_and_track(vy("$n") == vy("$f") + $y, "${n}_y_${idx++}")""" + "\n"
        }

        if ("is at" in l) {
            val [x, y] = parts.last().split(",").map(String::toInt)
            p2 += """solver.assert_and_track(vx("$n") == $x, "${n}_x_${idx++}")""" + "\n"
            p2 += """solver.assert_and_track(vy("$n") == $y, "${n}_y_${idx++}")""" + "\n"
        }
    }

    val f = Path("archive/src/main/kotlin/com/grappenmaker/aoc/year26/day07.py")
    val tmp = File.createTempFile("sat", "py").also { it.deleteOnExit() }

    f.useLines { lines ->
        tmp.bufferedWriter().use { writer ->
            for (line in lines) {
                writer.appendLine(if ("CUT_HERE" in line) p2 else line)
            }

            writer.flush()
        }
    }

    partTwo = ProcessBuilder("python3", tmp.canonicalPath)
        .start().inputStream.readAllBytes().decodeToString().trim()
}
