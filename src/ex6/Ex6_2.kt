package ex6

import java.io.File
import java.util.PriorityQueue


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
    val grid = Grid()
    grid.buildGrid(adj)
    val search2016Result = grid.findValue(2026, Pair(47, 30), Pair(29, 59), Pair(56, 35))
    println(search2016Result)
}



class Grid {
    val grid: MutableList<MutableList<Int>> = MutableList(41) { MutableList(41) { 0 } }

    fun buildGrid(adj: Map<Int, List<Int>>) {
        val queue = PriorityQueue<Pair<Int, Int>>(compareBy { it.second })
        val visited = mutableSetOf<Int>()

        val first = adj.entries.filter { it.value.size == 2 }.first()

        visited.add(first.key)
        queue.addAll(first.value.map { Pair(it,adj[it]!!.size) })
        setValue(Pair(0,0), first.key)
        val secondValue = queue.poll().first
        setValue(Pair(0,1), secondValue)
        visited.add(secondValue)
        queue.addAll(adj[secondValue]!!.map { Pair(it,adj[it]!!.size) })
        val waiting = mutableSetOf<Int>()


        while (queue.isNotEmpty()) {
            val v = queue.poll().first
            if(v in visited) continue
            val placedNeighbors = adj[v]!!.filter { it in visited }.map { getNullNeighbours(it).toSet() }.reduce { acc, s -> acc intersect s }
            if(placedNeighbors.size == 1){
                setIfEmpty(placedNeighbors.first(), v)
                queue.addAll(adj[v]!!.filter { it !in visited }.map { Pair(it,adj[it]!!.size) })
                visited.add(v)
                queue.addAll(waiting.map { Pair(it, adj[it]!!.size) })
                waiting.clear()
            }else{
                waiting.add(v)
            }
        }


    }

    fun getValue(coords: Pair<Int, Int>): Int {
        return grid[coords.first][coords.second]
    }

    fun setValue(coords: Pair<Int, Int>, value: Int) {
        grid[coords.first][coords.second] = value
    }

    fun setIfEmpty(coords: Pair<Int, Int>, value: Int): Boolean {
        if (isEmpty(coords)) {
            setValue(coords, value)
            return true
        }
        return false
    }

    fun isEmpty(coords: Pair<Int, Int>): Boolean {
        return grid[coords.first][coords.second] == 0
    }

    fun findValue(search: Int, coord1: Pair<Int, Int>, coord2: Pair<Int, Int>, coord3: Pair<Int, Int>): Pair<Int, Int> {

        val expectedVecAB = Pair(coord1.first - coord2.first, coord1.second - coord2.second)
        val expectedVecAC = Pair(coord1.first - coord3.first, coord1.second - coord3.second)

        val currentCoord1 = coordsOf(1)
        val currentCoord2 = coordsOf(2)
        val currentCoord3 = coordsOf(3)
        val currentVecAB = Pair(currentCoord1.first - currentCoord2.first, currentCoord1.second - currentCoord2.second)
        val currentVecAC = Pair(currentCoord1.first - currentCoord3.first, currentCoord1.second - currentCoord3.second)

        var transformVariant = -1
        var scale = 0
        for(i in 0..7){
            val tranformedCurrectVecAB = transform(i, currentVecAB)
            val tranformedCurrectVecAC = transform(i, currentVecAC)
            val scaleTest = when {
                tranformedCurrectVecAB.first != 0 -> expectedVecAB.first / tranformedCurrectVecAB.first
                tranformedCurrectVecAB.second != 0 -> expectedVecAB.second / tranformedCurrectVecAB.second
                else -> continue
            }
            val isOkAB = Pair(tranformedCurrectVecAB.first * scaleTest, tranformedCurrectVecAB.second * scaleTest ) == expectedVecAB
            val isOkAC = Pair(tranformedCurrectVecAC.first * scaleTest, tranformedCurrectVecAC.second * scaleTest ) == expectedVecAC
            if(isOkAB && isOkAC){
                transformVariant = i
                scale=scaleTest
            }
        }

        val firstCoordTransform = transform(transformVariant, currentCoord1)
        val offset = Pair(coord1.first - scale * firstCoordTransform.first, coord1.second - scale * firstCoordTransform.second)

        val t = transform(transformVariant, coordsOf(search))
        return Pair(offset.first + scale * t.first, offset.second + scale * t.second)
    }

    fun transform(i: Int, p: Pair<Int, Int>): Pair<Int, Int> {
        val (a, b) = p
        return when (i) {
            0 -> Pair( a,  b)
            1 -> Pair(-b,  a)
            2 -> Pair(-a, -b)
            3 -> Pair( b, -a)
            4 -> Pair( b,  a)
            5 -> Pair(-a,  b)
            6 -> Pair(-b, -a)
            7 -> Pair( a, -b)
            else -> error("zła transformacja $i")
        }
    }

    fun coordsOf(value: Int): Pair<Int, Int> {
        for (y in grid.indices) {
            for (x in grid[y].indices) {
                if (grid[y][x] == value) {
                    return Pair(y, x)
                }
            }
        }
        return Pair(-1, -1)
    }

    fun getNullNeighbours(value: Int): List<Pair<Int, Int>> {
        val (y, x) = coordsOf(value)
        return listOf(
            Pair(y + 1, x),
            Pair(y - 1, x),
            Pair(y, x + 1),
            Pair(y, x - 1),
        ).filter { inBounds(it) && isEmpty(it) }
    }

    fun inBounds(coords: Pair<Int, Int>): Boolean {
        val (y, x) = coords
        return y in grid.indices && x in grid[y].indices
    }

    fun print() {
        for (row in grid) {
            println(row.joinToString("") { it.toString().padStart(5) })
        }
    }
}