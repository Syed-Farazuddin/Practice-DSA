package solve.day12;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 12 · Q5 · Swim in Rising Water · Hard
 * https://leetcode.com/problems/swim-in-rising-water/
 *
 * At time t you can swim through any cell with height <= t. Return the earliest time you can get
 * from top-left to bottom-right.
 *
 * Hint (only after 25 min stuck): Dijkstra on "max height so far", or binary search on t + BFS, or
 * Union-Find adding cells by height.
 */
public class Q5_SwimInRisingWater {

    public int swimInWater(int[][] grid) {
        // TODO
        return 0;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q5_SwimInRisingWater();
        check(() -> s.swimInWater(new int[][] {{0, 2}, {1, 3}}), 3, "2 x 2");
        check(() -> s.swimInWater(new int[][] {{0, 1, 2, 3, 4}, {24, 23, 22, 21, 5}, {12, 13, 14, 15, 16},
                {11, 17, 18, 19, 20}, {10, 9, 8, 7, 6}}), 16, "spiral");
        summary();
    }
}
