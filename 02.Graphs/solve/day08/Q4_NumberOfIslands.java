package solve.day08;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 8 · Q4 · Number of Islands · Medium
 * https://leetcode.com/problems/number-of-islands/
 *
 * Count the islands in a grid of '1' (land) and '0' (water). Land connects up/down/left/right.
 *
 * Hint (only after 25 min stuck): Connected components on a grid. Sink each island (set it to 0)
 * as you visit it.
 */
public class Q4_NumberOfIslands {

    public int numIslands(char[][] grid) {
        // TODO
        return 0;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q4_NumberOfIslands();
        check(() -> s.numIslands(grid("11110", "11010", "11000", "00000")), 1, "one island");
        check(() -> s.numIslands(grid("11000", "11000", "00100", "00011")), 3, "three islands");
        summary();
    }
}
