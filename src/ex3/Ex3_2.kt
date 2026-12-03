import java.io.File

fun main() {
    val trees = File("input/ex3/ex3.txt").useLines { lines -> lines.toList() }.map { it.toCharArray() }
    var squareCount = 0
    for (i in trees.indices) {
        for (j in trees[i].indices) {
            for (l in 1..trees.size) {
                for (m in 0..trees[i].size) {
                    if (l == 0 && m == 0) continue
                    if (j - m < 0) continue
                    if (i + m >= trees.size) continue
                    if (i + m + l >= trees.size) continue
                    if (j + l >= trees[i].size) continue
                    if (i + l - m >= trees[i].size) continue
                    if (trees[i][j] == '#'
                        && trees[i + m][j + l] == '#'
                        && trees[i + m + l][j + l - m] == '#'
                        && trees[i + l][j - m] == '#'
                    ) {
                        println("found new square")
                        println("i:${i}, j:${j}")
                        println("i:${i + m}, j:${j + l}")
                        println("i:${i + m + l}, j:${j + l - m}")
                        println("i:${i + l}, j:${j - m}")
                        squareCount++
                    }
                }
            }
        }
    }
    print(squareCount)
}