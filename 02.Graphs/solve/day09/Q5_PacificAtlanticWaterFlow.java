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
        checkUnordered(() -> s.pacificAtlantic(new int[][] {{1, 2, 2, 3, 5}, {3, 2, 3, 4, 4}, {2, 4, 5, 3, 1},
                {6, 7, 1, 4, 5}, {5, 1, 1, 2, 4}}),
                lists(new int[][] {{0, 4}, {1, 3}, {1, 4}, {2, 2}, {3, 0}, {3, 1}, {4, 0}}), "5 x 5");
        checkUnordered(() -> s.pacificAtlantic(new int[][] {{1}}), lists(new int[][] {{0, 0}}), "1 x 1");
        summary();
    }
}
