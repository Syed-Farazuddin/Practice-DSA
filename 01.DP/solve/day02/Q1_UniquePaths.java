package solve.day02;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 2 · Q1 · Unique Paths · Medium
 * https://leetcode.com/problems/unique-paths/
 *
 * A robot starts at the top-left of an m x n grid and can only move right or down. How many paths
 * reach the bottom-right corner?
 *
 * Solve it 4 times, one method per step: recursion → memoization → tabulation → space optimized.
 * Each step has its own tests below. See ../../study/02-recursion-to-space-optimized.md.
 *
 * Hint (only after 25 min stuck): f(i, j) = f(i-1, j) + f(i, j-1). Step 4: keep one previous row.
 */
public class Q1_UniquePaths {

    // Step 1 · Recursion: Brute force. Write the base case first, then try every choice.
    public int uniquePathsRecursive(int m, int n) {
        // TODO
        return 0;
    }

    // Step 2 · Memoization (top-down): Same recursion + a dp array (or map) so each state is solved once.
    public int uniquePathsMemo(int m, int n) {
        // TODO
        return 0;
    }

    // Step 3 · Tabulation (bottom-up): Loops instead of recursion. Base cases become the starting values.
    public int uniquePathsTabulation(int m, int n) {
        // TODO
        return 0;
    }

    // Step 4 · Space optimization: Keep only what the next step needs: two variables or the previous row.
    public int uniquePathsSpaceOptimized(int m, int n) {
        // TODO
        return 0;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q1_UniquePaths();
        System.out.println("\n— Step 1 · Recursion —");
        check(() -> s.uniquePathsRecursive(3, 7), 28, "3 x 7");
        check(() -> s.uniquePathsRecursive(3, 2), 3, "3 x 2");
        check(() -> s.uniquePathsRecursive(1, 1), 1, "1 x 1");
        System.out.println("\n— Step 2 · Memoization (top-down) —");
        check(() -> s.uniquePathsMemo(3, 7), 28, "3 x 7");
        check(() -> s.uniquePathsMemo(3, 2), 3, "3 x 2");
        check(() -> s.uniquePathsMemo(1, 1), 1, "1 x 1");
        System.out.println("\n— Step 3 · Tabulation (bottom-up) —");
        check(() -> s.uniquePathsTabulation(3, 7), 28, "3 x 7");
        check(() -> s.uniquePathsTabulation(3, 2), 3, "3 x 2");
        check(() -> s.uniquePathsTabulation(1, 1), 1, "1 x 1");
        System.out.println("\n— Step 4 · Space optimization —");
        check(() -> s.uniquePathsSpaceOptimized(3, 7), 28, "3 x 7");
        check(() -> s.uniquePathsSpaceOptimized(3, 2), 3, "3 x 2");
        check(() -> s.uniquePathsSpaceOptimized(1, 1), 1, "1 x 1");
        summary();
    }
}
