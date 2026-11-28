package solve.day09;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 9 · Q1 · Rotting Oranges · Medium
 * https://leetcode.com/problems/rotting-oranges/
 *
 * 0 = empty, 1 = fresh orange, 2 = rotten. Every minute, rotten oranges rot their 4 neighbours.
 * Return the minutes until no fresh orange is left, or -1 if that never happens.
 *
 * Example 1:
 *   Input:  grid = [[2,1,1],[1,1,0],[0,1,1]]
 *   Output: 4
 *   Why:    The rot spreads from the top-left corner and reaches the bottom-right orange after 4
 *             minutes.
 *
 * Example 2:
 *   Input:  grid = [[2,1,1],[0,1,1],[1,0,1]]
 *   Output: -1
 *   Why:    The bottom-left orange has no rotten neighbour, ever.
 *
 * Example 3:
 *   Input:  grid = [[0,2]]
 *   Output: 0
 *   Why:    Nothing to rot, so 0 minutes.
 *
 * Constraints:
 *   - 1 <= m, n <= 10
 *   - grid[i][j] is 0, 1 or 2
 *
 * Hint (only after 25 min stuck): Multi-source BFS: put every rotten orange in the queue at time
 * 0, then go level by level.
 */
public class Q1_RottingOranges {

    public int orangesRotting(int[][] grid) {
        // TODO
        return 0;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q1_RottingOranges();
        check(() -> s.orangesRotting(new int[][] {{2, 1, 1}, {1, 1, 0}, {0, 1, 1}}), 4, "4 minutes");
        check(() -> s.orangesRotting(new int[][] {{2, 1, 1}, {0, 1, 1}, {1, 0, 1}}), -1, "one orange is unreachable");
        check(() -> s.orangesRotting(new int[][] {{0, 2}}), 0, "no fresh oranges");
        check(() -> s.orangesRotting(new int[][] {{0}}), 0, "empty cell only → 0");
        check(() -> s.orangesRotting(new int[][] {{1}}), -1, "one fresh orange, nothing rotten → -1");
        check(() -> s.orangesRotting(new int[][] {{2}}), 0, "one rotten orange → 0");
        check(() -> s.orangesRotting(new int[][] {{2, 1}}), 1, "one minute");
        check(() -> s.orangesRotting(new int[][] {{2, 1, 1, 1, 1}}), 4, "a row: one minute per cell");
        check(() -> s.orangesRotting(new int[][] {{2, 1, 1, 1, 2}}), 2, "two sources meet in the middle");
        check(() -> s.orangesRotting(new int[][] {{1, 1, 1}, {1, 2, 1}, {1, 1, 1}}), 2, "rot from the centre");
        check(() -> s.orangesRotting(new int[][] {{2, 0, 1}}), -1, "an empty cell blocks the rot");
        check(() -> s.orangesRotting(new int[][] {{2, 2}, {1, 1}, {0, 0}, {2, 0}}), 1, "[[2,2],[1,1],[0,0],[2,0]] → 1");
        check(() -> s.orangesRotting(new int[][] {{1, 1, 1, 1, 1, 1, 1, 1, 1, 2}, {1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, {1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, {1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, {1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, {1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, {1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, {1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, {1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, {1, 1, 1, 1, 1, 1, 1, 1, 1, 1}}),
                18, "10 x 10, one rotten corner");
        summary();
    }
}
