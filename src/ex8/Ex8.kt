import java.io.File

class Ex8{
    companion object {
        @JvmStatic
        fun main(args: Array<String>) {
            val lines = File("input/ex8/ex8.txt").useLines { lines -> lines.toList()}
            val seed = lines[0].split("Seed: ")[1]
            val passwordStart = lines[1].split("Password start: ")[1].toInt()
            val passwordLength = lines[2].split("Password length: ")[1].toInt()
            val password = getPassword(seed, passwordLength, passwordStart)
            println("Password: $password")
        }

        fun getPassword(seed: String, passwordLength: Int, passwordStart: Int):String{
            var seedBuilder = StringBuilder(seed)
            var step = 1
            while((passwordLength + passwordStart) > seedBuilder.length) {
                println("to append ${seedBuilder.substring(step-1, step*2-1).reversed()}")
                seedBuilder.append(seedBuilder.substring(step-1, step*2-1).reversed())
                println("after append is ${seedBuilder.toString()}")
                step ++
            }
            return seedBuilder.substring(passwordStart-1, passwordStart + passwordLength -1)
        }
    }
}