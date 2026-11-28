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
        summary();
    }
}
