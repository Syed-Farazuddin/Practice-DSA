package solve.day13;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 13 · Q2 · Strongly Connected Components (Kosaraju) · Medium
 * https://www.geeksforgeeks.org/problems/strongly-connected-components-kosarajus-algo/1
 *
 * Count the strongly connected components of a directed graph with n nodes (0..n-1).
 *
 * Example 1:
 *   Input:  n = 5, edges = [[1,0],[0,2],[2,1],[0,3],[3,4]]
 *   Output: 3
 *   Why:    0 → 2 → 1 → 0 is a cycle; 3 and 4 are only reachable one way.
 *
 * Constraints:
 *   - 1 <= n <= 5000
 *   - 0 <= edges.length <= 10^4
 *   - edges[i] = [u, v] is a directed edge u → v
 *
 * Hint (only after 25 min stuck): 1) DFS and push nodes by finish time. 2) Reverse every edge. 3)
 * DFS in stack order; count the trees.
 */
public class Q2_StronglyConnectedComponents {

    public int kosaraju(int n, int[][] edges) {
        // TODO
        return 0;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q2_StronglyConnectedComponents();
        check(() -> s.kosaraju(5, new int[][] {{1, 0}, {0, 2}, {2, 1}, {0, 3}, {3, 4}}), 3, "{0,1,2} {3} {4}");
        check(() -> s.kosaraju(3, new int[][] {{0, 1}, {1, 2}, {2, 0}}), 1, "one cycle");
        check(() -> s.kosaraju(1, new int[][] {}), 1, "one node");
        check(() -> s.kosaraju(4, new int[][] {}), 4, "no edges: every node alone");
        check(() -> s.kosaraju(2, new int[][] {{0, 1}}), 2, "one-way edge → 2");
        check(() -> s.kosaraju(2, new int[][] {{0, 1}, {1, 0}}), 1, "two-way edge → 1");
        check(() -> s.kosaraju(3, new int[][] {{0, 0}, {1, 2}}), 3, "self-loop");
        check(() -> s.kosaraju(4, new int[][] {{0, 1}, {1, 2}, {2, 3}}), 4, "chain → 4");
        check(() -> s.kosaraju(6, new int[][] {{0, 1}, {1, 2}, {2, 0}, {3, 4}, {4, 5}, {5, 3}, {2, 3}}),
                2, "two cycles joined one way");
        check(() -> s.kosaraju(8, new int[][] {{0, 1}, {1, 2}, {2, 0}, {2, 3}, {3, 4}, {4, 5}, {5, 6}, {6, 4}, {6, 7}}),
                4, "8 nodes, 4 components");
        check(() -> s.kosaraju(5000, ring(5000)), 1, "5000-node cycle (deep DFS)");
        check(() -> s.kosaraju(5000, chain(5000)), 5000, "5000-node chain → 5000");
        summary();
    }
}
