package solve.day12;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 12 · Q2 · Number of Operations to Make Network Connected · Medium
 * https://leetcode.com/problems/number-of-operations-to-make-network-connected/
 *
 * You can move any cable to connect two computers. Return the minimum moves to connect all n
 * computers, or -1 if there aren't enough cables.
 *
 * Example 1:
 *   Input:  n = 4, connections = [[0,1],[0,2],[1,2]]
 *   Output: 1
 *   Why:    Move the cable 1-2 to connect computer 3.
 *
 * Example 2:
 *   Input:  n = 6, connections = [[0,1],[0,2],[0,3],[1,2]]
 *   Output: -1
 *   Why:    6 computers need at least 5 cables; there are 4.
 *
 * Constraints:
 *   - 1 <= n <= 10^5
 *   - 1 <= connections.length <= min(n * (n - 1) / 2, 10^5)
 *   - no repeated connections
 *
 * Hint (only after 25 min stuck): Need at least n - 1 cables. Answer = number of components - 1.
 */
public class Q2_NumberOfOperationsToMakeNetworkConnected {

    public int makeConnected(int n, int[][] connections) {
        // TODO
        return 0;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q2_NumberOfOperationsToMakeNetworkConnected();
        check(() -> s.makeConnected(4, new int[][] {{0, 1}, {0, 2}, {1, 2}}), 1, "move one cable");
        check(() -> s.makeConnected(6, new int[][] {{0, 1}, {0, 2}, {0, 3}, {1, 2}, {1, 3}}), 2, "move two cables");
        check(() -> s.makeConnected(6, new int[][] {{0, 1}, {0, 2}, {0, 3}, {1, 2}}), -1, "not enough cables");
        check(() -> s.makeConnected(1, new int[][] {}), 0, "one computer, no cables → 0");
        check(() -> s.makeConnected(2, new int[][] {{0, 1}}), 0, "already connected");
        check(() -> s.makeConnected(3, new int[][] {{0, 1}}), -1, "3 computers, 1 cable → -1");
        check(() -> s.makeConnected(5, new int[][] {{0, 1}, {1, 2}, {2, 3}, {3, 4}}), 0, "already a chain");
        check(() -> s.makeConnected(5, new int[][] {{0, 1}, {0, 2}, {3, 4}, {2, 3}}), 0, "exactly n - 1 cables, all useful");
        check(() -> s.makeConnected(5, new int[][] {{0, 1}, {1, 2}, {2, 0}, {3, 4}}), 1, "spare cable inside a triangle");
        check(() -> s.makeConnected(12, new int[][] {{1, 5}, {1, 7}, {1, 2}, {1, 4}, {3, 7}, {4, 7}, {3, 5}, {0, 6}, {0, 1}, {0, 4}, {2, 6}, {0, 3}, {0, 2}}),
                4, "12 computers");
        check(() -> s.makeConnected(100000, chain(100000)), 0, "100000 computers already in a chain");
        summary();
    }
}
