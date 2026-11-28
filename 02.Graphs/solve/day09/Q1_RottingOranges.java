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
        summary();
    }
}
