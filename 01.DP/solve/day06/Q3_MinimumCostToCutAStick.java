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
 * Example 1:
 *   Input:  n = 7, cuts = [1,3,4,5]
 *   Output: 16
 *   Why:    Cut order [3, 5, 1, 4] costs 7 + 4 + 3 + 2 = 16.
 *
 * Constraints:
 *   - 2 <= n <= 10^6
 *   - 1 <= cuts.length <= min(n - 1, 100)
 *   - 1 <= cuts[i] <= n - 1, all distinct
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
        check(() -> s.minCost(2, new int[] {1}), 2, "one cut in the smallest stick");
        check(() -> s.minCost(10, new int[] {5}), 10, "one cut costs n");
        check(() -> s.minCost(10, new int[] {1, 9}), 19, "two cuts near the ends");
        check(() -> s.minCost(10, new int[] {9, 1}), 19, "cuts given unsorted");
        check(() -> s.minCost(6, new int[] {1, 2, 3, 4, 5}), 16, "every position");
        check(() -> s.minCost(30, new int[] {10, 20}), 50, "two evenly spaced cuts");
        check(() -> s.minCost(1000000, new int[] {1, 999999}), 1999999, "very long stick (cost is n-based, not cut-count-based)");
        check(() -> s.minCost(100, new int[] {1, 4, 7, 10, 13, 16, 19, 22, 25, 28, 31, 34, 37, 40, 43, 46, 49, 52, 55, 58, 61, 64, 67, 70, 73, 76, 79, 82, 85, 88, 91, 94, 97}),
                510, "33 cuts");
        check(() -> s.minCost(1000, new int[] {10, 20, 30, 40, 50, 60, 70, 80, 90, 100, 110, 120, 130, 140, 150, 160, 170, 180, 190, 200, 210, 220, 230, 240, 250, 260, 270, 280, 290, 300, 310, 320, 330, 340, 350, 360, 370, 380, 390, 400, 410, 420, 430, 440, 450, 460, 470, 480, 490, 500, 510, 520, 530, 540, 550, 560, 570, 580, 590, 600, 610, 620, 630, 640, 650, 660, 670, 680, 690, 700, 710, 720, 730, 740, 750, 760, 770, 780, 790, 800, 810, 820, 830, 840, 850, 860, 870, 880, 890, 900, 910, 920, 930, 940, 950, 960, 970, 980, 990}),
                6720, "99 cuts (needs interval DP)");
        summary();
    }
}
