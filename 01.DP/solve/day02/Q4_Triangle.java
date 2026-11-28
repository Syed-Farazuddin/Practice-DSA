package solve.day02;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 2 · Q4 · Triangle · Medium
 * https://leetcode.com/problems/triangle/
 *
 * Return the minimum path sum from the top of the triangle to the bottom. From index i on one row
 * you can move to index i or i+1 on the next row.
 *
 * Solve it 4 times, one method per step: recursion → memoization → tabulation → space optimized.
 * Each step has its own tests below. See ../../study/02-recursion-to-space-optimized.md.
 *
 * Hint (only after 25 min stuck): The end is not fixed, the start is. Recurse from the top;
 * tabulate from the bottom row up.
 */
public class Q4_Triangle {

    // Step 1 · Recursion: Brute force. Write the base case first, then try every choice.
    public int minimumTotalRecursive(List<List<Integer>> triangle) {
        // TODO
        return 0;
    }

    // Step 2 · Memoization (top-down): Same recursion + a dp array (or map) so each state is solved once.
    public int minimumTotalMemo(List<List<Integer>> triangle) {
        // TODO
        return 0;
    }

    // Step 3 · Tabulation (bottom-up): Loops instead of recursion. Base cases become the starting values.
    public int minimumTotalTabulation(List<List<Integer>> triangle) {
        // TODO
        return 0;
    }

    // Step 4 · Space optimization: Keep only what the next step needs: two variables or the previous row.
    public int minimumTotalSpaceOptimized(List<List<Integer>> triangle) {
        // TODO
        return 0;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q4_Triangle();
        System.out.println("\n— Step 1 · Recursion —");
        check(() -> s.minimumTotalRecursive(lists(new int[][] {{2}, {3, 4}, {6, 5, 7}, {4, 1, 8, 3}})), 11, "4 rows");
        check(() -> s.minimumTotalRecursive(lists(new int[][] {{-10}})), -10, "1 row");
        System.out.println("\n— Step 2 · Memoization (top-down) —");
        check(() -> s.minimumTotalMemo(lists(new int[][] {{2}, {3, 4}, {6, 5, 7}, {4, 1, 8, 3}})), 11, "4 rows");
        check(() -> s.minimumTotalMemo(lists(new int[][] {{-10}})), -10, "1 row");
        System.out.println("\n— Step 3 · Tabulation (bottom-up) —");
        check(() -> s.minimumTotalTabulation(lists(new int[][] {{2}, {3, 4}, {6, 5, 7}, {4, 1, 8, 3}})), 11, "4 rows");
        check(() -> s.minimumTotalTabulation(lists(new int[][] {{-10}})), -10, "1 row");
        System.out.println("\n— Step 4 · Space optimization —");
        check(() -> s.minimumTotalSpaceOptimized(lists(new int[][] {{2}, {3, 4}, {6, 5, 7}, {4, 1, 8, 3}})), 11, "4 rows");
        check(() -> s.minimumTotalSpaceOptimized(lists(new int[][] {{-10}})), -10, "1 row");
        summary();
    }
}
