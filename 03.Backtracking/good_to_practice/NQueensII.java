package good_to_practice;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Extra 3 · N-Queens II · Hard
 * https://leetcode.com/problems/n-queens-ii/
 *
 * Return the number of distinct N-Queens solutions.
 *
 * Hint (only after 25 min stuck): N-Queens that counts instead of building boards. Try bitmasks
 * for the columns and diagonals.
 */
public class NQueensII {

    public int totalNQueens(int n) {
        // TODO
        return 0;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new NQueensII();
        check(() -> s.totalNQueens(4), 2, "n = 4");
        check(() -> s.totalNQueens(1), 1, "n = 1");
        check(() -> s.totalNQueens(8), 92, "n = 8");
        summary();
    }
}
