package solve.day13;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 13 · Q3 · Critical Connections in a Network · Hard
 * https://leetcode.com/problems/critical-connections-in-a-network/
 *
 * Return every edge whose removal disconnects the network (the bridges), in any order.
 *
 * Example 1:
 *   Input:  n = 4, connections = [[0,1],[1,2],[2,0],[1,3]]
 *   Output: [[1,3]]
 *   Why:    Removing [1,3] cuts off server 3. Every other edge is on the triangle.
 *
 * Constraints:
 *   - 2 <= n <= 10^5
 *   - n - 1 <= connections.length <= 10^5
 *   - no repeated connections, the network is connected
 *
 * Hint (only after 25 min stuck): Tarjan: discovery time + low-link. Edge (u, v) is a bridge when
 * low[v] > tin[u].
 */
public class Q3_CriticalConnectionsInANetwork {

    public List<List<Integer>> criticalConnections(int n, List<List<Integer>> connections) {
        // TODO
        return new ArrayList<>();
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q3_CriticalConnectionsInANetwork();
        checkUnorderedDeep(() -> s.criticalConnections(4, lists(new int[][] {{0, 1}, {1, 2}, {2, 0}, {1, 3}})),
                lists(new int[][] {{1, 3}}), "one bridge");
        checkUnorderedDeep(() -> s.criticalConnections(2, lists(new int[][] {{0, 1}})),
                lists(new int[][] {{0, 1}}), "single edge");
        checkUnorderedDeep(() -> s.criticalConnections(3, lists(new int[][] {{0, 1}, {1, 2}, {2, 0}})),
                lists(new int[][] {}), "triangle: no bridges");
        checkUnorderedDeep(() -> s.criticalConnections(4, lists(new int[][] {{0, 1}, {1, 2}, {2, 3}})),
                lists(new int[][] {{2, 3}, {1, 2}, {0, 1}}), "path: every edge is a bridge");
        checkUnorderedDeep(() -> s.criticalConnections(5, lists(new int[][] {{0, 1}, {1, 2}, {2, 0}, {2, 3}, {3, 4}, {4, 2}})),
                lists(new int[][] {}), "two triangles sharing node 2: none");
        checkUnorderedDeep(() -> s.criticalConnections(6, lists(new int[][] {{0, 1}, {1, 2}, {2, 0}, {1, 3}, {3, 4}, {4, 5}, {5, 3}})),
                lists(new int[][] {{1, 3}}), "two triangles joined by one edge");
        checkUnorderedDeep(() -> s.criticalConnections(5, lists(new int[][] {{1, 0}, {2, 0}, {3, 0}, {4, 1}, {4, 2}, {4, 0}})),
                lists(new int[][] {{3, 0}}), "[[1,0],[2,0],[3,0],[4,1],[4,2],[4,0]] → [[0,3]]");
        checkUnorderedDeep(() -> s.criticalConnections(7, lists(new int[][] {{0, 1}, {0, 2}, {0, 3}, {3, 4}, {4, 5}, {5, 3}, {5, 6}})),
                lists(new int[][] {{0, 1}, {0, 2}, {5, 6}, {0, 3}}), "star with a ring");
        check(() -> s.criticalConnections(100000, lists(chain(100000))).size(),
                99999, "path of 100000: all 99999 edges are bridges (needs O(V + E), deep DFS)");
        summary();
    }
}
