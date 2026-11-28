package solve.day06;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 6 · Q4 · Burst Balloons · Hard
 * https://leetcode.com/problems/burst-balloons/
 *
 * Bursting balloon i earns nums[left] * nums[i] * nums[right] where left and right are its current
 * neighbours (outside the array counts as 1). Return the maximum coins.
 *
 * Hint (only after 25 min stuck): Think about which balloon in (i, j) bursts LAST: its neighbours
 * are then i and j.
 */
public class Q4_BurstBalloons {

    public int maxCoins(int[] nums) {
        // TODO
        return 0;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q4_BurstBalloons();
        check(() -> s.maxCoins(new int[] {3, 1, 5, 8}), 167, "[3,1,5,8]");
        check(() -> s.maxCoins(new int[] {1, 5}), 10, "[1,5]");
        summary();
    }
}
