package solve.day01;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 1 · Q5 · House Robber II · Medium
 * https://leetcode.com/problems/house-robber-ii/
 *
 * Same as House Robber, but the houses are in a circle: the first and last house are neighbours.
 *
 * Solve it 4 times, one method per step: recursion → memoization → tabulation → space optimized.
 * Each step has its own tests below. See ../../study/02-recursion-to-space-optimized.md.
 *
 * Hint (only after 25 min stuck): Run House Robber twice: once without the last house, once
 * without the first. Take the max.
 */
public class Q5_HouseRobberII {

    // Step 1 · Recursion: Brute force. Write the base case first, then try every choice.
    public int robRecursive(int[] nums) {
        // TODO
        return 0;
    }

    // Step 2 · Memoization (top-down): Same recursion + a dp array (or map) so each state is solved once.
    public int robMemo(int[] nums) {
        // TODO
        return 0;
    }

    // Step 3 · Tabulation (bottom-up): Loops instead of recursion. Base cases become the starting values.
    public int robTabulation(int[] nums) {
        // TODO
        return 0;
    }

    // Step 4 · Space optimization: Keep only what the next step needs: two variables or the previous row.
    public int robSpaceOptimized(int[] nums) {
        // TODO
        return 0;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q5_HouseRobberII();
        System.out.println("\n— Step 1 · Recursion —");
        check(() -> s.robRecursive(new int[] {2, 3, 2}), 3, "[2,3,2]");
        check(() -> s.robRecursive(new int[] {1, 2, 3, 1}), 4, "[1,2,3,1]");
        check(() -> s.robRecursive(new int[] {1, 2, 3}), 3, "[1,2,3]");
        check(() -> s.robRecursive(new int[] {7}), 7, "one house");
        System.out.println("\n— Step 2 · Memoization (top-down) —");
        check(() -> s.robMemo(new int[] {2, 3, 2}), 3, "[2,3,2]");
        check(() -> s.robMemo(new int[] {1, 2, 3, 1}), 4, "[1,2,3,1]");
        check(() -> s.robMemo(new int[] {1, 2, 3}), 3, "[1,2,3]");
        check(() -> s.robMemo(new int[] {7}), 7, "one house");
        System.out.println("\n— Step 3 · Tabulation (bottom-up) —");
        check(() -> s.robTabulation(new int[] {2, 3, 2}), 3, "[2,3,2]");
        check(() -> s.robTabulation(new int[] {1, 2, 3, 1}), 4, "[1,2,3,1]");
        check(() -> s.robTabulation(new int[] {1, 2, 3}), 3, "[1,2,3]");
        check(() -> s.robTabulation(new int[] {7}), 7, "one house");
        System.out.println("\n— Step 4 · Space optimization —");
        check(() -> s.robSpaceOptimized(new int[] {2, 3, 2}), 3, "[2,3,2]");
        check(() -> s.robSpaceOptimized(new int[] {1, 2, 3, 1}), 4, "[1,2,3,1]");
        check(() -> s.robSpaceOptimized(new int[] {1, 2, 3}), 3, "[1,2,3]");
        check(() -> s.robSpaceOptimized(new int[] {7}), 7, "one house");
        summary();
    }
}
