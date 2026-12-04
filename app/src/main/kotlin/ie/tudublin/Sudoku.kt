package ie.tudublin

/**
 * Backtracking sudoku solver, based on the Rosetta Code Kotlin version.
 * Contains no I/O: App.kt reads and prints boards.
 *
 * @param rows 9 strings of 9 characters each, using 1-9 for givens and 0 or . for blanks.
 */
class Sudoku(rows: List<String>, private val maxIterations: Long = 2_000_000) {
    private val grid = IntArray(81)
    private var solved = false

    /** Number of placement attempts made by the last call to solve(). */
    var iterations = 0L
        private set

    init {
        require(rows.size == 9) { "Board must have 9 rows, found ${rows.size}" }
        for ((y, row) in rows.withIndex()) {
            require(row.length == 9) { "Row ${y + 1} must have 9 characters, found ${row.length}" }
            for ((x, c) in row.withIndex()) {
                grid[y * 9 + x] = when (c) {
                    in '1'..'9' -> c - '0'
                    '0', '.' -> 0
                    else -> throw IllegalArgumentException("Invalid character '$c' in row ${y + 1}")
                }
            }
        }
    }

    /** Returns true if a solution was found, false if the board is unsolvable or the iteration limit was hit. */
    fun solve(): Boolean {
        solved = false
        iterations = 0
        if (!givensAreValid()) return false
        placeNumber(0)
        return solved
    }

    /** The current board as 9 rows of 9 digits (0 = blank). */
    fun board(): List<List<Int>> = (0 until 9).map { y -> (0 until 9).map { x -> grid[y * 9 + x] } }

    private fun placeNumber(pos: Int) {
        if (solved || iterations > maxIterations) return
        if (pos == 81) {
            solved = true
            return
        }
        if (grid[pos] > 0) {
            placeNumber(pos + 1)
            return
        }
        for (n in 1..9) {
            iterations++
            if (iterations > maxIterations) return
            if (isValid(n, pos % 9, pos / 9)) {
                grid[pos] = n
                placeNumber(pos + 1)
                if (solved) return
                grid[pos] = 0
            }
        }
    }

    private fun isValid(v: Int, x: Int, y: Int): Boolean {
        for (i in 0 until 9) {
            if (grid[y * 9 + i] == v || grid[i * 9 + x] == v) return false
        }
        val startX = (x / 3) * 3
        val startY = (y / 3) * 3
        for (i in startY until startY + 3) {
            for (j in startX until startX + 3) {
                if (grid[i * 9 + j] == v) return false
            }
        }
        return true
    }

    /** Rejects boards whose givens already break a rule (e.g. two 5s in a row). */
    private fun givensAreValid(): Boolean {
        for (pos in 0 until 81) {
            val v = grid[pos]
            if (v == 0) continue
            grid[pos] = 0
            val ok = isValid(v, pos % 9, pos / 9)
            grid[pos] = v
            if (!ok) return false
        }
        return true
    }
}
