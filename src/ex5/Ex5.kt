package ex5

import java.io.File

fun main() {
    val buttons = File("input/ex5/ex5.txt").useLines { lines -> lines.toList() }[0].split(' ')
    val maxDepth = 3
    val actions: List<(Int) -> Int> = parseActions(buttons)
    val sum = sumPossibilities(actions, 0, 0, maxDepth)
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

fun sumPossibilities(
    actions: List<(Int) -> Int>, value: Int = 0, depth: Int = 0, maxDepth: Int = 3,
    knownValues: HashSet<Int> = HashSet()
): Int {
    if (maxDepth == depth) {
        return 0
    }
    var sum = 0
    for (action in actions) {
        val currentValue = action(value)
        if (currentValue in 0..999) {
            if (!knownValues.contains(currentValue)) {
                sum += currentValue
                println("Added $currentValue")
                knownValues.add(currentValue)
            }
            sum += sumPossibilities(actions, currentValue, depth + 1, maxDepth, knownValues)
        }
    }
    println("Zwracam $sum")
    return sum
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


