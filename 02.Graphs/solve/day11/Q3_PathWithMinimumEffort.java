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
        check(() -> s.minimumEffortPath(new int[][] {{1, 2, 1, 1, 1}, {1, 2, 1, 2, 1}, {1, 2, 1, 2, 1},
                {1, 2, 1, 2, 1}, {1, 1, 1, 2, 1}}), 0, "flat path exists");
        summary();
    }
}
