package ie.tudublin

import java.io.File
import kotlin.system.exitProcess

fun printBoard(board: List<List<Int>>) {
    for ((y, row) in board.withIndex()) {
        if (y % 3 == 0 && y > 0) println("------+-------+------")
        val line = row.mapIndexed { x, v ->
            val cell = if (v == 0) "." else v.toString()
            if (x % 3 == 0 && x > 0) "| $cell" else cell
        }
        println(line.joinToString(" "))
    }
    println()
}

fun main(args: Array<String>) {
    if (args.size != 1) {
        System.err.println("Usage: sudoku <board-file>")
        System.err.println("The file must have 9 lines of 9 characters, using 1-9 and 0 or . for blanks.")
        exitProcess(1)
    }

    val file = File(args[0])
    if (!file.isFile) {
        System.err.println("File not found: ${args[0]}")
        exitProcess(1)
    }

    val rows = file.readLines().map { it.trim() }.filter { it.isNotEmpty() }
    val sudoku = try {
        Sudoku(rows)
    } catch (e: IllegalArgumentException) {
        System.err.println("Invalid board: ${e.message}")
        exitProcess(1)
    }

    println("Input board:\n")
    printBoard(sudoku.board())

    if (sudoku.solve()) {
        println("Solution:\n")
        printBoard(sudoku.board())
    } else {
        println("Could not find a solution (gave up after ${sudoku.iterations} iterations).")
        exitProcess(2)
    }
}
