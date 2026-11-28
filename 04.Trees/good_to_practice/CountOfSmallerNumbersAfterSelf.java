package good_to_practice;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Extra 6 · Count of Smaller Numbers After Self · Hard
 * https://leetcode.com/problems/count-of-smaller-numbers-after-self/
 *
 * For each nums[i], count how many numbers to its right are smaller.
 *
 * Example 1:
 *   Input:  nums = [5,2,6,1]
 *   Output: [2,1,1,0]
 *   Why:    Right of 5 are 2 and 1 (2 smaller); right of 2 is 1; right of 6 is 1; nothing right of
 *             1.
 *
 * Example 2:
 *   Input:  nums = [-1,-1]
 *   Output: [0,0]
 *   Why:    Equal numbers do not count as smaller.
 *
 * Constraints:
 *   - 1 <= nums.length <= 10^5
 *   - -10^4 <= nums[i] <= 10^4
 *
 * Hint (only after 25 min stuck): Go right to left inserting into a Fenwick tree over compressed
 * values, or use merge sort counting.
 */
public class CountOfSmallerNumbersAfterSelf {

    public List<Integer> countSmaller(int[] nums) {
        // TODO
        return new ArrayList<>();
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new CountOfSmallerNumbersAfterSelf();
        check(() -> s.countSmaller(new int[] {5, 2, 6, 1}), list(2, 1, 1, 0), "[5,2,6,1]");
        check(() -> s.countSmaller(new int[] {-1}), list(0), "[-1]");
        check(() -> s.countSmaller(new int[] {-1, -1}), list(0, 0), "[-1,-1]");
        check(() -> s.countSmaller(new int[] {1, 2, 3, 4}), list(0, 0, 0, 0), "increasing → all 0");
        check(() -> s.countSmaller(new int[] {4, 3, 2, 1}), list(3, 2, 1, 0), "decreasing");
        check(() -> s.countSmaller(new int[] {2, 0, 1}), list(2, 0, 0), "[2,0,1]");
        check(() -> s.countSmaller(new int[] {3, 3, 3, 1}), list(1, 1, 1, 0), "duplicates followed by a smaller one");
        check(() -> s.countSmaller(new int[] {-10000, 10000, 0}), list(0, 1, 0), "extreme values");
        check(() -> s.countSmaller(new int[] {26, 78, 27, 100, 33, 67, 90, 23, 66, 5, 38, 7, 35, 23, 52, 22, 83, 51, 98, 69, 81, 32, 78, 28, 94, 13, 2, 97, 3, 76, 99, 51, 9, 21, 84, 66, 65, 36, 100, 41}),
                list(10, 27, 10, 35, 12, 22, 28, 8, 19, 2, 12, 2, 9, 6, 12, 5, 17, 9, 19, 12, 14, 6, 12, 5, 12, 3, 0, 10, 0, 7, 8, 4, 0, 0, 4, 3, 2, 0, 1, 0), "40 numbers");
        check(() -> s.countSmaller(rand(100000, -10000, 10000, 5)).hashCode(),
                595709528, "100000 random numbers (O(n^2) is too slow; compares the list hashCode)");
        summary();
    }
}
