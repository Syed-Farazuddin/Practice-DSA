package solve.day03;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 3 · Q2 · Partition Equal Subset Sum · Medium
 * https://leetcode.com/problems/partition-equal-subset-sum/
 *
 * Can nums be split into two subsets with equal sums?
 *
 * Solve it 4 times, one method per step: recursion → memoization → tabulation → space optimized.
 * Each step has its own tests below. See ../../study/02-recursion-to-space-optimized.md.
 *
 * Hint (only after 25 min stuck): If the total is odd: false. Otherwise it is Subset Sum with
 * target = total / 2.
 */
public class Q2_PartitionEqualSubsetSum {

    // Step 1 · Recursion: Brute force. Write the base case first, then try every choice.
    public boolean canPartitionRecursive(int[] nums) {
        // TODO
        return false;
    }

    // Step 2 · Memoization (top-down): Same recursion + a dp array (or map) so each state is solved once.
    public boolean canPartitionMemo(int[] nums) {
        // TODO
        return false;
    }

    // Step 3 · Tabulation (bottom-up): Loops instead of recursion. Base cases become the starting values.
    public boolean canPartitionTabulation(int[] nums) {
        // TODO
        return false;
    }

    // Step 4 · Space optimization: Keep only what the next step needs: two variables or the previous row.
    public boolean canPartitionSpaceOptimized(int[] nums) {
        // TODO
        return false;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q2_PartitionEqualSubsetSum();
        System.out.println("\n— Step 1 · Recursion —");
        check(() -> s.canPartitionRecursive(new int[] {1, 5, 11, 5}), true, "[1,5,11,5]");
        check(() -> s.canPartitionRecursive(new int[] {1, 2, 3, 5}), false, "[1,2,3,5]");
        System.out.println("\n— Step 2 · Memoization (top-down) —");
        check(() -> s.canPartitionMemo(new int[] {1, 5, 11, 5}), true, "[1,5,11,5]");
        check(() -> s.canPartitionMemo(new int[] {1, 2, 3, 5}), false, "[1,2,3,5]");
        System.out.println("\n— Step 3 · Tabulation (bottom-up) —");
        check(() -> s.canPartitionTabulation(new int[] {1, 5, 11, 5}), true, "[1,5,11,5]");
        check(() -> s.canPartitionTabulation(new int[] {1, 2, 3, 5}), false, "[1,2,3,5]");
        System.out.println("\n— Step 4 · Space optimization —");
        check(() -> s.canPartitionSpaceOptimized(new int[] {1, 5, 11, 5}), true, "[1,5,11,5]");
        check(() -> s.canPartitionSpaceOptimized(new int[] {1, 2, 3, 5}), false, "[1,2,3,5]");
        summary();
    }
}
