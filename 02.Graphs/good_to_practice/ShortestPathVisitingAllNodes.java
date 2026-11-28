package good_to_practice;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Extra 6 · Shortest Path Visiting All Nodes · Hard
 * https://leetcode.com/problems/shortest-path-visiting-all-nodes/
 *
 * Return the length of the shortest path that visits every node (start anywhere, revisit allowed).
 *
 * Example 1:
 *   Input:  graph = [[1,2,3],[0],[0],[0]]
 *   Output: 4
 *   Why:    One possible path: 1 → 0 → 2 → 0 → 3.
 *
 * Constraints:
 *   - 1 <= n <= 12
 *   - the graph is connected and undirected
 *
 * Hint (only after 25 min stuck): BFS over states (node, visitedMask), starting from every node at
 * once.
 */
public class ShortestPathVisitingAllNodes {

    public int shortestPathLength(int[][] graph) {
        // TODO
        return 0;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new ShortestPathVisitingAllNodes();
        check(() -> s.shortestPathLength(new int[][] {{1, 2, 3}, {0}, {0}, {0}}), 4, "star");
        check(() -> s.shortestPathLength(new int[][] {{1}, {0, 2, 4}, {1, 3, 4}, {2}, {1, 2}}), 4, "example 2");
        check(() -> s.shortestPathLength(new int[][] {{}}), 0, "one node → 0");
        check(() -> s.shortestPathLength(new int[][] {{1}, {0}}), 1, "two nodes → 1");
        check(() -> s.shortestPathLength(new int[][] {{1}, {0, 2}, {1, 3}, {2}}), 3, "path of 4 → 3");
        check(() -> s.shortestPathLength(new int[][] {{4, 1}, {0, 2}, {1, 3}, {2, 4}, {3, 0}}), 4, "cycle of 5 → 4");
        check(() -> s.shortestPathLength(new int[][] {{1, 2, 3, 4}, {0, 2, 3, 4}, {0, 1, 3, 4}, {0, 1, 2, 4}, {0, 1, 2, 3}}),
                4, "complete graph K5 → 4");
        check(() -> s.shortestPathLength(new int[][] {{1, 2, 3, 4}, {0}, {0}, {0}, {0}}), 6, "star with 4 leaves → 6");
        check(() -> s.shortestPathLength(new int[][] {{1}, {0, 2}, {1, 3, 5}, {2, 4}, {3}, {2, 6}, {5}}),
                8, "tree with branches");
        check(() -> s.shortestPathLength(new int[][] {{1}, {0, 2}, {1, 3}, {2, 4}, {3, 5}, {4, 6}, {5, 7}, {6, 8}, {7, 9}, {8, 10}, {9, 11}, {10}}),
                11, "path of 12 → 11");
        check(() -> s.shortestPathLength(new int[][] {{1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11}, {0}, {0}, {0}, {0}, {0}, {0}, {0}, {0}, {0}, {0}, {0}}),
                20, "star of 12 → 20 (needs BFS over bitmasks)");
        summary();
    }
}
