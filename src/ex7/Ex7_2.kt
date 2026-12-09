package ex7

import java.io.File

class Ex7_2 {

    companion object {
        @JvmStatic
        fun main(args: Array<String>) {
            val instructions: MutableMap<String, MutableList<String>> =
                File("input/ex7/ex7.txt").readLines()
                    .groupByTo(
                        mutableMapOf(),
                        { it.substringBefore(" is ") },
                        { it.substringAfter(" is ") }
                    )

            val xFinder = XFinder(instructions)
            print(xFinder.findX())
        }
    }
}

class XFinder(val instructions: MutableMap<String, MutableList<String>>){

    val at = "at (\\d+),(\\d+)".toRegex()
    val rel = "([+-]\\d+),([+-]\\d+) from (\\w+)".toRegex()
    val between = "between (\\w+) and (\\w+)".toRegex()
    val double_distance_through = "double distance from (\\w+) through (\\w+)".toRegex()

    init {
        val keys = instructions.keys.toList()
        for (key in keys) {
            for(instruction in instructions[key]!!) {
                rel.matchEntire(instruction)?.destructured?.let { (dx, dy, from) ->
                    instructions.getOrPut(from) { mutableListOf() }
                        .add("%+d,%+d from %s".format(-dx.toInt(), -dy.toInt(), key))
                }
                between.matchEntire(instruction)?.destructured?.let { (a, b) ->
                    instructions.getOrPut(a) { mutableListOf() }
                        .add("double distance from %s through %s".format(a, key, b))
                    instructions.getOrPut(b) { mutableListOf() }
                        .add("double distance from %s through %s".format(b,key,a))
                }
            }
        }
    }

    fun findX():Pair<Int, Int> {
        return findValue("X")
    }

    fun findValue(pointName: String):Pair<Int, Int> {
        var res = Pair(-1, -1)
        for (instruction in instructions.getValue(pointName) ) {
            at.matchEntire(instruction)?.destructured?.let { (x, y) ->
                res = Pair(x.toInt(), y.toInt())
            }
            rel.matchEntire(instruction)?.destructured?.let { (dx, dy, from) ->
                val fromPosition = findValue(from)
                res = Pair(fromPosition.first + dx.toInt(), fromPosition.second + dy.toInt())
            }
            between.matchEntire(instruction)?.destructured?.let { (a, b) ->
                val aPosition = findValue(a)
                val bPosition = findValue(b)
                res = Pair(((aPosition.first + bPosition.first) / 2), ((aPosition.second + bPosition.second) / 2))
            }
            double_distance_through.matchEntire(instruction)?.destructured?.let { (a, b) ->
                val aPosition = findValue(a)
                val bPosition = findValue(b)
                res = Pair(
                    aPosition.first + (bPosition.first - aPosition.first) * 2,
                    aPosition.second + (bPosition.second - aPosition.second) * 2
                )
            }
            if (res != Pair(-1, -1))break;
        }
        return res
    }
}