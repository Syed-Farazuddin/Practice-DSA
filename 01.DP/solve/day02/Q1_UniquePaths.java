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
 * Example 1:
 *   Input:  m = 3, n = 7
 *   Output: 28
 *   Why:    28 different right/down paths.
 *
 * Example 2:
 *   Input:  m = 3, n = 2
 *   Output: 3
 *   Why:    Right→Down→Down, Down→Right→Down, Down→Down→Right.
 *
 * Constraints:
 *   - 1 <= m, n <= 100
 *   - the answer is <= 2 * 10^9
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
        check(() -> s.uniquePathsRecursive(1, 1), 1, "1 x 1: already at the goal");
        check(() -> s.uniquePathsRecursive(1, 10), 1, "1 x 10: a single row, one path");
        check(() -> s.uniquePathsRecursive(10, 1), 1, "10 x 1: a single column, one path");
        check(() -> s.uniquePathsRecursive(2, 2), 2, "2 x 2");
        check(() -> s.uniquePathsRecursive(3, 3), 6, "3 x 3");
        check(() -> s.uniquePathsRecursive(7, 3), 28, "7 x 3 (same as 3 x 7)");
        check(() -> s.uniquePathsRecursive(10, 10), 48620, "10 x 10");
        System.out.println("\n— Step 2 · Memoization (top-down) —");
        check(() -> s.uniquePathsMemo(3, 7), 28, "3 x 7");
        check(() -> s.uniquePathsMemo(3, 2), 3, "3 x 2");
        check(() -> s.uniquePathsMemo(1, 1), 1, "1 x 1: already at the goal");
        check(() -> s.uniquePathsMemo(1, 10), 1, "1 x 10: a single row, one path");
        check(() -> s.uniquePathsMemo(10, 1), 1, "10 x 1: a single column, one path");
        check(() -> s.uniquePathsMemo(2, 2), 2, "2 x 2");
        check(() -> s.uniquePathsMemo(3, 3), 6, "3 x 3");
        check(() -> s.uniquePathsMemo(7, 3), 28, "7 x 3 (same as 3 x 7)");
        check(() -> s.uniquePathsMemo(10, 10), 48620, "10 x 10");
        check(() -> s.uniquePathsMemo(23, 12), 193536720, "23 x 12");
        check(() -> s.uniquePathsMemo(17, 18), 1166803110, "17 x 18 (answer close to 2 * 10^9)");
        check(() -> s.uniquePathsMemo(100, 1), 1, "100 x 1");
        System.out.println("\n— Step 3 · Tabulation (bottom-up) —");
        check(() -> s.uniquePathsTabulation(3, 7), 28, "3 x 7");
        check(() -> s.uniquePathsTabulation(3, 2), 3, "3 x 2");
        check(() -> s.uniquePathsTabulation(1, 1), 1, "1 x 1: already at the goal");
        check(() -> s.uniquePathsTabulation(1, 10), 1, "1 x 10: a single row, one path");
        check(() -> s.uniquePathsTabulation(10, 1), 1, "10 x 1: a single column, one path");
        check(() -> s.uniquePathsTabulation(2, 2), 2, "2 x 2");
        check(() -> s.uniquePathsTabulation(3, 3), 6, "3 x 3");
        check(() -> s.uniquePathsTabulation(7, 3), 28, "7 x 3 (same as 3 x 7)");
        check(() -> s.uniquePathsTabulation(10, 10), 48620, "10 x 10");
        check(() -> s.uniquePathsTabulation(23, 12), 193536720, "23 x 12");
        check(() -> s.uniquePathsTabulation(17, 18), 1166803110, "17 x 18 (answer close to 2 * 10^9)");
        check(() -> s.uniquePathsTabulation(100, 1), 1, "100 x 1");
        System.out.println("\n— Step 4 · Space optimization —");
        check(() -> s.uniquePathsSpaceOptimized(3, 7), 28, "3 x 7");
        check(() -> s.uniquePathsSpaceOptimized(3, 2), 3, "3 x 2");
        check(() -> s.uniquePathsSpaceOptimized(1, 1), 1, "1 x 1: already at the goal");
        check(() -> s.uniquePathsSpaceOptimized(1, 10), 1, "1 x 10: a single row, one path");
        check(() -> s.uniquePathsSpaceOptimized(10, 1), 1, "10 x 1: a single column, one path");
        check(() -> s.uniquePathsSpaceOptimized(2, 2), 2, "2 x 2");
        check(() -> s.uniquePathsSpaceOptimized(3, 3), 6, "3 x 3");
        check(() -> s.uniquePathsSpaceOptimized(7, 3), 28, "7 x 3 (same as 3 x 7)");
        check(() -> s.uniquePathsSpaceOptimized(10, 10), 48620, "10 x 10");
        check(() -> s.uniquePathsSpaceOptimized(23, 12), 193536720, "23 x 12");
        check(() -> s.uniquePathsSpaceOptimized(17, 18), 1166803110, "17 x 18 (answer close to 2 * 10^9)");
        check(() -> s.uniquePathsSpaceOptimized(100, 1), 1, "100 x 1");
        summary();
    }
}
