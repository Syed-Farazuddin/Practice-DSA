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
            int[][] m = {{1, 1, 1}, {1, 0, 1}, {1, 1, 1}};
            s.setZeroes(m);
            return m;
        }, new int[][] {{1, 0, 1}, {0, 0, 0}, {1, 0, 1}}, "centre zero");
        check(() -> {
            int[][] m = {{0, 1, 2, 0}, {3, 4, 5, 2}, {1, 3, 1, 5}};
            s.setZeroes(m);
            return m;
        }, new int[][] {{0, 0, 0, 0}, {0, 4, 5, 0}, {0, 3, 1, 0}}, "corner zeros");
        summary();
    }
}
