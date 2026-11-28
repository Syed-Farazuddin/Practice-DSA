package solve.day06;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 6 · Q1 · Maximal Square · Medium
 * https://leetcode.com/problems/maximal-square/
 *
 * In a grid of '0' and '1', return the area of the largest square containing only '1's.
 *
 * Example 1:
 *   Input:  matrix = [["1","0","1","0","0"],["1","0","1","1","1"],["1","1","1","1","1"],["1","0","0","1","0"]]
 *   Output: 4
 *   Why:    The 2 x 2 block of 1s in rows 1-2, columns 2-3 → area 4.
 *
 * Constraints:
 *   - 1 <= m, n <= 300
 *   - matrix[i][j] is '0' or '1'
 *
 * Hint (only after 25 min stuck): side(i, j) = 1 + min(top, left, top-left) when the cell is 1.
 */
public class Q1_MaximalSquare {

    public int maximalSquare(char[][] matrix) {
        // TODO
        return 0;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q1_MaximalSquare();
        check(() -> s.maximalSquare(grid("10100", "10111", "11111", "10010")), 4, "2 x 2 square");
        check(() -> s.maximalSquare(grid("01", "10")), 1, "single cells");
        check(() -> s.maximalSquare(grid("0")), 0, "no 1s");
        check(() -> s.maximalSquare(grid("1")), 1, "one 1");
        check(() -> s.maximalSquare(grid("1111")), 1, "single row of 1s → 1 (not 4)");
        check(() -> s.maximalSquare(grid("1", "1", "1")), 1, "single column of 1s → 1");
        check(() -> s.maximalSquare(grid("11", "11")), 4, "whole grid is a square");
        check(() -> s.maximalSquare(grid("111", "111", "111")), 9, "3 x 3 of 1s → 9");
        check(() -> s.maximalSquare(grid("1110", "1110", "1100")), 4, "3 x 3 broken by one 0");
        check(() -> s.maximalSquare(grid("00000", "00000")), 0, "all zeros");
        check(() -> s.maximalSquare(grid("11110", "11110", "11110", "11110", "00001")), 16, "4 x 4 square");
        check(() -> s.maximalSquare(grid("0111", "1111", "1111", "1110")), 9, "square away from the corner");
        check(() -> s.maximalSquare(grid(Collections.nCopies(300, "1".repeat(300)).toArray(new String[0]))),
                90000, "300 x 300 of 1s (needs O(m·n))");
        summary();
    }
}
