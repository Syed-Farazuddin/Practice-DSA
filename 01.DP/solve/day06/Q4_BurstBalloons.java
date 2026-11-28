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
 * Example 1:
 *   Input:  nums = [3,1,5,8]
 *   Output: 167
 *   Why:    Burst 1, 5, 3, 8: 3·1·5 + 3·5·8 + 1·3·8 + 1·8·1 = 167.
 *
 * Constraints:
 *   - 1 <= nums.length <= 300
 *   - 0 <= nums[i] <= 100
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
        check(() -> s.maxCoins(new int[] {7}), 7, "one balloon: 1 · 7 · 1");
        check(() -> s.maxCoins(new int[] {0}), 0, "one zero balloon");
        check(() -> s.maxCoins(new int[] {0, 0, 0}), 0, "all zeros");
        check(() -> s.maxCoins(new int[] {2, 3}), 9, "two balloons");
        check(() -> s.maxCoins(new int[] {1, 1, 1, 1}), 4, "all ones");
        check(() -> s.maxCoins(new int[] {9, 76, 64, 21}), 116718, "[9,76,64,21]");
        check(() -> s.maxCoins(new int[] {5, 0, 5}), 30, "a zero in the middle");
        check(() -> s.maxCoins(new int[] {100, 100, 100}), 1010100, "max values");
        check(() -> s.maxCoins(new int[] {35, 16, 83, 87, 84, 59, 48, 41, 20, 54}), 1849648, "10 balloons");
        check(() -> s.maxCoins(rand(300, 0, 100, 12)), 113456800, "300 balloons (needs O(n^3) DP)");
        summary();
    }
}
