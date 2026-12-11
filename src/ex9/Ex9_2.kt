import java.io.File

class Ex9_2 {
    companion object {
        @JvmStatic
        fun main(args: Array<String>) {
            val lines = File("input/ex9/ex9.txt").useLines { it.toList() }
        }
    }
}
