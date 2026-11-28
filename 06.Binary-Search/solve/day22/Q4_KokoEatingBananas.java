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
        summary();
    }
}
