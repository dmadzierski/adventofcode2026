package ex5

import java.io.File

class Ex5_2 {

    companion object {
        @JvmStatic
        fun main(args: Array<String>) {
            val buttons = File("input/ex5/ex5.txt").useLines { lines -> lines.toList() }[0].split(' ')
            val actions: List<(Int) -> Int> = parseActions(buttons)
            val sum = findPossibilities(actions, 0).sum()
            println(sum)
        }

        fun parseActions(buttons: List<String>): List<(Int) -> Int> {
            return buttons.map { rawButton ->
                val content = rawButton.removeSurrounding("[", "]")
                when {
                    content == "oct" -> { value -> toOctal(value) }
                    content == "bksp" -> { value -> removeLast(value) }
                    content.startsWith("*") -> { value -> multiply(value, content.drop(1).toInt()) }
                    content.startsWith("/") -> { value -> divide(value, content.drop(1).toInt()) }
                    content.contains("->") -> {
                        val (source, target) = content.split("->").map { it.toInt() };
                        { value -> replaceNum(value, source, target) }
                    }

                    content.toIntOrNull() != null -> { value -> writeNum(value, content.toInt()) }
                    else -> throw IllegalArgumentException("nieznana operacja")
                }
            }
        }

        fun findPossibilities(actions: List<(Int) -> Int>, value: Int): Set<Int> {
            val knownValues: HashSet<Int> = HashSet()
            val toCheck = HashSet<Int>()
            toCheck.add(0)
            while (toCheck.isNotEmpty()) {
                for (valueToCheck in HashSet(toCheck)) {
                    println("sprawdzam $valueToCheck")
                    toCheck.clear()
                    for (action in actions) {
                        val currentValue = action(value)
                        if (currentValue in 0..9999 && !knownValues.contains(currentValue)) {
                            println("do sprawdzenia $currentValue")
                            toCheck.add(currentValue)
                        }
                    }
                    knownValues.add(valueToCheck)
                }
            }
            return knownValues
        }

        fun writeNum(value: Int, num: Int): Int {
            return value * 10 + num
        }

        fun multiply(value: Int, num: Int): Int {
            return value * num
        }

        fun divide(value: Int, num: Int): Int {
            return value / num
        }

        fun replaceNum(value: Int, source: Int, target: Int): Int {
            return value.toString().replace(source.toString(), target.toString()).toInt()
        }

        fun toOctal(value: Int): Int {
            return value.toString(8).toInt()
        }

        fun removeLast(value: Int): Int {
            return value / 10
        }
    }
}

