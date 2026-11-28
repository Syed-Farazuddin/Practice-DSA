package solve.day16;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 16 · Q2 · N-Queens · Hard
 * https://leetcode.com/problems/n-queens/
 *
 * Place n queens on an n x n board so no two attack each other. Return every solution as a list of
 * rows like ".Q..".
 *
 * Example 1:
 *   Input:  n = 4
 *   Output: [[".Q..","...Q","Q...","..Q."],["..Q.","Q...","...Q",".Q.."]]
 *   Why:    The two ways to place 4 non-attacking queens.
 *
 * Example 2:
 *   Input:  n = 1
 *   Output: [["Q"]]
 *   Why:    A single queen on a single square.
 *
 * Constraints:
 *   - 1 <= n <= 9
 *
 * Hint (only after 25 min stuck): One queen per row. Track used columns, used row-col diagonals
 * and used row+col anti-diagonals.
 */
public class Q2_NQueens {

    public List<List<String>> solveNQueens(int n) {
        // TODO
        return new ArrayList<>();
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q2_NQueens();
        checkUnordered(() -> s.solveNQueens(4),
                strLists(new String[][] {{".Q..", "...Q", "Q...", "..Q."}, {"..Q.", "Q...", "...Q", ".Q.."}}), "n = 4");
        checkUnordered(() -> s.solveNQueens(1), strLists(new String[][] {{"Q"}}), "n = 1");
        checkUnordered(() -> s.solveNQueens(2), strLists(new String[][] {}), "n = 2: impossible");
        checkUnordered(() -> s.solveNQueens(3), strLists(new String[][] {}), "n = 3: impossible");
        checkUnordered(() -> s.solveNQueens(5),
                strLists(new String[][] {{"Q....", "..Q..", "....Q", ".Q...", "...Q."}, {"Q....", "...Q.", ".Q...", "....Q", "..Q.."}, {".Q...", "...Q.", "Q....", "..Q..", "....Q"}, {".Q...", "....Q", "..Q..", "Q....", "...Q."}, {"..Q..", "Q....", "...Q.", ".Q...", "....Q"}, {"..Q..", "....Q", ".Q...", "...Q.", "Q...."}, {"...Q.", "Q....", "..Q..", "....Q", ".Q..."}, {"...Q.", ".Q...", "....Q", "..Q..", "Q...."}, {"....Q", ".Q...", "...Q.", "Q....", "..Q.."}, {"....Q", "..Q..", "Q....", "...Q.", ".Q..."}}), "n = 5 → 10 boards");
        checkUnordered(() -> s.solveNQueens(6),
                strLists(new String[][] {{".Q....", "...Q..", ".....Q", "Q.....", "..Q...", "....Q."}, {"..Q...", ".....Q", ".Q....", "....Q.", "Q.....", "...Q.."}, {"...Q..", "Q.....", "....Q.", ".Q....", ".....Q", "..Q..."}, {"....Q.", "..Q...", "Q.....", ".....Q", "...Q..", ".Q...."}}), "n = 6 → 4 boards");
        check(() -> s.solveNQueens(8).size(), 92, "n = 8 → 92 boards");
        check(() -> s.solveNQueens(9).size(), 352, "n = 9 → 352 boards");
        summary();
    }
}
