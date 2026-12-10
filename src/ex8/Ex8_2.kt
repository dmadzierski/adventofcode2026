import java.io.File

class Ex8_2{
    companion object {
        @JvmStatic
        fun main(args: Array<String>) {
            val lines = File("input/ex8/ex8.txt").useLines { lines -> lines.toList()}
            val seed = lines[0].split("Seed: ")[1]
            val passwordStart = 100000000000000+lines[1].split("Password start: ")[1].toLong()
            val passwordLength = lines[2].split("Password length: ")[1].toInt()
            val password = getPassword(seed, passwordLength, passwordStart)
            println("Password: $password")
        }

        fun getPassword(seed: String, passwordLength: Int, passwordStart: Long):String{
            val password = StringBuilder()
            for( i in 0 until passwordLength) {
                password.append(getLetter(seed, passwordStart+i-1))
            }
            return password.toString()
        }
        fun getLetter(seed: String, index: Long): String{
            println(index)
            if(index < seed.length)
                return seed[index.toInt()].toString()
            val countStep = calculateCountStep(seed, index)
            val inStepIndex = index-(seed.length + (1..<countStep).sum())
            return getLetter(seed, (countStep - 1) + ((countStep - 1) - inStepIndex))
        }

        private fun calculateCountStep(seed: String, index: Long): Long {
            var sumStep = seed.length.toLong()
            var countStep = 1L
            while (sumStep < (index + 1 )) {
                sumStep += countStep++
            }
            return countStep - 1
        }
    }
}