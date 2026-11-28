package solve.day08;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 8 · Q5 · Max Area of Island · Medium
 * https://leetcode.com/problems/max-area-of-island/
 *
 * Return the area (number of cells) of the largest island of 1s, or 0 if there is none.
 *
 * Example 1:
 *   Input:  grid = [[0,0,0,0,0,0,0,0]]
 *   Output: 0
 *   Why:    No 1s at all, so the answer is 0.
 *
 * Example 2:
 *   Input:  grid = [[1,1,0],[1,0,0],[0,0,1]]
 *   Output: 3
 *   Why:    The top-left island has 3 cells; the other has 1.
 *
 * Constraints:
 *   - 1 <= m, n <= 50
 *   - grid[i][j] is 0 or 1
 *
 * Hint (only after 25 min stuck): Make your DFS return the size of the island it just sank.
 */
public class Q5_MaxAreaOfIsland {

    public int maxAreaOfIsland(int[][] grid) {
        // TODO
        return 0;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q5_MaxAreaOfIsland();
        check(() -> s.maxAreaOfIsland(new int[][] {{0, 0, 1, 0, 0, 0, 0, 1, 0, 0, 0, 0, 0}, {0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 0, 0, 0}, {0, 1, 1, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0}, {0, 1, 0, 0, 1, 1, 0, 0, 1, 0, 1, 0, 0}, {0, 1, 0, 0, 1, 1, 0, 0, 1, 1, 1, 0, 0}, {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0}, {0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 0, 0, 0}, {0, 0, 0, 0, 0, 0, 0, 1, 1, 0, 0, 0, 0}}),
                6, "LeetCode example");
        check(() -> s.maxAreaOfIsland(new int[][] {{0, 0, 0, 0, 0, 0, 0, 0}}), 0, "no land");
        check(() -> s.maxAreaOfIsland(new int[][] {{1, 1, 0}, {1, 0, 0}, {0, 0, 1}}), 3, "3 x 3");
        check(() -> s.maxAreaOfIsland(new int[][] {{1}}), 1, "1 x 1 land");
        check(() -> s.maxAreaOfIsland(new int[][] {{0}}), 0, "1 x 1 water");
        check(() -> s.maxAreaOfIsland(new int[][] {{1, 1}, {1, 1}}), 4, "all land");
        check(() -> s.maxAreaOfIsland(new int[][] {{1, 0, 1}, {0, 1, 0}, {1, 0, 1}}), 1, "diagonals do not connect → 1");
        check(() -> s.maxAreaOfIsland(new int[][] {{1, 1, 1, 1, 1}}), 5, "single row");
        check(() -> s.maxAreaOfIsland(new int[][] {{1, 1, 0, 1, 1}, {1, 0, 0, 0, 1}, {0, 0, 1, 0, 0}, {1, 1, 1, 1, 1}}),
                6, "several islands, biggest at the bottom");
        check(() -> s.maxAreaOfIsland(new int[][] {{1, 1, 1}, {1, 0, 1}, {1, 1, 1}}), 8, "ring of 8");
        check(() -> s.maxAreaOfIsland(filledGrid(50, 50, 1)), 2500, "50 x 50 all land → 2500");
        check(() -> s.maxAreaOfIsland(randGrid(50, 50, 0, 1, 77)), 50, "50 x 50 random");
        summary();
    }
}
