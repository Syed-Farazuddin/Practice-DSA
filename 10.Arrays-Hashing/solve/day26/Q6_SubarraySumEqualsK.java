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
        return 0;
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
        summary();
    }
}
