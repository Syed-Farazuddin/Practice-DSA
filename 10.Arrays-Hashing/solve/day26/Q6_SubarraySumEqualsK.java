package solve.day26;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 26 · Q6 · Subarray Sum Equals K · Medium
 * https://leetcode.com/problems/subarray-sum-equals-k/
 *
 * Count the contiguous subarrays whose sum equals k (numbers may be negative).
 *
 * Example 1:
 *   Input:  nums = [1,1,1], k = 2
 *   Output: 2
 *   Why:    [1,1] at indexes 0-1 and 1-2.
 *
 * Example 2:
 *   Input:  nums = [1,2,3], k = 3
 *   Output: 2
 *   Why:    [1,2] and [3].
 *
 * Constraints:
 *   - 1 <= nums.length <= 2 * 10^4
 *   - -1000 <= nums[i] <= 1000
 *   - -10^7 <= k <= 10^7
 *
 * Hint (only after 25 min stuck): Prefix sums + HashMap of how often each prefix sum appeared.
 * Seed it with {0: 1}.
 */
public class Q6_SubarraySumEqualsK {

    public int subarraySum(int[] nums, int k) {
        // TODO
        return bruteForceMethod(nums,k);
    }

    public int bruteForceMethod(int [] nums , int k){
        int result = 0;

        for(int i = 0; i < nums.length ; i++){
            int currSum = 0;
            for(int j = i ; j < nums.length; j++){
                currSum += nums[j];
                if(currSum == k ){
                    result++;
                }
            }


        }

        return  result;
    }

    // Better approach 1: prefix sums + HashMap. O(n) time, O(n) space.
    // Let prefix[j] = sum of nums[0..j]. The subarray (i, j] sums to k exactly when
    // prefix[i] = prefix[j] - k. So at each j, count how many earlier prefixes equal prefix[j] - k.
    // Negative numbers are fine here, because we look up earlier prefixes instead of moving a window.
    public int betterApproach1(int[] nums, int k) {
        Map<Integer, Integer> prefixCount = new HashMap<>();
        prefixCount.put(0, 1);                     // the empty prefix before index 0

        int sum = 0;
        int count = 0;
        for (int num : nums) {
            sum += num;
            count += prefixCount.getOrDefault(sum - k, 0);
            prefixCount.merge(sum, 1, Integer::sum);
        }
        return count;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q6_SubarraySumEqualsK();
        check(() -> s.subarraySum(new int[] {1, 1, 1}, 2), 2, "example 1");
        check(() -> s.subarraySum(new int[] {1, 2, 3}, 3), 2, "example 2");
        check(() -> s.subarraySum(new int[] {1, -1, 0}, 0), 3, "negatives");
        check(() -> s.subarraySum(new int[] {5}, 5), 1, "single element equals k");
        check(() -> s.subarraySum(new int[] {5}, 0), 0, "single element, k = 0");
        check(() -> s.subarraySum(new int[] {0, 0, 0}, 0), 6, "all zeros: every subarray → 6");
        check(() -> s.subarraySum(new int[] {1, 2, 1, 2, 1}, 3), 4, "[1,2,1,2,1], k = 3");
        check(() -> s.subarraySum(new int[] {-1, -1, 1}, 0), 1, "[-1,-1,1], k = 0");
        check(() -> s.subarraySum(new int[] {3, 4, 7, 2, -3, 1, 4, 2}, 7), 4, "[3,4,7,2,-3,1,4,2], k = 7 → 4");
        check(() -> s.subarraySum(new int[] {1, 2, 3}, -3), 0, "negative k, no match");
        check(() -> s.subarraySum(new int[] {1000, 1000, 1000, 1000, 1000}, 10000000), 0, "k too big");
        check(() -> s.subarraySum(rand(20000, -1000, 1000, 2), 0), 3136, "20000 random numbers (O(n^2) is too slow)");

        // betterApproach1 — same cases
        check(() -> s.betterApproach1(new int[] {1, 1, 1}, 2), 2, "[b1] example 1");
        check(() -> s.betterApproach1(new int[] {1, 2, 3}, 3), 2, "[b1] example 2");
        check(() -> s.betterApproach1(new int[] {1, -1, 0}, 0), 3, "[b1] negatives");
        check(() -> s.betterApproach1(new int[] {5}, 5), 1, "[b1] single element equals k");
        check(() -> s.betterApproach1(new int[] {5}, 0), 0, "[b1] single element, k = 0");
        check(() -> s.betterApproach1(new int[] {0, 0, 0}, 0), 6, "[b1] all zeros → 6");
        check(() -> s.betterApproach1(new int[] {1, 2, 1, 2, 1}, 3), 4, "[b1] [1,2,1,2,1], k = 3");
        check(() -> s.betterApproach1(new int[] {-1, -1, 1}, 0), 1, "[b1] [-1,-1,1], k = 0");
        check(() -> s.betterApproach1(new int[] {3, 4, 7, 2, -3, 1, 4, 2}, 7), 4, "[b1] [3,4,7,2,-3,1,4,2], k = 7 → 4");
        check(() -> s.betterApproach1(new int[] {1, 2, 3}, -3), 0, "[b1] negative k, no match");
        check(() -> s.betterApproach1(new int[] {1000, 1000, 1000, 1000, 1000}, 10000000), 0, "[b1] k too big");
        check(() -> s.betterApproach1(rand(20000, -1000, 1000, 2), 0), 3136, "[b1] 20000 random numbers");
        summary();
    }
}
