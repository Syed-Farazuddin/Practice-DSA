package good_to_practice;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Extra 5 · First Missing Positive · Hard
 * https://leetcode.com/problems/first-missing-positive/
 *
 * Return the smallest positive integer missing from nums, in O(n) time and O(1) extra space.
 *
 * Example 1:
 *   Input:  nums = [7,8,9,11,12]
 *   Output: 1
 *   Why:    1 is missing.
 *
 * Constraints:
 *   - 1 <= nums.length <= 10^5
 *   - -2^31 <= nums[i] <= 2^31 - 1
 *
 * Hint (only after 25 min stuck): Cyclic sort: put each value v in 1..n at index v - 1. The first
 * index i with nums[i] != i + 1 gives the answer.
 */
public class FirstMissingPositive {

    public int firstMissingPositive(int[] nums) {
        // TODO
        return 0;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new FirstMissingPositive();
        check(() -> s.firstMissingPositive(new int[] {1, 2, 0}), 3, "example 1");
        check(() -> s.firstMissingPositive(new int[] {3, 4, -1, 1}), 2, "example 2");
        check(() -> s.firstMissingPositive(new int[] {7, 8, 9, 11, 12}), 1, "example 3");
        check(() -> s.firstMissingPositive(new int[] {1}), 2, "[1] → 2");
        check(() -> s.firstMissingPositive(new int[] {2}), 1, "[2] → 1");
        check(() -> s.firstMissingPositive(new int[] {-5}), 1, "only a negative");
        check(() -> s.firstMissingPositive(new int[] {1, 1}), 2, "duplicates");
        check(() -> s.firstMissingPositive(new int[] {2, 2, 2}), 1, "duplicates, 1 missing");
        check(() -> s.firstMissingPositive(new int[] {1, 2, 3, 4, 5}), 6, "1..n present → n + 1");
        check(() -> s.firstMissingPositive(new int[] {5, 4, 3, 2, 1}), 6, "reversed 1..n");
        check(() -> s.firstMissingPositive(new int[] {2147483647, -2147483648, 1}), 2, "extreme values");
        check(() -> s.firstMissingPositive(new int[] {0, -1, 3, 1}), 2, "[0,-1,3,1] → 2");
        check(() -> s.firstMissingPositive(range(1, 100001)), 100001, "1..100000 → 100001");
        summary();
    }
}
