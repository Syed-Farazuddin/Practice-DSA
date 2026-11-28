package solve.day11;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 11 · Q3 · Path With Minimum Effort · Medium
 * https://leetcode.com/problems/path-with-minimum-effort/
 *
 * A path's effort is the largest absolute height difference between two consecutive cells on it.
 * Return the minimum effort to go from top-left to bottom-right.
 *
 * Example 1:
 *   Input:  heights = [[1,2,2],[3,8,2],[5,3,5]]
 *   Output: 2
 *   Why:    The route [1,3,5,3,5] never climbs or drops more than 2.
 *
 * Constraints:
 *   - 1 <= rows, columns <= 100
 *   - 1 <= heights[i][j] <= 10^6
 *
 * Hint (only after 25 min stuck): Dijkstra where a path's cost is the max edge on it, not the sum.
 */
public class Q3_PathWithMinimumEffort {

    public int minimumEffortPath(int[][] heights) {
        // TODO
        return 0;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q3_PathWithMinimumEffort();
        check(() -> s.minimumEffortPath(new int[][] {{1, 2, 2}, {3, 8, 2}, {5, 3, 5}}), 2, "example 1");
        check(() -> s.minimumEffortPath(new int[][] {{1, 2, 3}, {3, 8, 4}, {5, 3, 5}}), 1, "example 2");
        check(() -> s.minimumEffortPath(new int[][] {{1, 2, 1, 1, 1}, {1, 2, 1, 2, 1}, {1, 2, 1, 2, 1}, {1, 2, 1, 2, 1}, {1, 1, 1, 2, 1}}),
                0, "flat path exists");
        check(() -> s.minimumEffortPath(new int[][] {{5}}), 0, "1 x 1 → 0");
        check(() -> s.minimumEffortPath(new int[][] {{1, 10}}), 9, "1 x 2");
        check(() -> s.minimumEffortPath(new int[][] {{1}, {100}, {1}}), 99, "single column must cross the peak");
        check(() -> s.minimumEffortPath(new int[][] {{1, 1000000}}), 999999, "max difference");
        check(() -> s.minimumEffortPath(new int[][] {{3, 3, 3}, {3, 3, 3}}), 0, "all equal");
        check(() -> s.minimumEffortPath(new int[][] {{1, 10, 6, 7, 9, 10, 4, 9}}), 9, "single row");
        check(() -> s.minimumEffortPath(new int[][] {{4, 3, 4, 10, 5, 5, 9, 2}, {10, 8, 2, 10, 9, 7, 5, 6}, {5, 8, 10, 10, 10, 7, 4, 2}, {5, 1, 3, 1, 1, 3, 1, 9}, {6, 4, 10, 6, 10, 9, 4, 6}}),
                5, "5 x 8");
        check(() -> s.minimumEffortPath(randGrid(100, 100, 1, 1000000, 3)), 748729, "100 x 100 random");
        summary();
    }
}
