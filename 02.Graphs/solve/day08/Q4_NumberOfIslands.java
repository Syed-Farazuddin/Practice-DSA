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
 * Example 1:
 *   Input:  grid = [["1","1","1","1","0"],["1","1","0","1","0"],["1","1","0","0","0"],["0","0","0","0","0"]]
 *   Output: 1
 *   Why:    All the 1s are connected.
 *
 * Constraints:
 *   - 1 <= m, n <= 300
 *   - grid[i][j] is '0' or '1'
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
        check(() -> s.numIslands(grid("0")), 0, "1 x 1 water");
        check(() -> s.numIslands(grid("1")), 1, "1 x 1 land");
        check(() -> s.numIslands(grid("000", "000")), 0, "all water");
        check(() -> s.numIslands(grid("111", "111")), 1, "all land");
        check(() -> s.numIslands(grid("101", "010", "101")), 5, "diagonals do not connect → 5");
        check(() -> s.numIslands(grid("10101")), 3, "single row");
        check(() -> s.numIslands(grid("1", "0", "1", "1")), 2, "single column");
        check(() -> s.numIslands(grid("111", "101", "111")), 1, "a ring is one island (lake in the middle)");
        check(() -> s.numIslands(grid("11011", "10001", "00100", "10001", "11011")), 5, "islands in every corner + centre");
        check(() -> s.numIslands(grid(Collections.nCopies(300, "1".repeat(300)).toArray(new String[0]))),
                1, "300 x 300 all land (deep DFS)");
        check(() -> s.numIslands(grid(Collections.nCopies(300, "10".repeat(150)).toArray(new String[0]))),
                150, "300 x 300 vertical stripes → 150");
        summary();
    }
}
