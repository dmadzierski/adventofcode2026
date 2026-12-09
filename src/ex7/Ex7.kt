package ex7

import java.io.File

class Ex7 {

    companion object {
        @JvmStatic
        fun main(args: Array<String>) {
            val lines = File("input/ex7/ex7.txt").useLines { lines -> lines.toList().associate { val (key, value) = it.split(" is ")
                key to value }.toMutableMap() }
            val shovelFinder = ShovelFinder(lines)
            print(shovelFinder.findShovel())
        }
    }
}

class ShovelFinder(val instructions: Map<String, String>){
    fun findShovel():Pair<Int, Int> {
        return findValue("SHOVEL")
    }

    fun findValue(pointName: String):Pair<Int, Int> {
        val instruction = this.instructions.getValue(pointName)
        val at = "at (\\d+),(\\d+)".toRegex()
        val rel = "([+-]\\d+),([+-]\\d+) from (\\w+)".toRegex()
        val between = "between (\\w+) and (\\w+)".toRegex()
        var res = Pair(0, 0)
        at.matchEntire(instruction)?.destructured?.let { (x, y) ->
            res =  Pair(x.toInt(), y.toInt())
        }
        rel.matchEntire(instruction)?.destructured?.let { (dx, dy, from) ->
            val fromPosition = findValue(from)
            res = Pair(fromPosition.first + dx.toInt(), fromPosition.second + dy.toInt())
        }
        between.matchEntire(instruction)?.destructured?.let { (a, b) ->
                val aPosition = findValue(a)
                val bPosition = findValue(b)
                res =  Pair(((aPosition.first+ bPosition.first)/2),((aPosition.second+ bPosition.second)/2))
        }
        return res
    }
}