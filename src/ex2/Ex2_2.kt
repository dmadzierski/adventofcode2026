package ex2

import java.io.File

public class Ex2 {
    //  roygbvroygbvroygbvroygbvroygbvroygbvroygbv

    companion object {

        val waypointsOrder = "oygbvr".reversed()

        @JvmStatic
        fun main(args: Array<String>) {
            val counts = (File("input/ex2/ex2.txt").useLines { lines -> lines.toList() }[0])
                .toCharArray().toList().groupingBy { it }.eachCount().toMutableMap()
            var steps = 0
            for (order in waypointsOrder) {
                steps += ((counts[order] ?: 0) * waypointsOrder.length)
                counts.remove(order)
                if (counts.isNotEmpty()) {
                    steps += 5
                    for (toDecrease in waypointsOrder) {
                        if (counts.containsKey(toDecrease)) {
                            counts[toDecrease] =  counts[toDecrease]!! - 1
                            break
                        }
                    }
                }
            }
            println(steps)
        }
    }
}