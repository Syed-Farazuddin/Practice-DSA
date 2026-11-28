package solve.day08;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 8 · Q1 · Find if Path Exists in Graph · Easy
 * https://leetcode.com/problems/find-if-path-exists-in-graph/
 *
 * An undirected graph has n nodes (0..n-1) and the given edges. Is there a path from source to
 * destination?
 *
 * Example 1:
 *   Input:  n = 3, edges = [[0,1],[1,2],[2,0]], source = 0, destination = 2
 *   Output: true
 *   Why:    0 → 2 directly (or 0 → 1 → 2).
 *
 * Example 2:
 *   Input:  n = 6, edges = [[0,1],[0,2],[3,5],[5,4],[4,3]], source = 0, destination = 5
 *   Output: false
 *   Why:    0 is in {0,1,2}, 5 is in {3,4,5}.
 *
 * Constraints:
 *   - 1 <= n <= 2 * 10^5
 *   - 0 <= edges.length <= 2 * 10^5
 *   - no duplicate edges, no self-loops
 *
 * Hint (only after 25 min stuck): Adjacency list + visited array. Start a BFS at source.
 */
public class Q1_FindIfPathExistsInGraph {

    public boolean validPath(int n, int[][] edges, int source, int destination) {
        // TODO: build an adjacency list, then BFS or DFS
        return false;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q1_FindIfPathExistsInGraph();
        check(() -> s.validPath(3, new int[][] {{0, 1}, {1, 2}, {2, 0}}, 0, 2), true, "triangle");
        check(() -> s.validPath(6, new int[][] {{0, 1}, {0, 2}, {3, 5}, {5, 4}, {4, 3}}, 0, 5), false, "two components");
        check(() -> s.validPath(1, new int[][] {}, 0, 0), true, "one node, source == destination");
        check(() -> s.validPath(2, new int[][] {}, 0, 1), false, "two nodes, no edges");
        check(() -> s.validPath(3, new int[][] {{0, 1}}, 2, 2), true, "source == destination on an isolated node");
        check(() -> s.validPath(2, new int[][] {{0, 1}}, 1, 0), true, "edges are undirected: 1 → 0 works");
        check(() -> s.validPath(5, new int[][] {{0, 1}, {1, 2}, {2, 3}, {3, 4}}, 0, 4), true, "long chain");
        check(() -> s.validPath(5, new int[][] {{0, 1}, {1, 2}, {3, 4}}, 0, 4), false, "chain broken in the middle");
        check(() -> s.validPath(10, new int[][] {{4, 3}, {1, 4}, {4, 8}, {1, 7}, {6, 4}, {4, 2}, {7, 4}, {4, 0}, {0, 9}, {5, 4}}, 5, 9),
                true, "star around node 4");
        check(() -> s.validPath(200000, chain(200000), 0, 199999), true, "200000-node chain (recursive DFS needs a big stack)");
        summary();
    }
}
