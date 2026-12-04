package ex4

import java.io.File

fun main() {
    val lines = File("input/ex4/ex4.txt").useLines { lines -> lines.toList() }
    val line = lines.joinToString(separator = "")
    val res = solve(line)
    println("$line: $res: ${res.length}")
    println(res.length)
}

private fun solve(line: String): String {
    var expectedSequence = CharArray(0)
    while (true) {
        expectedSequence = CharArray(expectedSequence.size + 1) { '?' }
        var ok = true
        lineSectionFor@ for (lineSection in 0..line.length / expectedSequence.size + 1) {
            for (sequenceIndex in 0..<expectedSequence.size) {
                if ((expectedSequence.size * lineSection) + sequenceIndex >= line.length)
                    continue
                if (line[(expectedSequence.size * lineSection) + sequenceIndex].toString() == "?") {
                    continue
                }
                if (expectedSequence[sequenceIndex].toString() != "?" &&
                    line[(expectedSequence.size * lineSection) + sequenceIndex].toString() != expectedSequence[sequenceIndex].toString()
                ) {
                    ok = false
                    break@lineSectionFor
                } else if (expectedSequence[sequenceIndex].toString() == "?" && line[(expectedSequence.size * lineSection) + sequenceIndex].toString() != "?") {
                    expectedSequence[sequenceIndex] = line[(expectedSequence.size * lineSection) + sequenceIndex]
                }
            }
        }
        if (ok) {
            return String(expectedSequence)
        }
        if ((expectedSequence.size + 1) == line.length) return line
    }
}