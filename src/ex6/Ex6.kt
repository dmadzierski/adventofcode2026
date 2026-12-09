package ex6

import java.io.File


fun main() {
    val lines = File("input/ex6/ex6.txt").useLines { lines -> lines.toList() }
    val adj = mutableMapOf<Int, MutableList<Int>>()
    for (line in lines) {
        val values = line.split("-")
        val source = values[0].toInt()
        val targets = values[1].split(',').map(String::toInt)
        adj.getOrPut(source) { mutableListOf() }.addAll(targets)
        for (target in targets) adj.getOrPut(target) { mutableListOf() }.add(source)
    }
    println(findCenter(adj))
}

fun findCenter(adj: MutableMap<Int, MutableList<Int>>): Int {
    val totalDistance = mutableMapOf<Int, Int>()
    for (start in adj.keys) {
        val dist = mutableMapOf(start to 0)
        val visited = mutableSetOf<Int>()
        val queue = ArrayDeque<Int>()
        var ecc = 0
        var max = 0

        queue.add(start)

        while (queue.isNotEmpty()) {
            val u = queue.removeFirst()
            val targets = adj[u]!!
            for (target in targets) {
                if (target in visited) continue
                queue.add(target)
                dist[target] = dist.getValue(u) + 1
                ecc = maxOf(ecc, dist.getValue(u))
                visited.add(target)
            }
            max = maxOf(max, dist[u]!!)
        }
        totalDistance[start] = ecc

    }
    return totalDistance.entries.minBy { it.value }.key
}