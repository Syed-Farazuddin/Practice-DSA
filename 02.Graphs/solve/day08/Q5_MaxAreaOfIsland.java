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
        check(() -> s.maxAreaOfIsland(new int[][] {
                {0, 0, 1, 0, 0, 0, 0, 1, 0, 0, 0, 0, 0},
                {0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 0, 0, 0},
                {0, 1, 1, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0},
                {0, 1, 0, 0, 1, 1, 0, 0, 1, 0, 1, 0, 0},
                {0, 1, 0, 0, 1, 1, 0, 0, 1, 1, 1, 0, 0},
                {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0},
                {0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 0, 0, 0},
                {0, 0, 0, 0, 0, 0, 0, 1, 1, 0, 0, 0, 0}}), 6, "LeetCode example");
        check(() -> s.maxAreaOfIsland(new int[][] {{0, 0, 0, 0, 0, 0, 0, 0}}), 0, "no land");
        summary();
    }
}
