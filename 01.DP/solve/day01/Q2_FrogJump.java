package solve.day01;

import com.sun.source.tree.UsesTree;
import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 1 · Q2 · Frog Jump · Easy
 * https://www.naukri.com/code360/problems/frog-jump_3621012
 *
 * A frog starts on stair 0 and wants to reach stair n-1. From stair i it can jump to i+1 or i+2. A
 * jump from i to j costs |heights[i] - heights[j]|. Return the minimum total cost.
 *
 * Example 1:
 *   Input:  heights = [10,20,30,10]
 *   Output: 20
 *   Why:    0→1 costs 10, then 1→3 costs |20-10| = 10. Total 20.
 *
 * Example 2:
 *   Input:  heights = [10,50,10]
 *   Output: 0
 *   Why:    Jump 0→2 directly: |10-10| = 0. Going through stair 1 would cost 80.
 *
 * Constraints:
 *   - 1 <= n <= 100000
 *   - 0 <= heights[i] <= 10000
 *
 * Solve it 4 times, one method per step: recursion → memoization → tabulation → space optimized.
 * Each step has its own tests below. See ../../study/02-recursion-to-space-optimized.md.
 *
 * Hint (only after 25 min stuck): f(i) = min(f(i-1) + |h[i]-h[i-1]|, f(i-2) + |h[i]-h[i-2]|).
 */
public class Q2_FrogJump {

    // Step 1 · Recursion: Brute force. Write the base case first, then try every choice.
    public int minCostRecursive(int[] heights) {
        return recursionMethod(heights,0);
    }


    public int recursionMethod(int[] a, int i) {

        if (i == a.length - 1) return 0;

        if (i >= a.length) return Integer.MAX_VALUE;

        int firstStep = recursionMethod(a, i + 1)
                + Math.abs(a[i] - a[i + 1]);

        int secondStep = Integer.MAX_VALUE;

        if (i + 2 < a.length) {
            secondStep = recursionMethod(a, i + 2)
                    + Math.abs(a[i] - a[i + 2]);
        }

        return Math.min(firstStep, secondStep);
    }
    // Step 2 · Memoization (top-down): Same recursion + a dp array (or map) so each state is solved once.
    public int minCostMemo(int[] heights) {
        int [] dp = new int[heights.length ];
        Arrays.fill(dp,-1);
        return memoizedSolution(heights,0, dp);
    }

    public int memoizedSolution(int [] a , int i , int [] dp){
        if (i == a.length - 1) return 0;
        if(dp[i] != -1) return  dp[i];

        int firstStep = memoizedSolution(a, i + 1,dp)
                + Math.abs(a[i] - a[i + 1]);

        int secondStep = Integer.MAX_VALUE;

        if (i + 2 < a.length) {
            secondStep = memoizedSolution(a, i + 2,dp)
                    + Math.abs(a[i] - a[i + 2]);
        }

        return dp[i] = Math.min(firstStep,secondStep);
    }

    // Step 3 · Tabulation (bottom-up): Loops instead of recursion. Base cases become the starting values.
    public int minCostTabulation(int[] heights) {
        int [] dp = new int[heights.length];
        if(heights.length <= 1) return 0;
        dp[0] = 0;
        dp[1] = Math.abs(heights[0] - heights[1]);

        for(int i = 2; i < heights.length; i++) {
            dp[i] = Math.min(dp[i-1] + Math.abs(heights[i] - heights[i-1]), dp[i-2] + Math.abs(heights[i] - heights[i-2]));
        }
        return dp[heights.length - 1];
    }

    // Step 4 · Space optimization: Keep only what the next step needs: two variables or the previous row.
    public int minCostSpaceOptimized(int[] heights) {
        if(heights.length <= 1) return 0;
       int first= 0;
        int second = Math.abs(heights[0] - heights[1]);

        for(int i = 2; i < heights.length; i++) {
            int temp = Math.min(second + Math.abs(heights[i] - heights[i-1]), first + Math.abs(heights[i] - heights[i-2]));;
            first = second;
            second = temp;
        }
        return second;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q2_FrogJump();
        System.out.println("\n— Step 1 · Recursion —");
        check(() -> s.minCostRecursive(new int[] {10, 20, 30, 10}), 20, "[10,20,30,10]");
        check(() -> s.minCostRecursive(new int[] {10, 50, 10}), 0, "[10,50,10]");
        check(() -> s.minCostRecursive(new int[] {7, 4, 4, 2, 6, 6, 3, 4}), 7, "[7,4,4,2,6,6,3,4]");
        check(() -> s.minCostRecursive(new int[] {5}), 0, "one stair: already there, cost 0");
        check(() -> s.minCostRecursive(new int[] {5, 9}), 4, "two stairs: one jump");
        check(() -> s.minCostRecursive(new int[] {3, 3, 3, 3, 3}), 0, "all heights equal → 0");
        check(() -> s.minCostRecursive(new int[] {30, 10, 60, 10, 60, 50}), 40, "[30,10,60,10,60,50] → 40");
        check(() -> s.minCostRecursive(new int[] {1, 2, 3, 4, 5, 6}), 5, "strictly increasing");
        check(() -> s.minCostRecursive(new int[] {0, 10000, 0, 10000, 0}), 0, "zig-zag: skipping every other stair is free");
        check(() -> s.minCostRecursive(new int[] {10000, 0}), 10000, "max height difference");
        check(() -> s.minCostRecursive(rand(25, 0, 100, 7)), 409, "25 random stairs");
        System.out.println("\n— Step 2 · Memoization (top-down) —");
        check(() -> s.minCostMemo(new int[] {10, 20, 30, 10}), 20, "[10,20,30,10]");
        check(() -> s.minCostMemo(new int[] {10, 50, 10}), 0, "[10,50,10]");
        check(() -> s.minCostMemo(new int[] {7, 4, 4, 2, 6, 6, 3, 4}), 7, "[7,4,4,2,6,6,3,4]");
        check(() -> s.minCostMemo(new int[] {5}), 0, "one stair: already there, cost 0");
        check(() -> s.minCostMemo(new int[] {5, 9}), 4, "two stairs: one jump");
        check(() -> s.minCostMemo(new int[] {3, 3, 3, 3, 3}), 0, "all heights equal → 0");
        check(() -> s.minCostMemo(new int[] {30, 10, 60, 10, 60, 50}), 40, "[30,10,60,10,60,50] → 40");
        check(() -> s.minCostMemo(new int[] {1, 2, 3, 4, 5, 6}), 5, "strictly increasing");
        check(() -> s.minCostMemo(new int[] {0, 10000, 0, 10000, 0}), 0, "zig-zag: skipping every other stair is free");
        check(() -> s.minCostMemo(new int[] {10000, 0}), 10000, "max height difference");
        check(() -> s.minCostMemo(rand(25, 0, 100, 7)), 409, "25 random stairs");
        check(() -> s.minCostMemo(rand(100000, 0, 10000, 42)), 116811014, "100000 stairs (needs O(n))");
        System.out.println("\n— Step 3 · Tabulation (bottom-up) —");
        check(() -> s.minCostTabulation(new int[] {10, 20, 30, 10}), 20, "[10,20,30,10]");
        check(() -> s.minCostTabulation(new int[] {10, 50, 10}), 0, "[10,50,10]");
        check(() -> s.minCostTabulation(new int[] {7, 4, 4, 2, 6, 6, 3, 4}), 7, "[7,4,4,2,6,6,3,4]");
        check(() -> s.minCostTabulation(new int[] {5}), 0, "one stair: already there, cost 0");
        check(() -> s.minCostTabulation(new int[] {5, 9}), 4, "two stairs: one jump");
        check(() -> s.minCostTabulation(new int[] {3, 3, 3, 3, 3}), 0, "all heights equal → 0");
        check(() -> s.minCostTabulation(new int[] {30, 10, 60, 10, 60, 50}), 40, "[30,10,60,10,60,50] → 40");
        check(() -> s.minCostTabulation(new int[] {1, 2, 3, 4, 5, 6}), 5, "strictly increasing");
        check(() -> s.minCostTabulation(new int[] {0, 10000, 0, 10000, 0}), 0, "zig-zag: skipping every other stair is free");
        check(() -> s.minCostTabulation(new int[] {10000, 0}), 10000, "max height difference");
        check(() -> s.minCostTabulation(rand(25, 0, 100, 7)), 409, "25 random stairs");
        check(() -> s.minCostTabulation(rand(100000, 0, 10000, 42)), 116811014, "100000 stairs (needs O(n))");
        System.out.println("\n— Step 4 · Space optimization —");
        check(() -> s.minCostSpaceOptimized(new int[] {10, 20, 30, 10}), 20, "[10,20,30,10]");
        check(() -> s.minCostSpaceOptimized(new int[] {10, 50, 10}), 0, "[10,50,10]");
        check(() -> s.minCostSpaceOptimized(new int[] {7, 4, 4, 2, 6, 6, 3, 4}), 7, "[7,4,4,2,6,6,3,4]");
        check(() -> s.minCostSpaceOptimized(new int[] {5}), 0, "one stair: already there, cost 0");
        check(() -> s.minCostSpaceOptimized(new int[] {5, 9}), 4, "two stairs: one jump");
        check(() -> s.minCostSpaceOptimized(new int[] {3, 3, 3, 3, 3}), 0, "all heights equal → 0");
        check(() -> s.minCostSpaceOptimized(new int[] {30, 10, 60, 10, 60, 50}), 40, "[30,10,60,10,60,50] → 40");
        check(() -> s.minCostSpaceOptimized(new int[] {1, 2, 3, 4, 5, 6}), 5, "strictly increasing");
        check(() -> s.minCostSpaceOptimized(new int[] {0, 10000, 0, 10000, 0}), 0, "zig-zag: skipping every other stair is free");
        check(() -> s.minCostSpaceOptimized(new int[] {10000, 0}), 10000, "max height difference");
        check(() -> s.minCostSpaceOptimized(rand(25, 0, 100, 7)), 409, "25 random stairs");
        check(() -> s.minCostSpaceOptimized(rand(100000, 0, 10000, 42)), 116811014, "100000 stairs (needs O(n))");
        summary();
    }
}
