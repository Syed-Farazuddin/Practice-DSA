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
        checkUnorderedDeep(() -> s.criticalConnections(2, lists(new int[][] {{0, 1}})), lists(new int[][] {{0, 1}}), "single edge");
        summary();
    }
}
