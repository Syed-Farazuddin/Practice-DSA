package solve.day11;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 11 · Q2 · Network Delay Time · Medium
 * https://leetcode.com/problems/network-delay-time/
 *
 * times[i] = [u, v, w] is a directed edge taking w time. A signal starts at node k (nodes are
 * 1..n). Return the time until every node has the signal, or -1 if some node never gets it.
 *
 * Hint (only after 25 min stuck): Dijkstra from k. The answer is the largest shortest distance.
 */
public class Q2_NetworkDelayTime {

    public int networkDelayTime(int[][] times, int n, int k) {
        // TODO
        return 0;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q2_NetworkDelayTime();
        check(() -> s.networkDelayTime(new int[][] {{2, 1, 1}, {2, 3, 1}, {3, 4, 1}}, 4, 2), 2, "example 1");
        check(() -> s.networkDelayTime(new int[][] {{1, 2, 1}}, 2, 1), 1, "example 2");
        check(() -> s.networkDelayTime(new int[][] {{1, 2, 1}}, 2, 2), -1, "unreachable");
        summary();
    }
}
