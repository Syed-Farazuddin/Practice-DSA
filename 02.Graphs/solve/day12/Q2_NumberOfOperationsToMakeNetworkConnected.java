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
        summary();
    }
}
