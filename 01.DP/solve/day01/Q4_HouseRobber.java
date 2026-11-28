package solve.day01;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 1 · Q4 · House Robber · Medium
 * https://leetcode.com/problems/house-robber/
 *
 * Houses in a row hold nums[i] money. You can't rob two adjacent houses. Return the most money you
 * can rob.
 *
 * Example 1:
 *   Input:  nums = [1,2,3,1]
 *   Output: 4
 *   Why:    Rob house 0 (1) and house 2 (3): 1 + 3 = 4.
 *
 * Example 2:
 *   Input:  nums = [2,7,9,3,1]
 *   Output: 12
 *   Why:    Rob houses 0, 2 and 4: 2 + 9 + 1 = 12.
 *
 * Constraints:
 *   - 1 <= nums.length <= 100
 *   - 0 <= nums[i] <= 400
 *
 * Solve it 4 times, one method per step: recursion → memoization → tabulation → space optimized.
 * Each step has its own tests below. See ../../study/02-recursion-to-space-optimized.md.
 *
 * Hint (only after 25 min stuck): Pick / not pick: f(i) = max(nums[i] + f(i-2), f(i-1)).
 */
public class Q4_HouseRobber {

    // Step 1 · Recursion: Brute force. Write the base case first, then try every choice.
    public int robRecursive(int[] nums) {
        // TODO
        return recurSol(nums,0);
    }

    public int recurSol(int [] nums, int i){
        if(i == nums.length - 1) return nums[i];
        if(i >= nums.length) return 0;

        int pick = nums[i] + recurSol(nums, i +2);
        int notPick =  recurSol(nums, i+1);

        return Math.max(pick , notPick);
    }

    // Step 2 · Memoization (top-down): Same recursion + a dp array (or map) so each state is solved once.
    public int robMemo(int[] nums) {
        int [] dp = new int[nums.length + 1];
        Arrays.fill(dp,-1);
        return memoizedSol(nums,0,dp);
    }

    public int memoizedSol(int [] nums, int i , int [] dp){
        if(i == nums.length - 1) return nums[i];
        if(i >= nums.length) return 0;
        if(dp[i] != -1) return dp[i];

        int pick = nums[i] + memoizedSol(nums, i +2,dp);
        int notPick =  memoizedSol(nums, i+1,dp);

        return dp[i] = Math.max(pick , notPick);
    }

    // Step 3 · Tabulation (bottom-up): Loops instead of recursion. Base cases become the starting values.
    public int robTabulation(int[] nums) {
        if(nums.length == 0) return 0 ;
        if(nums.length == 1) return nums[0];
        int [] dp = new int[nums.length + 1];
        dp[0] = nums[0];
        dp[1] = Math.max(nums[0], nums[1]);

        for(int i = 2;i < nums.length ; i++) {
            dp[i] = Math.max(dp[i-2] + nums[i] , dp[i-1]);
        }

        return dp[nums.length - 1];
    }

    // Step 4 · Space optimization: Keep only what the next step needs: two variables or the previous row.
    public int robSpaceOptimized(int[] nums) {
        if(nums.length == 0) return 0 ;
        if(nums.length == 1) return nums[0];

        int first = nums[0];
        int second = Math.max(nums[0], nums[1]);

        for(int i = 2;i < nums.length ; i++) {
            int temp = Math.max(first + nums[i] , second);
            first = second;
            second = temp;
        }

        return second;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q4_HouseRobber();
        System.out.println("\n— Step 1 · Recursion —");
        check(() -> s.robRecursive(new int[] {1, 2, 3, 1}), 4, "[1,2,3,1]");
        check(() -> s.robRecursive(new int[] {2, 7, 9, 3, 1}), 12, "[2,7,9,3,1]");
        check(() -> s.robRecursive(new int[] {5}), 5, "one house: rob it");
        check(() -> s.robRecursive(new int[] {2, 1}), 2, "two houses: take the bigger (first)");
        check(() -> s.robRecursive(new int[] {1, 2}), 2, "two houses: take the bigger (second)");
        check(() -> s.robRecursive(new int[] {0, 0, 0}), 0, "all zero → 0");
        check(() -> s.robRecursive(new int[] {0}), 0, "one empty house → 0");
        check(() -> s.robRecursive(new int[] {2, 1, 1, 2}), 4, "[2,1,1,2]: best skips two houses in a row (0 and 3)");
        check(() -> s.robRecursive(new int[] {5, 1, 1, 5}), 10, "[5,1,1,5] → 10, not just every other house");
        check(() -> s.robRecursive(new int[] {1, 3, 1, 3, 100}), 103, "a big house at the end changes the choice");
        check(() -> s.robRecursive(new int[] {4, 4, 4, 4, 4}), 12, "all equal, odd length");
        check(() -> s.robRecursive(new int[] {4, 4, 4, 4}), 8, "all equal, even length");
        check(() -> s.robRecursive(new int[] {400, 0, 400, 0, 400}), 1200, "max values");
        check(() -> s.robRecursive(rand(30, 0, 400, 11)), 3668, "30 random houses");
        System.out.println("\n— Step 2 · Memoization (top-down) —");
        check(() -> s.robMemo(new int[] {1, 2, 3, 1}), 4, "[1,2,3,1]");
        check(() -> s.robMemo(new int[] {2, 7, 9, 3, 1}), 12, "[2,7,9,3,1]");
        check(() -> s.robMemo(new int[] {5}), 5, "one house: rob it");
        check(() -> s.robMemo(new int[] {2, 1}), 2, "two houses: take the bigger (first)");
        check(() -> s.robMemo(new int[] {1, 2}), 2, "two houses: take the bigger (second)");
        check(() -> s.robMemo(new int[] {0, 0, 0}), 0, "all zero → 0");
        check(() -> s.robMemo(new int[] {0}), 0, "one empty house → 0");
        check(() -> s.robMemo(new int[] {2, 1, 1, 2}), 4, "[2,1,1,2]: best skips two houses in a row (0 and 3)");
        check(() -> s.robMemo(new int[] {5, 1, 1, 5}), 10, "[5,1,1,5] → 10, not just every other house");
        check(() -> s.robMemo(new int[] {1, 3, 1, 3, 100}), 103, "a big house at the end changes the choice");
        check(() -> s.robMemo(new int[] {4, 4, 4, 4, 4}), 12, "all equal, odd length");
        check(() -> s.robMemo(new int[] {4, 4, 4, 4}), 8, "all equal, even length");
        check(() -> s.robMemo(new int[] {400, 0, 400, 0, 400}), 1200, "max values");
        check(() -> s.robMemo(rand(30, 0, 400, 11)), 3668, "30 random houses");
        check(() -> s.robMemo(filled(100, 400)), 20000, "100 houses of 400 (plain recursion is too slow here)");
        check(() -> s.robMemo(rand(100, 0, 400, 9)), 11979, "100 random houses");
        System.out.println("\n— Step 3 · Tabulation (bottom-up) —");
        check(() -> s.robTabulation(new int[] {1, 2, 3, 1}), 4, "[1,2,3,1]");
        check(() -> s.robTabulation(new int[] {2, 7, 9, 3, 1}), 12, "[2,7,9,3,1]");
        check(() -> s.robTabulation(new int[] {5}), 5, "one house: rob it");
        check(() -> s.robTabulation(new int[] {2, 1}), 2, "two houses: take the bigger (first)");
        check(() -> s.robTabulation(new int[] {1, 2}), 2, "two houses: take the bigger (second)");
        check(() -> s.robTabulation(new int[] {0, 0, 0}), 0, "all zero → 0");
        check(() -> s.robTabulation(new int[] {0}), 0, "one empty house → 0");
        check(() -> s.robTabulation(new int[] {2, 1, 1, 2}), 4, "[2,1,1,2]: best skips two houses in a row (0 and 3)");
        check(() -> s.robTabulation(new int[] {5, 1, 1, 5}), 10, "[5,1,1,5] → 10, not just every other house");
        check(() -> s.robTabulation(new int[] {1, 3, 1, 3, 100}), 103, "a big house at the end changes the choice");
        check(() -> s.robTabulation(new int[] {4, 4, 4, 4, 4}), 12, "all equal, odd length");
        check(() -> s.robTabulation(new int[] {4, 4, 4, 4}), 8, "all equal, even length");
        check(() -> s.robTabulation(new int[] {400, 0, 400, 0, 400}), 1200, "max values");
        check(() -> s.robTabulation(rand(30, 0, 400, 11)), 3668, "30 random houses");
        check(() -> s.robTabulation(filled(100, 400)), 20000, "100 houses of 400 (plain recursion is too slow here)");
        check(() -> s.robTabulation(rand(100, 0, 400, 9)), 11979, "100 random houses");
        System.out.println("\n— Step 4 · Space optimization —");
        check(() -> s.robSpaceOptimized(new int[] {1, 2, 3, 1}), 4, "[1,2,3,1]");
        check(() -> s.robSpaceOptimized(new int[] {2, 7, 9, 3, 1}), 12, "[2,7,9,3,1]");
        check(() -> s.robSpaceOptimized(new int[] {5}), 5, "one house: rob it");
        check(() -> s.robSpaceOptimized(new int[] {2, 1}), 2, "two houses: take the bigger (first)");
        check(() -> s.robSpaceOptimized(new int[] {1, 2}), 2, "two houses: take the bigger (second)");
        check(() -> s.robSpaceOptimized(new int[] {0, 0, 0}), 0, "all zero → 0");
        check(() -> s.robSpaceOptimized(new int[] {0}), 0, "one empty house → 0");
        check(() -> s.robSpaceOptimized(new int[] {2, 1, 1, 2}), 4, "[2,1,1,2]: best skips two houses in a row (0 and 3)");
        check(() -> s.robSpaceOptimized(new int[] {5, 1, 1, 5}), 10, "[5,1,1,5] → 10, not just every other house");
        check(() -> s.robSpaceOptimized(new int[] {1, 3, 1, 3, 100}), 103, "a big house at the end changes the choice");
        check(() -> s.robSpaceOptimized(new int[] {4, 4, 4, 4, 4}), 12, "all equal, odd length");
        check(() -> s.robSpaceOptimized(new int[] {4, 4, 4, 4}), 8, "all equal, even length");
        check(() -> s.robSpaceOptimized(new int[] {400, 0, 400, 0, 400}), 1200, "max values");
        check(() -> s.robSpaceOptimized(rand(30, 0, 400, 11)), 3668, "30 random houses");
        check(() -> s.robSpaceOptimized(filled(100, 400)), 20000, "100 houses of 400 (plain recursion is too slow here)");
        check(() -> s.robSpaceOptimized(rand(100, 0, 400, 9)), 11979, "100 random houses");
        summary();
    }
}
