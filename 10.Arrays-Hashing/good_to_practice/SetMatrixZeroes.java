package good_to_practice;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Extra 3 · Set Matrix Zeroes · Medium
 * https://leetcode.com/problems/set-matrix-zeroes/
 *
 * If a cell is 0, set its whole row and column to 0. In place, ideally O(1) extra space.
 *
 * Example 1:
 *   Input:  matrix = [[1,1,1],[1,0,1],[1,1,1]]
 *   Output: [[1,0,1],[0,0,0],[1,0,1]]
 *   Why:    Row 1 and column 1 become 0.
 *
 * Constraints:
 *   - 1 <= m, n <= 200
 *   - -2^31 <= matrix[i][j] <= 2^31 - 1
 *
 * Hint (only after 25 min stuck): Use the first row and column as markers; remember separately
 * whether they had zeros themselves.
 */
public class SetMatrixZeroes {

    public void setZeroes(int[][] matrix) {
        // TODO
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new SetMatrixZeroes();
        check(() -> {
            int[][] m = new int[][] {{1, 1, 1}, {1, 0, 1}, {1, 1, 1}};
            s.setZeroes(m);
            return m;
        }, new int[][] {{1, 0, 1}, {0, 0, 0}, {1, 0, 1}}, "zero in the middle");
        check(() -> {
            int[][] m = new int[][] {{0, 1, 2, 0}, {3, 4, 5, 2}, {1, 3, 1, 5}};
            s.setZeroes(m);
            return m;
        }, new int[][] {{0, 0, 0, 0}, {0, 4, 5, 0}, {0, 3, 1, 0}}, "zeros in the first row");
        check(() -> {
            int[][] m = new int[][] {{1}};
            s.setZeroes(m);
            return m;
        }, new int[][] {{1}}, "1 x 1 non-zero");
        check(() -> {
            int[][] m = new int[][] {{0}};
            s.setZeroes(m);
            return m;
        }, new int[][] {{0}}, "1 x 1 zero");
        check(() -> {
            int[][] m = new int[][] {{1, 0, 3}};
            s.setZeroes(m);
            return m;
        }, new int[][] {{0, 0, 0}}, "single row");
        check(() -> {
            int[][] m = new int[][] {{1}, {0}, {3}};
            s.setZeroes(m);
            return m;
        }, new int[][] {{0}, {0}, {0}}, "single column");
        check(() -> {
            int[][] m = new int[][] {{1, 2}, {3, 4}};
            s.setZeroes(m);
            return m;
        }, new int[][] {{1, 2}, {3, 4}}, "no zeros: unchanged");
        check(() -> {
            int[][] m = new int[][] {{0, 0}, {0, 0}};
            s.setZeroes(m);
            return m;
        }, new int[][] {{0, 0}, {0, 0}}, "all zeros");
        check(() -> {
            int[][] m = new int[][] {{1, 2, 3}, {4, 5, 6}, {7, 8, 0}};
            s.setZeroes(m);
            return m;
        }, new int[][] {{1, 2, 0}, {4, 5, 0}, {0, 0, 0}}, "zero in the corner");
        check(() -> {
            int[][] m = new int[][] {{1, 1, 1}, {0, 1, 2}};
            s.setZeroes(m);
            return m;
        }, new int[][] {{0, 1, 1}, {0, 0, 0}}, "zero in the first column (the in-place marker trap)");
        check(() -> {
            int[][] m = new int[][] {{-1}, {2}, {3}};
            s.setZeroes(m);
            return m;
        }, new int[][] {{-1}, {2}, {3}}, "negatives, no zeros");
        check(() -> {
            int[][] m = new int[][] {{2147483647, 2}, {-2147483648, 0}};
            s.setZeroes(m);
            return m;
        }, new int[][] {{2147483647, 0}, {0, 0}}, "extreme values");
        check(() -> {
            int[][] m = new int[][] {{1, 2, 3, 4}, {5, 0, 7, 8}, {0, 10, 11, 12}, {13, 14, 15, 0}};
            s.setZeroes(m);
            return m;
        }, new int[][] {{0, 0, 3, 0}, {0, 0, 0, 0}, {0, 0, 0, 0}, {0, 0, 0, 0}}, "three zeros");
        summary();
    }
}
