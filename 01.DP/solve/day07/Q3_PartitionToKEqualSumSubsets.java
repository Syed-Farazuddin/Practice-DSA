package solve.day07;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 7 · Q3 · Partition to K Equal Sum Subsets · Medium
 * https://leetcode.com/problems/partition-to-k-equal-sum-subsets/
 *
 * Can nums be split into k non-empty subsets with equal sums?
 *
 * Example 1:
 *   Input:  nums = [4,3,2,3,5,2,1], k = 4
 *   Output: true
 *   Why:    (5), (1,4), (2,3), (2,3).
 *
 * Constraints:
 *   - 1 <= k <= nums.length <= 16
 *   - 1 <= nums[i] <= 10^4
 *   - each number appears at most 4 times
 *
 * Hint (only after 25 min stuck): Bitmask DP: dp[mask] = filled amount of the current bucket using
 * the numbers in mask.
 */
public class Q3_PartitionToKEqualSumSubsets {

    public boolean canPartitionKSubsets(int[] nums, int k) {
        // TODO
        return false;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q3_PartitionToKEqualSumSubsets();
        check(() -> s.canPartitionKSubsets(new int[] {4, 3, 2, 3, 5, 2, 1}, 4), true, "four subsets of 5");
        check(() -> s.canPartitionKSubsets(new int[] {1, 2, 3, 4}, 3), false, "sum 10 is not divisible by 3");
        check(() -> s.canPartitionKSubsets(new int[] {5}, 1), true, "k = 1: the whole array");
        check(() -> s.canPartitionKSubsets(new int[] {1, 2, 3}, 1), true, "k = 1 always works");
        check(() -> s.canPartitionKSubsets(new int[] {2, 2, 2, 2}, 4), true, "k = n, all equal");
        check(() -> s.canPartitionKSubsets(new int[] {1, 2, 2, 3}, 4), false, "k = n, not all equal");
        check(() -> s.canPartitionKSubsets(new int[] {1, 1, 1, 1, 2, 2, 2, 2}, 4), true, "pairs of 1+2");
        check(() -> s.canPartitionKSubsets(new int[] {2, 2, 2, 2, 3, 4, 5}, 4), false, "divisible sum but impossible");
        check(() -> s.canPartitionKSubsets(new int[] {10, 1, 1, 1, 1, 1, 1}, 2), false, "one number bigger than the target");
        check(() -> s.canPartitionKSubsets(new int[] {3, 3, 10, 2, 6, 5, 10, 6, 8, 3, 2, 1, 6, 10, 7, 2}, 6),
                false, "16 numbers, k = 6");
        check(() -> s.canPartitionKSubsets(new int[] {4, 5, 9, 3, 10, 2, 10, 7, 10, 8, 5, 9, 4, 6, 4, 9}, 5),
                true, "16 numbers, k = 5");
        check(() -> s.canPartitionKSubsets(new int[] {1, 1, 1, 1, 2, 2, 2, 2, 3, 3, 3, 3, 4, 4, 4, 4}, 8),
                true, "16 numbers, k = 8");
        summary();
    }
}
