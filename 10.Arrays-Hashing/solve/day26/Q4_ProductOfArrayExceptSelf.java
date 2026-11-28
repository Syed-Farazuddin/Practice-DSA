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
 * Hint (only after 25 min stuck): Prefix products from the left, then multiply by suffix products
 * from the right in the same array.
 */
public class Q4_ProductOfArrayExceptSelf {

    public int[] productExceptSelf(int[] nums) {
        // TODO
        return new int[0];
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q4_ProductOfArrayExceptSelf();
        check(() -> s.productExceptSelf(new int[] {1, 2, 3, 4}), new int[] {24, 12, 8, 6}, "example 1");
        check(() -> s.productExceptSelf(new int[] {-1, 1, 0, -3, 3}), new int[] {0, 0, 9, 0, 0}, "with a zero");
        summary();
    }
}
