package good_to_practice;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Extra 6 · Maximal Rectangle · Hard
 * https://leetcode.com/problems/maximal-rectangle/
 *
 * In a grid of '0'/'1', return the area of the largest rectangle containing only '1's.
 *
 * Example 1:
 *   Input:  matrix = [["1","0","1","0","0"],["1","0","1","1","1"],["1","1","1","1","1"],["1","0","0","1","0"]]
 *   Output: 6
 *   Why:    Rows 1-2, columns 2-4: a 2 x 3 block of 1s.
 *
 * Constraints:
 *   - 1 <= rows, cols <= 200
 *   - matrix[i][j] is '0' or '1'
 *
 * Hint (only after 25 min stuck): Each row is the base of a histogram of heights; run Largest
 * Rectangle in Histogram per row.
 */
public class MaximalRectangle {

    public int maximalRectangle(char[][] matrix) {
        // TODO
        return 0;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new MaximalRectangle();
        check(() -> s.maximalRectangle(grid("10100", "10111", "11111", "10010")), 6, "example 1");
        check(() -> s.maximalRectangle(grid("0")), 0, "no 1s");
        check(() -> s.maximalRectangle(grid("1")), 1, "one cell");
        check(() -> s.maximalRectangle(grid("11")), 2, "single row");
        check(() -> s.maximalRectangle(grid("1", "1", "1")), 3, "single column");
        check(() -> s.maximalRectangle(grid("01", "10")), 1, "diagonal 1s");
        check(() -> s.maximalRectangle(grid("111", "111")), 6, "all 1s");
        check(() -> s.maximalRectangle(grid("101", "111", "111")), 6, "bottom 2 x 3");
        check(() -> s.maximalRectangle(grid("0110", "1111", "1111", "0110")), 8, "plus shape");
        check(() -> s.maximalRectangle(grid("1111", "1011", "1111")), 6, "hole in the middle");
        check(() -> s.maximalRectangle(grid("00000", "00000")), 0, "all zeros");
        check(() -> s.maximalRectangle(grid(Collections.nCopies(200, "1".repeat(200)).toArray(new String[0]))),
                40000, "200 x 200 all 1s → 40000");
        summary();
    }
}
