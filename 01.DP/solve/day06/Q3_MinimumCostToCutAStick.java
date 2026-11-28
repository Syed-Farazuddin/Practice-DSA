package solve.day06;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 6 · Q3 · Minimum Cost to Cut a Stick · Hard
 * https://leetcode.com/problems/minimum-cost-to-cut-a-stick/
 *
 * A stick of length n must be cut at every position in cuts, in any order. Each cut costs the
 * length of the piece being cut. Return the minimum total cost.
 *
 * Hint (only after 25 min stuck): Sort cuts, add 0 and n at the ends. f(i, j) = min over k in (i,
 * j) of cuts[j] - cuts[i] + f(i, k) + f(k, j).
 */
public class Q3_MinimumCostToCutAStick {

    public int minCost(int n, int[] cuts) {
        // TODO
        return 0;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q3_MinimumCostToCutAStick();
        check(() -> s.minCost(7, new int[] {1, 3, 4, 5}), 16, "n = 7");
        check(() -> s.minCost(9, new int[] {5, 6, 1, 4, 2}), 22, "n = 9");
        summary();
    }
}
