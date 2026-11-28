package good_to_practice;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Extra 6 · Minimum XOR Sum of Two Arrays · Hard
 * https://leetcode.com/problems/minimum-xor-sum-of-two-arrays/
 *
 * Rearrange nums2 to minimise the sum of nums1[i] XOR nums2[i]. Return that minimum. (n <= 14)
 *
 * Example 1:
 *   Input:  nums1 = [1,2], nums2 = [2,3]
 *   Output: 2
 *   Why:    Rearrange nums2 to [3, 2]: (1 XOR 3) + (2 XOR 2) = 2 + 0 = 2.
 *
 * Constraints:
 *   - 1 <= n <= 14
 *   - 0 <= nums1[i], nums2[i] <= 10^7
 *
 * Hint (only after 25 min stuck): Bitmask DP: dp[mask] where mask = which nums2 items are used; i
 * = bitCount(mask) is the next nums1 index.
 */
public class MinimumXORSumOfTwoArrays {

    public int minimumXORSum(int[] nums1, int[] nums2) {
        // TODO
        return 0;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new MinimumXORSumOfTwoArrays();
        check(() -> s.minimumXORSum(new int[] {1, 2}, new int[] {2, 3}), 2, "[1,2] / [2,3]");
        check(() -> s.minimumXORSum(new int[] {1, 0, 3}, new int[] {5, 3, 4}), 8, "[1,0,3] / [5,3,4]");
        check(() -> s.minimumXORSum(new int[] {5}, new int[] {5}), 0, "one pair, equal → 0");
        check(() -> s.minimumXORSum(new int[] {5}, new int[] {2}), 7, "one pair");
        check(() -> s.minimumXORSum(new int[] {1, 2, 3}, new int[] {3, 2, 1}), 0, "same numbers reversed → 0");
        check(() -> s.minimumXORSum(new int[] {0, 0, 0}, new int[] {0, 0, 0}), 0, "all zeros");
        check(() -> s.minimumXORSum(new int[] {10000000, 0}, new int[] {0, 10000000}), 0, "max values");
        check(() -> s.minimumXORSum(new int[] {72, 97, 8, 32, 15}, new int[] {63, 97, 57, 60, 83}), 152, "5 numbers");
        check(() -> s.minimumXORSum(rand(14, 0, 10000000, 6), rand(14, 0, 10000000, 60)), 25977546, "n = 14 (needs bitmask DP)");
        summary();
    }
}
