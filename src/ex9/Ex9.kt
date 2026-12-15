import java.io.File
import kotlin.collections.toIntArray

class Ex9 {
    companion object {
        @JvmStatic
        fun main(args: Array<String>) {
            val boardArray = File("input/ex9/ex9.txt").useLines { lines ->
                lines.map { line -> line.map { it.toString() }.toMutableList() }.toMutableList()
            }
            val board = Board(boardArray)
            board.fixTraces()
            board.printBoard()
            println(board.count())
        }
    }
}

//    Pair(y,x)

//    Order in IntArray
//      . 0 .
//      3 X 1
//      . 2 .
class Board(val array: MutableList<MutableList<String>>) {

    val tiles = mapOf<String, TilesAttributes>(
        "." to TilesAttributes(intArrayOf(1, 1, 1, 1), 0),
        "#" to TilesAttributes(intArrayOf(0, 0, 0, 0), 0),
        "|" to TilesAttributes(intArrayOf(1, 0, 1, 0), 2),
        "-" to TilesAttributes(intArrayOf(0, 1, 0, 1), 3),
        "F" to TilesAttributes(intArrayOf(0, 1, 1, 0), 5),
        "7" to TilesAttributes(intArrayOf(0, 0, 1, 1), 7),
        "L" to TilesAttributes(intArrayOf(1, 1, 0, 0), 11),
        "J" to TilesAttributes(intArrayOf(1, 0, 0, 1), 13),
    )

    private fun possibleConnections(coord: Pair<Int, Int>): IntArray {
        val (y, x) = coord
        val possibleConnections = intArrayOf(1, 1, 1, 1)
        if (y - 1 < 0 || tiles[getValue(y - 1, x)]?.hasConnection(2) != true) possibleConnections[0] = 0
        if (x + 1 >= array[y].size || tiles[getValue(y, x + 1)]?.hasConnection(3) != true) possibleConnections[1] = 0
        if (y + 1 >= array.size || tiles[getValue(y + 1, x)]?.hasConnection(0) != true) possibleConnections[2] = 0
        if (x - 1 < 0 || tiles[getValue(y, x - 1)]?.hasConnection(1) != true) possibleConnections[3] = 0
        if (possibleConnections[0] == 1 && getValue(y - 1, x) == ".") possibleConnections[0] = 2
        if (possibleConnections[1] == 1 && getValue(y, x + 1) == ".") possibleConnections[1] = 2
        if (possibleConnections[2] == 1 && getValue(y + 1, x) == ".") possibleConnections[2] = 2
        if (possibleConnections[3] == 1 && getValue(y, x - 1) == ".") possibleConnections[3] = 2
        return possibleConnections
    }

    fun fixTraces() {
        var changed = false
        for (y in array.indices) {
            for (x in array[y].indices) {
                val coord = Pair(y, x)
                if (getValue(coord) != ".") continue
                val possibilities = possibleConnections(coord)
                if (possibilities.filter { it == 1 }.count() == 2) {
                    val tileToSet = tiles.filter {
                        possibilities.map { if (it == 1) 1 else 0 }.toIntArray()
                            .contentEquals(it.value.possibleConnection)
                    }.keys.first()
                    setValue(coord, tileToSet)
                    changed = true
                } else if (possibilities.filter { it != 0 }.count() == 2) {
                    val tileToSet = tiles.filter {
                        possibilities.map { if (it == 0) 0 else 1 }.toIntArray()
                            .contentEquals(it.value.possibleConnection)
                    }.keys.first()
                    setValue(coord, tileToSet)
                    changed = true
                }
            }
        }
        if (changed) fixTraces()
    }

    private fun setValue(coord: Pair<Int, Int>, value: String) {
        val (y, x) = coord
        array[y][x] = value
    }

    private fun getValue(y: Int, x: Int): String {
        return array[y][x].toString()
    }

    private fun getValue(coord: Pair<Int, Int>): String {
        val (y, x) = coord
        return array[y][x].toString()
    }

    fun printBoard() {
        println(array.joinToString("\n") { line -> line.toList().joinToString("") })
    }

    fun count(): Long {
        var sum = 0L
        for (y in array.indices) {
            for (x in array[y].indices) {
                sum += tiles[array[y][x]]!!.cost.toLong() * (1 + y + 1000L * x)
            }
        }
        return sum
    }

    class TilesAttributes(val possibleConnection: IntArray, val cost: Int) {
        fun hasConnection(index: Int): Boolean {
            return possibleConnection[index] != 0
        }

    }
}
