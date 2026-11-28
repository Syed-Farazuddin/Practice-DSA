package good_to_practice;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Extra 2 · Making A Large Island · Hard
 * https://leetcode.com/problems/making-a-large-island/
 *
 * You may change at most one 0 into a 1. Return the size of the largest island possible.
 *
 * Example 1:
 *   Input:  grid = [[1,0],[0,1]]
 *   Output: 3
 *   Why:    Flip either 0 to connect both 1s: size 3.
 *
 * Example 2:
 *   Input:  grid = [[1,1],[1,1]]
 *   Output: 4
 *   Why:    Already one island of 4; there is no 0 to change.
 *
 * Constraints:
 *   - n == grid.length == grid[i].length
 *   - 1 <= n <= 500
 *   - grid[i][j] is 0 or 1
 *
 * Hint (only after 25 min stuck): Label every island with an id and its size, then for each 0 add
 * up the distinct neighbouring islands.
 */
public class MakingALargeIsland {

    public int largestIsland(int[][] grid) {
        // TODO
        return 0;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new MakingALargeIsland();
        check(() -> s.largestIsland(new int[][] {{1, 0}, {0, 1}}), 3, "join the two 1s");
        check(() -> s.largestIsland(new int[][] {{1, 1}, {1, 0}}), 4, "fill the gap");
        check(() -> s.largestIsland(new int[][] {{1, 1}, {1, 1}}), 4, "no 0 to flip");
        check(() -> s.largestIsland(new int[][] {{0}}), 1, "1 x 1 water → 1");
        check(() -> s.largestIsland(new int[][] {{1}}), 1, "1 x 1 land → 1");
        check(() -> s.largestIsland(new int[][] {{0, 0}, {0, 0}}), 1, "all water → 1");
        check(() -> s.largestIsland(new int[][] {{1, 0, 1}}), 1, "bridge two islands in a row");
        check(() -> s.largestIsland(new int[][] {{1, 1, 0}, {1, 0, 1}, {0, 1, 1}}), 7, "one flip joins both islands");
        check(() -> s.largestIsland(new int[][] {{1, 0, 1}, {0, 0, 0}, {1, 0, 1}}), 3, "corners are too far apart");
        check(() -> s.largestIsland(new int[][] {{1, 1, 1}, {1, 0, 1}, {1, 1, 1}}),
                9, "filling the hole: the same island on all sides counts once");
        check(() -> s.largestIsland(new int[][] {{0, 1, 0}, {1, 0, 1}, {0, 1, 0}}), 5, "four islands around the centre");
        check(() -> s.largestIsland(randGrid(60, 60, 0, 1, 33)), 121, "60 x 60 random");
        check(() -> s.largestIsland(filledGrid(500, 500, 1)), 250000, "500 x 500 all land (needs O(n^2))");
        summary();
    }
}
