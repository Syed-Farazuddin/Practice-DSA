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
 * Example 1:
 *   Input:  board = [["5","3",".",".","7",".",".",".","."],["6",".",".","1","9","5",".",".","."],[".","9","8",".",".",".",".","6","."],["8",".",".",".","6",".",".",".","3"],["4",".",".","8",".","3",".",".","1"],["7",".",".",".","2",".",".",".","6"],[".","6",".",".",".",".","2","8","."],[".",".",".","4","1","9",".",".","5"],[".",".",".",".","8",".",".","7","9"]]
 *   Output: ["534678912","672195348","198342567","859761423","426853791","713924856","961537284","287419635","345286179"]
 *   Why:    The unique way to fill every row, column and 3 x 3 box with 1-9.
 *
 * Constraints:
 *   - board is 9 x 9
 *   - cells are '1'-'9' or '.'
 *   - the puzzle has exactly one solution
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
            char[][] board = grid("53..7....", "6..195...", ".98....6.", "8...6...3", "4..8.3..1", "7...2...6", ".6....28.", "...419..5", "....8..79");
            s.solveSudoku(board);
            return board;
        }, grid("534678912", "672195348", "198342567", "859761423", "426853791", "713924856", "961537284", "287419635", "345286179"), "classic puzzle");
        check(() -> {
            char[][] board = grid("534678912", "672195348", "198342567", "859761423", "426853791", "713924856", "961537284", "287419635", "345286179");
            s.solveSudoku(board);
            return board;
        }, grid("534678912", "672195348", "198342567", "859761423", "426853791", "713924856", "961537284", "287419635", "345286179"), "already solved: leave it alone");
        check(() -> {
            char[][] board = grid(".34678912", "672195348", "198342567", "859761423", "426853791", "713924856", "961537284", "287419635", "345286179");
            s.solveSudoku(board);
            return board;
        }, grid("534678912", "672195348", "198342567", "859761423", "426853791", "713924856", "961537284", "287419635", "345286179"), "one empty cell");
        check(() -> {
            char[][] board = grid("53467891.", "67219534.", "19834256.", "85976142.", "42685379.", "71392485.", "96153728.", "28741963.", "34528617.");
            s.solveSudoku(board);
            return board;
        }, grid("534678912", "672195348", "198342567", "859761423", "426853791", "713924856", "961537284", "287419635", "345286179"), "last column empty");
        check(() -> {
            char[][] board = grid("..9748...", "7........", ".2.1.9...", "..7...24.", ".64.1.59.", ".98...3..", "...8.3.2.", "........6", "...2759..");
            s.solveSudoku(board);
            return board;
        }, grid("519748632", "783652419", "426139875", "357986241", "264317598", "198524367", "975863124", "832491756", "641275983"), "medium puzzle");
        check(() -> {
            char[][] board = grid("8........", "..36.....", ".7..9.2..", ".5...7...", "....457..", "...1...3.", "..1....68", "..85...1.", ".9....4..");
            s.solveSudoku(board);
            return board;
        }, grid("812753649", "943682175", "675491283", "154237896", "369845721", "287169534", "521974368", "438526917", "796318452"), "'world's hardest' puzzle (needs good pruning)");
        summary();
    }
}
