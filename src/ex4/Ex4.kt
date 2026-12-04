package ex4

import java.io.File

val possibleColors = "roygbv".toCharArray()

fun main() {
    val lines = File("input/ex4/ex4.txt").useLines { lines -> lines.toList() }
    var sum = 0
    for (line in lines) {
        sum += solve(line)
    }
    println(sum)


}

private fun solve(line: String, sequence: String = ""): Int {
    if (sequence.isEmpty()) for (color in possibleColors) solve(line, sequence + color)
    if (match(line, sequence))
        return sequence.length
    else {
        for (color in possibleColors)
            return solve(line, sequence + color)
    }
    return -1
}

private fun match(line: String, sequence: String): Boolean {
    for (step in 0..(line.length / sequence.length) + 1) {
        val shift = step + sequence.length
        for (i in sequence.indices) {

            val currentChar = line[shift + i]
            if (currentChar != '?' && currentChar != sequence[i])
                return false
        }
    }
    return true;
}

