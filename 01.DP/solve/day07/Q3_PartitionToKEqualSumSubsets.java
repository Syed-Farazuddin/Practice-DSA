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
        check(() -> s.canPartitionKSubsets(new int[] {1, 2, 3, 4}, 3), false, "sum 10 isn't divisible by 3");
        summary();
    }
}
