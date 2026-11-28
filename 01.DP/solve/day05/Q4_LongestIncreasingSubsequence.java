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
        check(() -> s.lengthOfLIS(new int[] {7, 7, 7, 7, 7, 7, 7}), 1, "all equal");
        summary();
    }
}
