package good_to_practice;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Extra 4 · Minimum Cost to Make at Least One Valid Path in a Grid · Hard
 * https://leetcode.com/problems/minimum-cost-to-make-at-least-one-valid-path-in-a-grid/
 *
 * Each cell points right (1), left (2), down (3) or up (4). Changing a cell's sign costs 1. Return
 * the minimum cost to make a path from top-left to bottom-right.
 *
 * Example 1:
 *   Input:  grid = [[1,1,1,1],[2,2,2,2],[1,1,1,1],[2,2,2,2]]
 *   Output: 3
 *   Why:    Change 3 arrows to point down at the ends of rows 0, 1 and 2.
 *
 * Constraints:
 *   - 1 <= m, n <= 100
 *   - 1 <= grid[i][j] <= 4
 *
 * Hint (only after 25 min stuck): 0-1 BFS: following the arrow costs 0 (push front), any other
 * direction costs 1 (push back).
 */
public class MinimumCostToMakeValidPath {

    public int minCost(int[][] grid) {
        // TODO
        return 0;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new MinimumCostToMakeValidPath();
        check(() -> s.minCost(new int[][] {{1, 1, 1, 1}, {2, 2, 2, 2}, {1, 1, 1, 1}, {2, 2, 2, 2}}), 3, "zig-zag");
        check(() -> s.minCost(new int[][] {{1, 1, 3}, {3, 2, 2}, {1, 1, 4}}), 0, "already valid");
        check(() -> s.minCost(new int[][] {{1, 2}, {4, 3}}), 1, "one change");
        check(() -> s.minCost(new int[][] {{4}}), 0, "1 x 1: already there");
        check(() -> s.minCost(new int[][] {{2, 2, 2}}), 2, "single row pointing the wrong way");
        check(() -> s.minCost(new int[][] {{1, 1, 1}}), 0, "single row pointing right");
        check(() -> s.minCost(new int[][] {{4}, {4}, {4}}), 2, "single column pointing up");
        check(() -> s.minCost(new int[][] {{3}, {3}, {3}}), 0, "single column pointing down");
        check(() -> s.minCost(new int[][] {{2, 2, 2}, {2, 2, 2}}), 3, "everything points left");
        check(() -> s.minCost(new int[][] {{3, 4, 3}, {2, 2, 2}, {2, 1, 1}, {4, 3, 2}, {2, 1, 4}, {2, 4, 1}, {3, 3, 3}, {1, 4, 2}, {2, 2, 1}, {2, 1, 1}, {3, 3, 1}, {4, 1, 4}, {2, 1, 4}, {3, 2, 2}, {3, 3, 1}, {4, 4, 1}, {1, 2, 2}, {1, 1, 1}, {1, 3, 4}, {1, 2, 1}, {2, 2, 4}, {2, 1, 3}, {1, 2, 1}, {4, 3, 2}, {3, 3, 4}, {2, 2, 1}, {3, 4, 3}, {4, 2, 3}, {4, 4, 4}}),
                18, "29 x 3");
        check(() -> s.minCost(randGrid(100, 100, 1, 4, 8)), 75, "100 x 100 random");
        summary();
    }
}
