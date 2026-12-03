package ex2

import java.io.File

//  roygbvroygbvroygbvroygbvroygbvroygbvroygbv
val waypointsOrder = "roygbv"

fun main() {
    val way = ("r" + File("input/ex2/ex2example.txt").useLines { lines -> lines.toList() }[0]).toCharArray()
    var steps = 0
    val distanceBetweenWaypoint = mutableMapOf<Pair<Char, Char>, Int>()
    waypointsOrder.forEach { w1 ->
        waypointsOrder.forEach { w2 ->
            distanceBetweenWaypoint.put(Pair(w1, w2), countDistance(w1, w2))
        }
    }
    for (i in 0..(way.size - 2)) {
        steps += countDistance(way[i], way[i + 1])
    }
    println(steps)
}

fun countDistance(source: Char, target: Char): Int {
    val aIndex = waypointsOrder.toCharArray().indexOf(source)
    val bIndex = waypointsOrder.toCharArray().indexOf(target)
    return if(aIndex == bIndex){
        6
    }
    else if (aIndex < bIndex) {
       bIndex - aIndex
    } else {
        waypointsOrder.length - aIndex + bIndex
    }
}