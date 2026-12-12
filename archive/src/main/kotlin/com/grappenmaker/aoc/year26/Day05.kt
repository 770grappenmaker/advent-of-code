package com.grappenmaker.aoc.year26

import com.grappenmaker.aoc.*
import com.grappenmaker.aoc.ksp.PuzzleEntry

@PuzzleEntry
fun PuzzleSet.day05() = puzzle(day = 5) {
    val buts = input.split(" ")

    fun Set<String>.solve() = mapNotNullTo(hashSetOf()) { it.removePrefix("0").toIntOrNull() }.sum()
    fun recurse(soFar: String = "0", depth: Int = 0, maxDepth: Int, ans: HashSet<String> = hashSetOf()): Set<String> {
        if (maxDepth in 1..<depth) return ans
        if (!ans.add(soFar) && maxDepth < 0) return ans

        for (l in buts) {
            var prog = soFar
            val insn = l.drop(1).dropLast(1)

            when {
                insn.length == 1 -> prog += insn
                insn[0] == '*' -> prog = (prog.toInt() * insn[1].digitToInt()).toString()
                insn[0] == '/' -> prog = (prog.toInt() / insn[1].digitToInt()).toString()
                insn == "oct" -> prog = prog.toInt().toString(8)
                insn == "bksp" -> {
                    prog = prog.dropLast(1)
                    if (prog.isEmpty()) prog = "0"
                }

                else -> prog = prog.replace(insn[0], insn[3])
            }

            if (prog.length > 4) continue
            recurse(prog, depth + 1, maxDepth, ans)
        }

        return ans
    }

    partOne = recurse(maxDepth = 3).solve()
    partTwo = recurse(maxDepth = -1).solve()
}