package solve.day16;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 16 · Q3 · Sudoku Solver · Hard
 * https://leetcode.com/problems/sudoku-solver/
 *
 * Fill the empty cells ('.') of the board so it becomes a valid Sudoku. Modify board in place.
 *
 * Hint (only after 25 min stuck): Find the next empty cell, try 1-9 where valid, recurse, undo on
 * failure. Return true as soon as solved.
 */
public class Q3_SudokuSolver {

    public void solveSudoku(char[][] board) {
        // TODO
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q3_SudokuSolver();
        check(() -> {
            char[][] board = grid("53..7....", "6..195...", ".98....6.", "8...6...3", "4..8.3..1",
                    "7...2...6", ".6....28.", "...419..5", "....8..79");
            s.solveSudoku(board);
            return board;
        }, grid("534678912", "672195348", "198342567", "859761423", "426853791",
                "713924856", "961537284", "287419635", "345286179"), "classic puzzle");
        summary();
    }
}
