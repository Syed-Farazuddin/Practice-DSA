package solve.day26;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 26 · Q4 · Product of Array Except Self · Medium
 * https://leetcode.com/problems/product-of-array-except-self/
 *
 * answer[i] = product of all nums except nums[i]. No division, O(n).
 *
 * Example 1:
 *   Input:  nums = [1,2,3,4]
 *   Output: [24,12,8,6]
 *   Why:    answer[0] = 2·3·4 = 24, answer[1] = 1·3·4 = 12, ...
 *
 * Example 2:
 *   Input:  nums = [-1,1,0,-3,3]
 *   Output: [0,0,9,0,0]
 *   Why:    Every product that includes the 0 is 0.
 *
 * Constraints:
 *   - 2 <= nums.length <= 10^5
 *   - -30 <= nums[i] <= 30
 *   - every prefix/suffix product fits in int
 *
 * Hint (only after 25 min stuck): Prefix products from the left, then multiply by suffix products
 * from the right in the same array.
 */
public class Q4_ProductOfArrayExceptSelf {

    public int[] productExceptSelf(int[] nums) {
        int prod = 1;
        boolean hasZeroes = false;
        boolean hasMultipleZeroes = false;
        for(int num : nums) {
           if(num != 0) prod  = prod * num;
           else {
               if(hasZeroes) {
                   hasMultipleZeroes = true;
               }
               hasZeroes = true;
           }
        }

        int [] results = new int[nums.length];
        for(int i = 0 ; i < nums.length ; i++){
            if(nums[i] != 0 ) {

                results[i] = hasZeroes ? 0 : prod / nums[i];
            } else {
                results[i] = hasMultipleZeroes ? 0 : prod;
            }
        }
        return results;
    }

    // Better approach: no division, so zeros and overflowing totals are handled.
    // Pass 1 (left to right): result[i] = product of everything before i.
    // Pass 2 (right to left): multiply result[i] by the product of everything after i.
    // Extra space is O(1) beyond the output array.
    public int[] betterApproach(int[] nums) {
        int n = nums.length;
        int[] result = new int[n];

        int prefix = 1;
        for (int i = 0; i < n; i++) {
            result[i] = prefix;
            prefix *= nums[i];
        }

        int suffix = 1;
        for (int i = n - 1; i >= 0; i--) {
            result[i] *= suffix;
            suffix *= nums[i];
        }
        return result;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q4_ProductOfArrayExceptSelf();
//        check(() -> s.productExceptSelf(new int[] {1, 2, 3, 4}), new int[] {24, 12, 8, 6}, "example 1");
        check(() -> s.productExceptSelf(new int[] {-1, 1, 0, -3, 3}), new int[] {0, 0, 9, 0, 0}, "with a zero");
//        check(() -> s.productExceptSelf(new int[] {2, 3}), new int[] {3, 2}, "two numbers: swap");
//        check(() -> s.productExceptSelf(new int[] {0, 0}), new int[] {0, 0}, "two zeros → all 0");
        check(() -> s.productExceptSelf(new int[] {0, 4, 0}), new int[] {0, 0, 0}, "two zeros among others");
        check(() -> s.productExceptSelf(new int[] {0, 4, 5}), new int[] {20, 0, 0}, "one zero: only its slot is non-zero");
        check(() -> s.productExceptSelf(new int[] {1, 1, 1, 1}), new int[] {1, 1, 1, 1}, "all ones");
        check(() -> s.productExceptSelf(new int[] {-1, -1, -1}), new int[] {1, 1, 1}, "all -1");
        check(() -> s.productExceptSelf(new int[] {5, -2, 3, -1}), new int[] {6, -15, 10, -30}, "mixed signs");
        check(() -> s.productExceptSelf(new int[] {30, 30, 30, 30, 30, 30}),
                new int[] {24300000, 24300000, 24300000, 24300000, 24300000, 24300000}, "big values");
        check(() -> Arrays.stream(s.productExceptSelf(filled(100000, 1))).sum(), 100000, "100000 ones (O(n^2) is too slow)");
        summary();
    }
}
