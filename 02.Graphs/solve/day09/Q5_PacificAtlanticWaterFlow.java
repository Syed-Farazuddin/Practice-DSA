package solve.day09;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 9 · Q5 · Pacific Atlantic Water Flow · Medium
 * https://leetcode.com/problems/pacific-atlantic-water-flow/
 *
 * Water flows to a neighbour with equal or lower height. The Pacific touches the top and left
 * edges, the Atlantic the bottom and right edges. Return every cell from which water reaches both
 * oceans.
 *
 * Example 1:
 *   Input:  heights = [[1,2,2,3,5],[3,2,3,4,4],[2,4,5,3,1],[6,7,1,4,5],[5,1,1,2,4]]
 *   Output: [[0,4],[1,3],[1,4],[2,2],[3,0],[3,1],[4,0]]
 *   Why:    These 7 cells can drain into both oceans.
 *
 * Example 2:
 *   Input:  heights = [[1]]
 *   Output: [[0,0]]
 *   Why:    A single cell touches all four edges.
 *
 * Constraints:
 *   - 1 <= m, n <= 200
 *   - 0 <= heights[i][j] <= 10^5
 *
 * Hint (only after 25 min stuck): Reverse the flow: DFS uphill from each ocean's edges. Answer =
 * cells reached from both.
 */
public class Q5_PacificAtlanticWaterFlow {

    public List<List<Integer>> pacificAtlantic(int[][] heights) {
        // TODO
        return new ArrayList<>();
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q5_PacificAtlanticWaterFlow();
        checkUnordered(() -> s.pacificAtlantic(new int[][] {{1, 2, 2, 3, 5}, {3, 2, 3, 4, 4}, {2, 4, 5, 3, 1}, {6, 7, 1, 4, 5}, {5, 1, 1, 2, 4}}),
                lists(new int[][] {{0, 4}, {1, 3}, {1, 4}, {2, 2}, {3, 0}, {3, 1}, {4, 0}}), "5 x 5");
        checkUnordered(() -> s.pacificAtlantic(new int[][] {{1}}), lists(new int[][] {{0, 0}}), "1 x 1");
        checkUnordered(() -> s.pacificAtlantic(new int[][] {{1, 2, 3}}),
                lists(new int[][] {{0, 0}, {0, 1}, {0, 2}}), "single row: every cell touches both oceans");
        checkUnordered(() -> s.pacificAtlantic(new int[][] {{3}, {2}, {1}}),
                lists(new int[][] {{0, 0}, {1, 0}, {2, 0}}), "single column");
        checkUnordered(() -> s.pacificAtlantic(new int[][] {{1, 1}, {1, 1}}),
                lists(new int[][] {{0, 0}, {0, 1}, {1, 0}, {1, 1}}), "flat 2 x 2: water flows on equal heights");
        checkUnordered(() -> s.pacificAtlantic(new int[][] {{3, 3, 3}, {3, 1, 3}, {3, 3, 3}}),
                lists(new int[][] {{0, 0}, {0, 1}, {0, 2}, {1, 0}, {1, 2}, {2, 0}, {2, 1}, {2, 2}}), "a pit in the middle can not get out");
        checkUnordered(() -> s.pacificAtlantic(new int[][] {{1, 2, 3}, {8, 9, 4}, {7, 6, 5}}),
                lists(new int[][] {{0, 2}, {1, 0}, {1, 1}, {1, 2}, {2, 0}, {2, 1}, {2, 2}}), "spiral");
        checkUnordered(() -> s.pacificAtlantic(new int[][] {{10, 10, 10}, {10, 1, 10}, {10, 10, 10}}),
                lists(new int[][] {{0, 0}, {0, 1}, {0, 2}, {1, 0}, {1, 2}, {2, 0}, {2, 1}, {2, 2}}), "rim cells all reach both");
        checkUnordered(() -> s.pacificAtlantic(new int[][] {{1, 1, 1, 1}, {1, 9, 9, 1}, {1, 9, 9, 1}, {1, 1, 1, 1}}),
                lists(new int[][] {{0, 0}, {0, 1}, {0, 2}, {0, 3}, {1, 0}, {1, 1}, {1, 2}, {1, 3}, {2, 0}, {2, 1}, {2, 2}, {2, 3}, {3, 0}, {3, 1}, {3, 2}, {3, 3}}), "plateau in the middle");
        checkUnordered(() -> s.pacificAtlantic(randGrid(30, 30, 0, 100000, 5)),
                lists(new int[][] {{0, 29}, {27, 1}, {28, 0}, {29, 0}}), "30 x 30 random");
        check(() -> s.pacificAtlantic(filledGrid(200, 200, 7)).size(),
                40000, "200 x 200 flat: every one of the 40000 cells qualifies");
        summary();
    }
}
