package ex1

import java.io.File
import java.util.*

fun main() {
    val num = File("input/ex1/ex1.txt").useLines { it.toList() }.map { it.toInt() }
    val heap = PriorityQueue(compareBy<Pair<Int, Int>> { it.second }.reversed())
    num.groupBy { it }.map { (key, values) -> key to values.size }.forEach {
        heap.add(it)
    }
    var sum = 1
    repeat(3) {
        sum *= heap.poll().first
    }
    println(sum)
}
