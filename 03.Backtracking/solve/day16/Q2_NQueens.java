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
        summary();
    }
}
