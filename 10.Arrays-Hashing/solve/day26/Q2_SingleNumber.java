package solve.day26;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 26 · Q2 · Single Number · Easy
 * https://leetcode.com/problems/single-number/
 *
 * Every element appears twice except one. Find it in O(n) time and O(1) space.
 *
 * Example 1:
 *   Input:  nums = [4,1,2,1,2]
 *   Output: 4
 *   Why:    1 and 2 appear twice; 4 appears once.
 *
 * Constraints:
 *   - 1 <= nums.length <= 3 * 10^4
 *   - -3 * 10^4 <= nums[i] <= 3 * 10^4
 *   - every element appears twice except one
 *
 * Hint (only after 25 min stuck): a ^ a = 0 and a ^ 0 = a. XOR everything.
 */
public class Q2_SingleNumber {

    public int singleNumber(int[] nums) {
        // TODO

        HashMap<Integer, Integer> map = new HashMap<>(nums.length);

        for (int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        for (int num : nums) {
            int val = map.get(num);
            if(val == 1) return num;
        }

        return -1;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q2_SingleNumber();
        check(() -> s.singleNumber(new int[] {2, 2, 1}), 1, "example 1");
        check(() -> s.singleNumber(new int[] {4, 1, 2, 1, 2}), 4, "example 2");
        check(() -> s.singleNumber(new int[] {1}), 1, "one element");
        check(() -> s.singleNumber(new int[] {0, 1, 0}), 1, "zero pairs");
        check(() -> s.singleNumber(new int[] {0, 0, -7}), -7, "negative single");
        check(() -> s.singleNumber(new int[] {-1, -1, -2}), -2, "all negative");
        check(() -> s.singleNumber(new int[] {30000, -30000, 30000}), -30000, "extreme values");
        check(() -> s.singleNumber(new int[] {5, 3, 9, 3, 5}), 9, "single in the middle");
        check(() -> s.singleNumber(new int[] {7, 1, 1}), 7, "single first");
        check(() -> s.singleNumber(new int[] {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 12345}),
                12345, "99 numbers");
        summary();
    }
}
