package solve.day11;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 11 · Q1 · Shortest Path in Binary Matrix · Medium
 * https://leetcode.com/problems/shortest-path-in-binary-matrix/
 *
 * Return the length (in cells) of the shortest path of 0s from top-left to bottom-right, moving in
 * 8 directions, or -1 if none exists.
 *
 * Example 1:
 *   Input:  grid = [[0,1],[1,0]]
 *   Output: 2
 *   Why:    (0,0) → (1,1) diagonally: 2 cells.
 *
 * Example 2:
 *   Input:  grid = [[1,0,0],[1,1,0],[1,1,0]]
 *   Output: -1
 *   Why:    The top-left cell is 1, so there is no path.
 *
 * Constraints:
 *   - n == grid.length == grid[i].length
 *   - 1 <= n <= 100
 *   - grid[i][j] is 0 or 1
 *
 * Hint (only after 25 min stuck): Unweighted shortest path = plain BFS.
 */
public class Q1_ShortestPathInBinaryMatrix {

    public int shortestPathBinaryMatrix(int[][] grid) {
        // TODO
        return 0;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q1_ShortestPathInBinaryMatrix();
        check(() -> s.shortestPathBinaryMatrix(new int[][] {{0, 1}, {1, 0}}), 2, "diagonal");
        check(() -> s.shortestPathBinaryMatrix(new int[][] {{0, 0, 0}, {1, 1, 0}, {1, 1, 0}}), 4, "around the wall");
        check(() -> s.shortestPathBinaryMatrix(new int[][] {{1, 0, 0}, {1, 1, 0}, {1, 1, 0}}), -1, "start blocked");
        check(() -> s.shortestPathBinaryMatrix(new int[][] {{0}}), 1, "1 x 1 open → 1");
        check(() -> s.shortestPathBinaryMatrix(new int[][] {{1}}), -1, "1 x 1 blocked");
        check(() -> s.shortestPathBinaryMatrix(new int[][] {{0, 0}, {0, 1}}), -1, "end blocked");
        check(() -> s.shortestPathBinaryMatrix(new int[][] {{0, 0}, {0, 0}}), 2, "2 x 2 open");
        check(() -> s.shortestPathBinaryMatrix(new int[][] {{0, 1, 1}, {1, 1, 1}, {1, 1, 0}}), -1, "no route");
        check(() -> s.shortestPathBinaryMatrix(new int[][] {{0, 1, 0, 0}, {0, 1, 0, 1}, {0, 1, 0, 1}, {1, 0, 1, 0}}),
                6, "zig-zag with diagonals");
        check(() -> s.shortestPathBinaryMatrix(new int[][] {{0, 0, 0, 0, 0}, {1, 1, 1, 1, 0}, {0, 0, 0, 0, 0}, {0, 1, 1, 1, 1}, {0, 0, 0, 0, 0}}),
                13, "snake 5 x 5");
        check(() -> s.shortestPathBinaryMatrix(filledGrid(100, 100, 0)), 100, "100 x 100 open → 100");
        summary();
    }
}
