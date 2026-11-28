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
        summary();
    }
}
