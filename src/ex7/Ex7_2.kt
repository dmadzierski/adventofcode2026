package ex7

import java.io.File
import kotlin.math.abs

class Ex7_2 {

    companion object {
        @JvmStatic
        fun main(args: Array<String>) {
            val instructions: List<String> =
                File("input/ex7/ex7.txt").readLines()

            val xFinder = XFinder(instructions)
            print(xFinder.findValue())
        }
    }
}

class XFinder(val instructions: List<String>){

    val at = "(\\w+) is at (\\d+),(\\d+)".toRegex()
    val rel = "(\\w+) is ([+-]\\d+),([+-]\\d+) from (\\w+)".toRegex()
    val between = "(\\w+) is between (\\w+) and (\\w+)".toRegex()

    fun findValue():Pair<Int, Int> {
        val variables = instructions
            .flatMap { line -> "[A-Z]+".toRegex().findAll(line).map { it.value } }
            .distinct()
            .withIndex()
            .associate { (i, name) -> name to i }
        val array = Array(instructions.size) { DoubleArray(variables.size + 2) }
        val xIndex = variables.size
        val yIndex = variables.size + 1
        for((i, instruction) in instructions.withIndex()) {
            at.matchEntire(instruction)?.destructured?.let { (a,b,c) ->
                array[i][variables[a]!!] += 1.0
                array[i][xIndex] += b.toDouble()
                array[i][yIndex] += c.toDouble()
            }
            rel.matchEntire(instruction)?.destructured?.let { (a,dx, dy, b) ->
                array[i][variables[a]!!] += 1.0
                array[i][variables[b]!!] += -1.0
                array[i][xIndex] = dx.toDouble()
                array[i][yIndex] = dy.toDouble()
            }
            between.matchEntire(instruction)?.destructured?.let { (a, b, c) ->
                array[i][variables[a]!!] += 2.0
                array[i][variables[b]!!] += -1.0
                array[i][variables[c]!!] += -1.0

            }
        }
        val eps = 1e-9
        var pivotRow = 0
        for(col in 0..<variables.size){
            val r = (pivotRow until array.size).firstOrNull {abs(array[it][col]) > eps} ?:continue
            val tmp = array[r]; array[r] = array[pivotRow];array[pivotRow] = tmp
            val p = array[pivotRow][col]
            for (j in array[pivotRow].indices) array[pivotRow][j] /= p

            for (i in array.indices) {
                if (i == pivotRow) continue
                val f = array[i][col]
                if (abs(f) < eps) continue
                for (j in array[i].indices) array[i][j] -= f * array[pivotRow][j]
            }
            pivotRow++
        }

        val xCol = variables["X"]!!
        val row = array.first { abs(it[xCol] - 1.0) < eps }
        return Pair(row[xIndex].toInt(), row[yIndex].toInt())
    }

}