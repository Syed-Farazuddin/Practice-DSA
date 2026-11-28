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
 * Example 1:
 *   Input:  n = 4
 *   Output: 2
 *   Why:    Two solutions.
 *
 * Constraints:
 *   - 1 <= n <= 9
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
        check(() -> s.totalNQueens(2), 0, "n = 2");
        check(() -> s.totalNQueens(3), 0, "n = 3");
        check(() -> s.totalNQueens(5), 10, "n = 5");
        check(() -> s.totalNQueens(6), 4, "n = 6");
        check(() -> s.totalNQueens(7), 40, "n = 7");
        check(() -> s.totalNQueens(8), 92, "n = 8");
        check(() -> s.totalNQueens(9), 352, "n = 9");
        summary();
    }
}
