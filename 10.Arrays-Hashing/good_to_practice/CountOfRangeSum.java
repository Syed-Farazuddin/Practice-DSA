package good_to_practice;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Extra 6 · Count of Range Sum · Hard
 * https://leetcode.com/problems/count-of-range-sum/
 *
 * Count the subarrays whose sum lies in [lower, upper].
 *
 * Example 1:
 *   Input:  nums = [-2,5,-1], lower = -2, upper = 2
 *   Output: 3
 *   Why:    Ranges [0,0], [2,2] and [0,2] sum to -2, -1 and 2.
 *
 * Constraints:
 *   - 1 <= nums.length <= 10^5
 *   - -2^31 <= nums[i] <= 2^31 - 1
 *   - -10^5 <= lower <= upper <= 10^5
 *   - the answer fits in int
 *
 * Hint (only after 25 min stuck): Prefix sums (long), then merge sort counting pairs j > i with
 * lower <= P[j] - P[i] <= upper.
 */
public class CountOfRangeSum {

    public int countRangeSum(int[] nums, int lower, int upper) {
        // TODO
        return 0;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new CountOfRangeSum();
        check(() -> s.countRangeSum(new int[] {-2, 5, -1}, -2, 2), 3, "example 1");
        check(() -> s.countRangeSum(new int[] {0}, 0, 0), 1, "example 2");
        check(() -> s.countRangeSum(new int[] {5}, 0, 4), 0, "single number out of range");
        check(() -> s.countRangeSum(new int[] {0, 0, 0}, 0, 0), 6, "all zeros → 6");
        check(() -> s.countRangeSum(new int[] {1, 2, 3}, 3, 3), 2, "exact sum");
        check(() -> s.countRangeSum(new int[] {-1, 1}, 0, 0), 1, "cancels out");
        check(() -> s.countRangeSum(new int[] {-2147483647, 0, -2147483647, 2147483647}, -564, 3864),
                3, "sums overflow int (use long)");
        check(() -> s.countRangeSum(new int[] {2147483647, -2147483648, -1, 0}, -1, 0), 4, "Integer.MIN_VALUE and MAX_VALUE");
        check(() -> s.countRangeSum(new int[] {1, -1, 1, -1}, -1, 1), 10, "alternating");
        check(() -> s.countRangeSum(rand(20000, -1000, 1000, 9), -500, 500),
                1847600, "20000 random numbers (O(n^2) is too slow)");
        summary();
    }
}
