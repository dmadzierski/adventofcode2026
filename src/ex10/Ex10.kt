package ex10

import java.io.File

class Ex10 {
    companion object {
        @JvmStatic
        fun main(args: Array<String>) {

            val lines = File("input/ex10/ex10.txt").useLines { lines -> lines.toList() }
            val maps = mutableListOf<MutableList<String>>(ArrayList())
            for (line in lines) {
                if (line.isEmpty()) maps.add(ArrayList())
                maps.last().add(line)
            }
            var result = 1L
            for (i in maps.map { Map(it).backRobotsToShelter() }) {
                result = result * i
            }
            println(result)
        }
    }
}

class Map(val map: MutableList<String>) {
    fun backRobotsToShelter(): Int {
        val robotsCoords = findRobots()
        var sum = 0
        for (robot in robotsCoords) {
            val distance = findBestWayToShelter(robot)
            println(distance)
            sum += distance
        }
        return sum
    }

    private fun findBestWayToShelter(robot: Pair<Int, Int>): Int {
        return findBestWayToShelter(robot, mutableListOf(), 0)
    }

    private fun findBestWayToShelter(robot: Pair<Int, Int>, visited: MutableList<Pair<Int, Int>>, distance: Int): Int {
        val (y, x) = robot
        if(map[y][x] == 'S')
            return distance
        val currentDistance = distance + 1
        visited.add(robot)
        val up = Pair(y + 1, x)
        val right = Pair(y, x + 1)
        val down = Pair(y - 1, x)
        val left = Pair(y, x - 1)
        val canWalkUp = canWalk(up, visited)
        val canWalkRight = canWalk(right, visited)
        val canWalkDown = canWalk(down, visited)
        val canWalkLeft = canWalk(left, visited)
        var upDistance = Integer.MAX_VALUE
        var rightDistance = Integer.MAX_VALUE
        var downDistance = Integer.MAX_VALUE
        var leftDistance = Integer.MAX_VALUE
        if (canWalkUp) upDistance = findBestWayToShelter(up, visited, currentDistance)
        if (canWalkRight) rightDistance = findBestWayToShelter(right, visited, currentDistance)
        if (canWalkDown) downDistance = findBestWayToShelter(down, visited, currentDistance)
        if (canWalkLeft) leftDistance = findBestWayToShelter(left, visited, currentDistance)
        if (!canWalkUp && !canWalkRight && !canWalkDown && !canWalkLeft) return Integer.MAX_VALUE
        return listOf(upDistance, rightDistance, downDistance, leftDistance).min()
    }

    private fun canWalk(
        coord: Pair<Int, Int>, visited: MutableList<Pair<Int, Int>>
    ): Boolean = isPath(coord) && !visited.contains(coord)

    private fun isPath(coord: Pair<Int, Int>): Boolean {
        return map[coord.first][coord.second] == '.' || map[coord.first][coord.second] == 'S'
    }

    private fun findRobots(): List<Pair<Int, Int>> {
        val array = mutableListOf<Pair<Int, Int>>()
        for (y in map.indices) for (x in map[y].indices) if (map[y][x] == '@') array.add(Pair(y, x))
        return array
    }

}