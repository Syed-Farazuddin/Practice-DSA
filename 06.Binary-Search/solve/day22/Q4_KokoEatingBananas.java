package solve.day22;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 22 · Q4 · Koko Eating Bananas · Medium
 * https://leetcode.com/problems/koko-eating-bananas/
 *
 * Koko eats up to k bananas per hour from one pile. Return the smallest k that finishes all piles
 * within h hours.
 *
 * Example 1:
 *   Input:  piles = [3,6,7,11], h = 8
 *   Output: 4
 *   Why:    At speed 4: 1 + 2 + 2 + 3 = 8 hours.
 *
 * Example 2:
 *   Input:  piles = [30,11,23,4,20], h = 5
 *   Output: 30
 *   Why:    h equals the number of piles, so she must finish a pile per hour: speed = max pile.
 *
 * Constraints:
 *   - 1 <= piles.length <= 10^4
 *   - piles.length <= h <= 10^9
 *   - 1 <= piles[i] <= 10^9
 *
 * Hint (only after 25 min stuck): Binary search on the answer: is speed k fast enough? That check
 * is monotonic.
 */
public class Q4_KokoEatingBananas {

    public int minEatingSpeed(int[] piles, int h) {
        // TODO
        return 0;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q4_KokoEatingBananas();
        check(() -> s.minEatingSpeed(new int[] {3, 6, 7, 11}, 8), 4, "h = 8");
        check(() -> s.minEatingSpeed(new int[] {30, 11, 23, 4, 20}, 5), 30, "h = 5");
        check(() -> s.minEatingSpeed(new int[] {30, 11, 23, 4, 20}, 6), 23, "h = 6");
        check(() -> s.minEatingSpeed(new int[] {1}, 1), 1, "one banana");
        check(() -> s.minEatingSpeed(new int[] {1000000000}, 2), 500000000, "huge pile, 2 hours");
        check(() -> s.minEatingSpeed(new int[] {1000000000}, 1000000000), 1, "huge pile, huge h → speed 1");
        check(() -> s.minEatingSpeed(new int[] {5, 5, 5, 5}, 4), 5, "h = n");
        check(() -> s.minEatingSpeed(new int[] {5, 5, 5, 5}, 20), 1, "plenty of time → speed 1");
        check(() -> s.minEatingSpeed(new int[] {312884470}, 312884469), 2, "one pile, one hour less than the pile");
        check(() -> s.minEatingSpeed(new int[] {805306368, 805306368, 805306368}, 1000000000),
                3, "sum of hours overflows int at low speeds (use long)");
        check(() -> s.minEatingSpeed(rand(10000, 1, 1000000000, 9), 1000000000), 4677, "10000 big piles");
        summary();
    }
}
