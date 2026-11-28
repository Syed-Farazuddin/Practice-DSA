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
        summary();
    }
}
