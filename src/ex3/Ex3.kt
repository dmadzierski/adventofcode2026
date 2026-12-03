import java.io.File

fun main() {
    val trees = File("input/ex3/ex3.txt").useLines { lines -> lines.toList() }.map { it.toCharArray() }
    var squareCount = 0
    for (i in trees.indices) {
        for (j in trees[i].indices) {
            val maxSpace = Math.min(trees.size - i, trees[i].size - j) - 1
            for (k in 1..maxSpace) {
                if (trees[i][j] == '#' && trees[i + k][j] == '#' && trees[i][j + k] == '#' && trees[i+k][j + k] == '#')
                    squareCount++
            }
        }
    }
    print(squareCount)
}