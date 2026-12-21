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
 * Example 1:
 *   Input:  triangle = [[2],[3,4],[6,5,7],[4,1,8,3]]
 *   Output: 11
 *   Why:    2 → 3 → 5 → 1 = 11.
 *
 * Constraints:
 *   - 1 <= triangle.length <= 200
 *   - triangle[i].length == i + 1
 *   - -10^4 <= triangle[i][j] <= 10^4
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
        return helper(triangle,0,0 );
    }

    private int helper(List<List<Integer>> triangle, int row, int col) {
        if (row == triangle.size() - 1) return triangle.get(row).get(col);  // bottom row

        int down      = helper(triangle, row + 1, col);
        int downRight = helper(triangle, row + 1, col + 1);

        return triangle.get(row).get(col) + Math.min(down, downRight);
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
        Check.section("Step 1 · Recursion");
        check(() -> s.minimumTotalRecursive(lists(new int[][] {{2}, {3, 4}, {6, 5, 7}, {4, 1, 8, 3}})), 11, "4 rows");
        check(() -> s.minimumTotalRecursive(lists(new int[][] {{-10}})), -10, "1 row");
        check(() -> s.minimumTotalRecursive(lists(new int[][] {{1}, {2, 3}})), 3, "2 rows: pick the smaller child");
        check(() -> s.minimumTotalRecursive(lists(new int[][] {{1}, {3, 2}})), 3, "2 rows: smaller child on the right");
        check(() -> s.minimumTotalRecursive(lists(new int[][] {{-1}, {2, 3}, {1, -1, -3}})),
                -1, "negatives: [-1],[2,3],[1,-1,-3] → -1");
        check(() -> s.minimumTotalRecursive(lists(new int[][] {{0}, {0, 0}, {0, 0, 0}})), 0, "all zeros");
        check(() -> s.minimumTotalRecursive(lists(new int[][] {{1}, {1, 100}, {100, 1, 100}, {100, 100, 1, 100}})),
                4, "zig-zag down the middle");
        check(() -> s.minimumTotalRecursive(lists(new int[][] {{1}, {100, 1}, {100, 100, 1}, {100, 100, 100, 1}})),
                4, "always step right");
        check(() -> s.minimumTotalRecursive(lists(new int[][] {{5}, {-4, 9}, {3, -8, 2}, {1, 6, -7, 4}})), -14, "mixed signs");
        Check.section("Step 2 · Memoization (top-down)");
        check(() -> s.minimumTotalMemo(lists(new int[][] {{2}, {3, 4}, {6, 5, 7}, {4, 1, 8, 3}})), 11, "4 rows");
        check(() -> s.minimumTotalMemo(lists(new int[][] {{-10}})), -10, "1 row");
        check(() -> s.minimumTotalMemo(lists(new int[][] {{1}, {2, 3}})), 3, "2 rows: pick the smaller child");
        check(() -> s.minimumTotalMemo(lists(new int[][] {{1}, {3, 2}})), 3, "2 rows: smaller child on the right");
        check(() -> s.minimumTotalMemo(lists(new int[][] {{-1}, {2, 3}, {1, -1, -3}})),
                -1, "negatives: [-1],[2,3],[1,-1,-3] → -1");
        check(() -> s.minimumTotalMemo(lists(new int[][] {{0}, {0, 0}, {0, 0, 0}})), 0, "all zeros");
        check(() -> s.minimumTotalMemo(lists(new int[][] {{1}, {1, 100}, {100, 1, 100}, {100, 100, 1, 100}})),
                4, "zig-zag down the middle");
        check(() -> s.minimumTotalMemo(lists(new int[][] {{1}, {100, 1}, {100, 100, 1}, {100, 100, 100, 1}})),
                4, "always step right");
        check(() -> s.minimumTotalMemo(lists(new int[][] {{5}, {-4, 9}, {3, -8, 2}, {1, 6, -7, 4}})), -14, "mixed signs");
        check(() -> s.minimumTotalMemo(lists(new int[][] {{-20}, {11, -13}, {1, 18, -6}, {-9, 8, -16, 1}, {-19, -2, 15, -9, 8}, {12, -12, 5, -19, -2, 15}, {2, 19, -5, 12, -12, 5, -19}, {-8, 9, -15, 2, 19, -5, 12, -12}, {-18, -1, 16, -8, 9, -15, 2, 19, -5}, {13, -11, 6, -18, -1, 16, -8, 9, -15, 2}, {3, 20, -4, 13, -11, 6, -18, -1, 16, -8, 9}, {-7, 10, -14, 3, 20, -4, 13, -11, 6, -18, -1, 16}, {-17, 0, 17, -7, 10, -14, 3, 20, -4, 13, -11, 6, -18}, {14, -10, 7, -17, 0, 17, -7, 10, -14, 3, 20, -4, 13, -11}, {4, -20, -3, 14, -10, 7, -17, 0, 17, -7, 10, -14, 3, 20, -4}})),
                -177, "15 rows");
        Check.section("Step 3 · Tabulation (bottom-up)");
        check(() -> s.minimumTotalTabulation(lists(new int[][] {{2}, {3, 4}, {6, 5, 7}, {4, 1, 8, 3}})), 11, "4 rows");
        check(() -> s.minimumTotalTabulation(lists(new int[][] {{-10}})), -10, "1 row");
        check(() -> s.minimumTotalTabulation(lists(new int[][] {{1}, {2, 3}})), 3, "2 rows: pick the smaller child");
        check(() -> s.minimumTotalTabulation(lists(new int[][] {{1}, {3, 2}})), 3, "2 rows: smaller child on the right");
        check(() -> s.minimumTotalTabulation(lists(new int[][] {{-1}, {2, 3}, {1, -1, -3}})),
                -1, "negatives: [-1],[2,3],[1,-1,-3] → -1");
        check(() -> s.minimumTotalTabulation(lists(new int[][] {{0}, {0, 0}, {0, 0, 0}})), 0, "all zeros");
        check(() -> s.minimumTotalTabulation(lists(new int[][] {{1}, {1, 100}, {100, 1, 100}, {100, 100, 1, 100}})),
                4, "zig-zag down the middle");
        check(() -> s.minimumTotalTabulation(lists(new int[][] {{1}, {100, 1}, {100, 100, 1}, {100, 100, 100, 1}})),
                4, "always step right");
        check(() -> s.minimumTotalTabulation(lists(new int[][] {{5}, {-4, 9}, {3, -8, 2}, {1, 6, -7, 4}})), -14, "mixed signs");
        check(() -> s.minimumTotalTabulation(lists(new int[][] {{-20}, {11, -13}, {1, 18, -6}, {-9, 8, -16, 1}, {-19, -2, 15, -9, 8}, {12, -12, 5, -19, -2, 15}, {2, 19, -5, 12, -12, 5, -19}, {-8, 9, -15, 2, 19, -5, 12, -12}, {-18, -1, 16, -8, 9, -15, 2, 19, -5}, {13, -11, 6, -18, -1, 16, -8, 9, -15, 2}, {3, 20, -4, 13, -11, 6, -18, -1, 16, -8, 9}, {-7, 10, -14, 3, 20, -4, 13, -11, 6, -18, -1, 16}, {-17, 0, 17, -7, 10, -14, 3, 20, -4, 13, -11, 6, -18}, {14, -10, 7, -17, 0, 17, -7, 10, -14, 3, 20, -4, 13, -11}, {4, -20, -3, 14, -10, 7, -17, 0, 17, -7, 10, -14, 3, 20, -4}})),
                -177, "15 rows");
        Check.section("Step 4 · Space optimization");
        check(() -> s.minimumTotalSpaceOptimized(lists(new int[][] {{2}, {3, 4}, {6, 5, 7}, {4, 1, 8, 3}})), 11, "4 rows");
        check(() -> s.minimumTotalSpaceOptimized(lists(new int[][] {{-10}})), -10, "1 row");
        check(() -> s.minimumTotalSpaceOptimized(lists(new int[][] {{1}, {2, 3}})), 3, "2 rows: pick the smaller child");
        check(() -> s.minimumTotalSpaceOptimized(lists(new int[][] {{1}, {3, 2}})), 3, "2 rows: smaller child on the right");
        check(() -> s.minimumTotalSpaceOptimized(lists(new int[][] {{-1}, {2, 3}, {1, -1, -3}})),
                -1, "negatives: [-1],[2,3],[1,-1,-3] → -1");
        check(() -> s.minimumTotalSpaceOptimized(lists(new int[][] {{0}, {0, 0}, {0, 0, 0}})), 0, "all zeros");
        check(() -> s.minimumTotalSpaceOptimized(lists(new int[][] {{1}, {1, 100}, {100, 1, 100}, {100, 100, 1, 100}})),
                4, "zig-zag down the middle");
        check(() -> s.minimumTotalSpaceOptimized(lists(new int[][] {{1}, {100, 1}, {100, 100, 1}, {100, 100, 100, 1}})),
                4, "always step right");
        check(() -> s.minimumTotalSpaceOptimized(lists(new int[][] {{5}, {-4, 9}, {3, -8, 2}, {1, 6, -7, 4}})),
                -14, "mixed signs");
        check(() -> s.minimumTotalSpaceOptimized(lists(new int[][] {{-20}, {11, -13}, {1, 18, -6}, {-9, 8, -16, 1}, {-19, -2, 15, -9, 8}, {12, -12, 5, -19, -2, 15}, {2, 19, -5, 12, -12, 5, -19}, {-8, 9, -15, 2, 19, -5, 12, -12}, {-18, -1, 16, -8, 9, -15, 2, 19, -5}, {13, -11, 6, -18, -1, 16, -8, 9, -15, 2}, {3, 20, -4, 13, -11, 6, -18, -1, 16, -8, 9}, {-7, 10, -14, 3, 20, -4, 13, -11, 6, -18, -1, 16}, {-17, 0, 17, -7, 10, -14, 3, 20, -4, 13, -11, 6, -18}, {14, -10, 7, -17, 0, 17, -7, 10, -14, 3, 20, -4, 13, -11}, {4, -20, -3, 14, -10, 7, -17, 0, 17, -7, 10, -14, 3, 20, -4}})),
                -177, "15 rows");
        summary();
    }
}
