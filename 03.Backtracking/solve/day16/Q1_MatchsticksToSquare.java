package solve.day16;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 16 · Q1 · Matchsticks to Square · Medium
 * https://leetcode.com/problems/matchsticks-to-square/
 *
 * Can all matchsticks be used (each exactly once, unbroken) to form a square?
 *
 * Example 1:
 *   Input:  matchsticks = [1,1,2,2,2]
 *   Output: true
 *   Why:    Sides: [1,1], [2], [2], [2].
 *
 * Example 2:
 *   Input:  matchsticks = [3,3,3,3,4]
 *   Output: false
 *   Why:    The sum is 16, so each side is 4. Then the three 3s each need a 1, which does not
 *             exist.
 *
 * Constraints:
 *   - 1 <= matchsticks.length <= 15
 *   - 1 <= matchsticks[i] <= 10^8
 *
 * Hint (only after 25 min stuck): 4 buckets of size total / 4. Sort descending so failures happen
 * early; skip buckets with the same fill.
 */
public class Q1_MatchsticksToSquare {

    public boolean makesquare(int[] matchsticks) {
        // TODO
        return false;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q1_MatchsticksToSquare();
        check(() -> s.makesquare(new int[] {1, 1, 2, 2, 2}), true, "side 2");
        check(() -> s.makesquare(new int[] {3, 3, 3, 3, 4}), false, "sum 16 but a 4 can't fit");
        check(() -> s.makesquare(new int[] {1}), false, "one stick");
        check(() -> s.makesquare(new int[] {1, 1, 1}), false, "three sticks");
        check(() -> s.makesquare(new int[] {1, 1, 1, 1}), true, "four equal sticks");
        check(() -> s.makesquare(new int[] {5, 5, 5, 5, 4, 4, 4, 4, 3, 3, 3, 3}), true, "12 sticks → side 12");
        check(() -> s.makesquare(new int[] {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 5, 4, 3, 2, 1}),
                false, "15 sticks, sum 70 is not divisible by 4");
        check(() -> s.makesquare(new int[] {10, 6, 5, 5, 5, 3, 3, 3, 2, 2, 2, 2}), true, "[10,6,5,5,5,3,3,3,2,2,2,2] → side 12");
        check(() -> s.makesquare(new int[] {2, 2, 2, 2, 2, 6}), false, "one stick longer than a side");
        check(() -> s.makesquare(new int[] {100000000, 100000000, 100000000, 100000000}), true, "huge sticks (10^8 each)");
        check(() -> s.makesquare(new int[] {5969561, 8742425, 2513572, 3352059, 9084275, 2194427, 1017540, 2324577, 6810719, 8936380, 7868365, 2755770, 9954463, 9912280, 4713511}),
                false, "15 big sticks");
        check(() -> s.makesquare(new int[] {1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 102}), false, "one stick hogs the total");
        check(() -> s.makesquare(new int[] {3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3}),
                false, "fifteen 3s: sum 45 not divisible by 4");
        check(() -> s.makesquare(new int[] {4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4}),
                false, "fifteen 4s: each side would be 15, which 4s can not make");
        summary();
    }
}
