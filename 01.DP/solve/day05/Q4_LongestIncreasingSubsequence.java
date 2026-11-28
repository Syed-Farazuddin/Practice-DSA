package solve.day05;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 5 · Q4 · Longest Increasing Subsequence · Medium
 * https://leetcode.com/problems/longest-increasing-subsequence/
 *
 * Return the length of the longest strictly increasing subsequence.
 *
 * Example 1:
 *   Input:  nums = [10,9,2,5,3,7,101,18]
 *   Output: 4
 *   Why:    [2, 3, 7, 101] has length 4.
 *
 * Constraints:
 *   - 1 <= nums.length <= 2500
 *   - -10^4 <= nums[i] <= 10^4
 *
 * Hint (only after 25 min stuck): dp[i] = 1 + max(dp[j]) for j < i with nums[j] < nums[i]. Faster:
 * keep the smallest tail for each length.
 */
public class Q4_LongestIncreasingSubsequence {

    public int lengthOfLIS(int[] nums) {
        // TODO: first O(n^2) DP, then O(n log n) with binary search
        return 0;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q4_LongestIncreasingSubsequence();
        check(() -> s.lengthOfLIS(new int[] {10, 9, 2, 5, 3, 7, 101, 18}), 4, "[2,3,7,101]");
        check(() -> s.lengthOfLIS(new int[] {0, 1, 0, 3, 2, 3}), 4, "[0,1,2,3]");
        check(() -> s.lengthOfLIS(new int[] {7, 7, 7, 7, 7, 7, 7}), 1, "all equal (strictly increasing!)");
        check(() -> s.lengthOfLIS(new int[] {5}), 1, "one element");
        check(() -> s.lengthOfLIS(new int[] {1, 2}), 2, "two rising");
        check(() -> s.lengthOfLIS(new int[] {2, 1}), 1, "two falling");
        check(() -> s.lengthOfLIS(new int[] {5, 4, 3, 2, 1}), 1, "strictly decreasing → 1");
        check(() -> s.lengthOfLIS(new int[] {1, 2, 3, 4, 5}), 5, "strictly increasing → n");
        check(() -> s.lengthOfLIS(new int[] {-2, -1, -5, 0, -4, 3}), 4, "negatives");
        check(() -> s.lengthOfLIS(new int[] {4, 10, 4, 3, 8, 9}), 3, "[4,10,4,3,8,9] → 3");
        check(() -> s.lengthOfLIS(new int[] {1, 3, 6, 7, 9, 4, 10, 5, 6}), 6, "[1,3,6,7,9,4,10,5,6] → 6");
        check(() -> s.lengthOfLIS(range(-1250, 1250)), 2500, "2500 increasing numbers");
        check(() -> s.lengthOfLIS(rand(2500, -10000, 10000, 3)), 91, "2500 random numbers");
        summary();
    }
}
