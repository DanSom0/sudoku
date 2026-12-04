package ie.tudublin

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test

class SudokuTest {
    private fun parse(rows: List<String>) = rows.map { row -> row.map { it - '0' } }

    @Test
    fun solvesEasyBoard() {
        val sudoku = Sudoku(listOf(
            "530070000", "600195000", "098000060",
            "800060003", "400800001", "700020006",
            "060000280", "000419005", "000080079",
        ))
        val expected = parse(listOf(
            "534678912", "672195348", "198342567",
            "859761423", "426853791", "713924856",
            "961537284", "287419635", "345286179",
        ))
        assertTrue(sudoku.solve())
        assertEquals(expected, sudoku.board())
    }

    @Test
    fun solvesHardBoard() {
        val sudoku = Sudoku(listOf(
            "800000000", "003600000", "070090200",
            "050007000", "000045700", "000100030",
            "001000068", "008500010", "090000400",
        ))
        val expected = parse(listOf(
            "812753649", "943682175", "675491283",
            "154237896", "369845721", "287169534",
            "521974368", "438526917", "796318452",
        ))
        assertTrue(sudoku.solve())
        assertEquals(expected, sudoku.board())
    }

    @Test
    fun reportsUnsolvableBoard() {
        // Row 1 needs a 9 in its last cell, but column 9 already has a 9.
        val sudoku = Sudoku(listOf(
            "123456780", "000000009", "000000000",
            "000000000", "000000000", "000000000",
            "000000000", "000000000", "000000000",
        ))
        assertFalse(sudoku.solve())
    }
}
