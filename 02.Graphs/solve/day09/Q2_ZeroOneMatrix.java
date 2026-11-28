package solve.day09;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 9 · Q2 · 01 Matrix · Medium
 * https://leetcode.com/problems/01-matrix/
 *
 * For every cell, return the distance to the nearest 0 (moving up/down/left/right).
 *
 * Hint (only after 25 min stuck): Multi-source BFS starting from every 0 at once.
 */
public class Q2_ZeroOneMatrix {

    public int[][] updateMatrix(int[][] mat) {
        // TODO
        return mat;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q2_ZeroOneMatrix();
        check(() -> s.updateMatrix(new int[][] {{0, 0, 0}, {0, 1, 0}, {0, 0, 0}}),
                new int[][] {{0, 0, 0}, {0, 1, 0}, {0, 0, 0}}, "one 1 in the middle");
        check(() -> s.updateMatrix(new int[][] {{0, 0, 0}, {0, 1, 0}, {1, 1, 1}}),
                new int[][] {{0, 0, 0}, {0, 1, 0}, {1, 2, 1}}, "bottom row");
        summary();
    }
}
