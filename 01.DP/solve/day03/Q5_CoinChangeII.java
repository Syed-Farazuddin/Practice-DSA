package solve.day03;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 3 · Q5 · Coin Change II · Medium
 * https://leetcode.com/problems/coin-change-ii/
 *
 * Return the number of combinations of coins that make up amount (unlimited coins of each kind).
 *
 * Solve it 4 times, one method per step: recursion → memoization → tabulation → space optimized.
 * Each step has its own tests below. See ../../study/02-recursion-to-space-optimized.md.
 *
 * Hint (only after 25 min stuck): Same shape as Coin Change, but add the counts instead of taking
 * the min.
 */
public class Q5_CoinChangeII {

    // Step 1 · Recursion: Brute force. Write the base case first, then try every choice.
    public int changeRecursive(int amount, int[] coins) {
        // TODO
        return 0;
    }

    // Step 2 · Memoization (top-down): Same recursion + a dp array (or map) so each state is solved once.
    public int changeMemo(int amount, int[] coins) {
        // TODO
        return 0;
    }

    // Step 3 · Tabulation (bottom-up): Loops instead of recursion. Base cases become the starting values.
    public int changeTabulation(int amount, int[] coins) {
        // TODO
        return 0;
    }

    // Step 4 · Space optimization: Keep only what the next step needs: two variables or the previous row.
    public int changeSpaceOptimized(int amount, int[] coins) {
        // TODO
        return 0;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q5_CoinChangeII();
        System.out.println("\n— Step 1 · Recursion —");
        check(() -> s.changeRecursive(5, new int[] {1, 2, 5}), 4, "amount 5");
        check(() -> s.changeRecursive(3, new int[] {2}), 0, "amount 3 with only 2s");
        check(() -> s.changeRecursive(10, new int[] {10}), 1, "amount 10");
        System.out.println("\n— Step 2 · Memoization (top-down) —");
        check(() -> s.changeMemo(5, new int[] {1, 2, 5}), 4, "amount 5");
        check(() -> s.changeMemo(3, new int[] {2}), 0, "amount 3 with only 2s");
        check(() -> s.changeMemo(10, new int[] {10}), 1, "amount 10");
        System.out.println("\n— Step 3 · Tabulation (bottom-up) —");
        check(() -> s.changeTabulation(5, new int[] {1, 2, 5}), 4, "amount 5");
        check(() -> s.changeTabulation(3, new int[] {2}), 0, "amount 3 with only 2s");
        check(() -> s.changeTabulation(10, new int[] {10}), 1, "amount 10");
        System.out.println("\n— Step 4 · Space optimization —");
        check(() -> s.changeSpaceOptimized(5, new int[] {1, 2, 5}), 4, "amount 5");
        check(() -> s.changeSpaceOptimized(3, new int[] {2}), 0, "amount 3 with only 2s");
        check(() -> s.changeSpaceOptimized(10, new int[] {10}), 1, "amount 10");
        summary();
    }
}
