package ex11

import java.io.File


class Ex11 {
    companion object {
        @JvmStatic
        fun main(args: Array<String>) {
            val lines = File("input/ex11/ex11.txt").useLines { lines -> lines.toList() }
            val instructions = lines.map { Instruction.builder(it) }
            var acc = 2026L
            for (instruction in instructions) {
                acc = instruction.count(acc)
            }
            print(acc)
        }
    }

    enum class InstructionType {
        ADD, SUBTRACT
    }

    enum class ConditionType {
        LESS, GREATER, NONE
    }


//acc = acc + 48 if acc < 460
//acc = 1538 - acc
//acc = 2109 - acc if acc > 1055
//acc = acc + 513
//acc = acc + -8 if acc > 1554
//acc = 3937 - acc
//acc = 4773 - acc if acc > 2385
//acc = acc + 1 if acc > 2380
//acc = 4765 - acc if acc < 2382
//acc = acc + -1 if acc < 2384
//acc = 4769 - acc if acc < 2385
//acc = acc + -359

    class Instruction(
        val type: InstructionType, val value: Long, val conditionType: ConditionType, val conditionValue: Long
    ) {
        companion object {
            val REGEX_ADD_WITH_IF_PATTER = Regex("acc = acc \\+ (-?\\d+) if acc ([><]) (-?\\d+)")
            val REGEX_ADD_PATTER = Regex("acc = acc \\+ (-?\\d+)")
            val REGEX_SUBTRACT_WITH_IF_PATTER = Regex("acc = (-?\\d+) - acc if acc ([><]) (-?\\d+)")
            val REGEX_SUBTRACT_PATTER = Regex("acc = (-?\\d+) - acc")
            fun builder(line: String): Instruction {
                REGEX_ADD_WITH_IF_PATTER.matchEntire(line)?.destructured?.let { (x, y, z) ->
                    return Instruction(
                        InstructionType.ADD,
                        x.toLong(),
                        if (y == ">") ConditionType.GREATER else ConditionType.LESS,
                        z.toLong()
                    )
                }
                REGEX_SUBTRACT_WITH_IF_PATTER.matchEntire(line)?.destructured?.let { (x, y, z) ->
                    return Instruction(
                        InstructionType.SUBTRACT,
                        x.toLong(),
                        if (y == ">") ConditionType.GREATER else ConditionType.LESS,
                        z.toLong()
                    )
                }
                REGEX_ADD_PATTER.matchEntire(line)?.destructured?.let { (x) ->
                    return Instruction(
                        InstructionType.ADD, x.toLong(), ConditionType.NONE, 0
                    )
                }
                REGEX_SUBTRACT_PATTER.matchEntire(line)?.destructured?.let { (x) ->
                    return Instruction(
                        InstructionType.SUBTRACT, x.toLong(), ConditionType.NONE, 0
                    )
                }
                throw IllegalStateException("Nieobsługiwany format linii")
            }
        }

        fun count(acc: Long): Long {
            if (canCalc(acc)) {
                when (type) {
                    InstructionType.ADD -> return acc + value
                    InstructionType.SUBTRACT -> return value - acc
                }
            } else return acc
        }

        fun canCalc(acc: Long): Boolean {
            return when (conditionType) {
                ConditionType.LESS -> acc < conditionValue
                ConditionType.GREATER -> acc > conditionValue
                ConditionType.NONE -> true
            }
        }
    }
}