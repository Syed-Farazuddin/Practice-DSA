package good_to_practice;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Extra 2 · Find Peak Element · Medium
 * https://leetcode.com/problems/find-peak-element/
 *
 * Return the index of any element strictly greater than its neighbours (outside the array is
 * -infinity).
 *
 * Example 1:
 *   Input:  nums = [1,2,3,1]
 *   Output: 2
 *   Why:    Index 2 (value 3) is bigger than both neighbours.
 *
 * Example 2:
 *   Input:  nums = [1,2,1,3,5,6,4]
 *   Output: 1 or 5
 *   Why:    Index 1 (value 2) and index 5 (value 6) are both peaks; either is accepted.
 *
 * Constraints:
 *   - 1 <= nums.length <= 1000
 *   - -2^31 <= nums[i] <= 2^31 - 1
 *   - nums[i] != nums[i + 1]
 *   - aim for O(log n)
 *
 * Hint (only after 25 min stuck): If nums[mid] < nums[mid + 1], a peak exists to the right.
 */
public class FindPeakElement {

    public int findPeakElement(int[] nums) {
        // TODO
        return -1;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new FindPeakElement();
        check(() -> isPeak(new int[] {1, 2, 3, 1}, s.findPeakElement(new int[] {1, 2, 3, 1})), true, "peak at 3");
        check(() -> isPeak(new int[] {1, 2, 1, 3, 5, 6, 4}, s.findPeakElement(new int[] {1, 2, 1, 3, 5, 6, 4})),
                true, "any peak");
        check(() -> isPeak(new int[] {1}, s.findPeakElement(new int[] {1})), true, "one element");
        check(() -> isPeak(new int[] {1, 2}, s.findPeakElement(new int[] {1, 2})), true, "peak at the right end");
        check(() -> isPeak(new int[] {2, 1}, s.findPeakElement(new int[] {2, 1})), true, "peak at the left end");
        check(() -> isPeak(new int[] {1, 2, 3, 4, 5}, s.findPeakElement(new int[] {1, 2, 3, 4, 5})), true, "strictly increasing");
        check(() -> isPeak(new int[] {5, 4, 3, 2, 1}, s.findPeakElement(new int[] {5, 4, 3, 2, 1})), true, "strictly decreasing");
        check(() -> isPeak(new int[] {-2147483648, -2147483647}, s.findPeakElement(new int[] {-2147483648, -2147483647})),
                true, "Integer.MIN_VALUE values (outside is -infinity, not MIN_VALUE)");
        check(() -> isPeak(new int[] {-2147483648}, s.findPeakElement(new int[] {-2147483648})),
                true, "single Integer.MIN_VALUE");
        check(() -> isPeak(new int[] {3, 1, 3, 1, 3}, s.findPeakElement(new int[] {3, 1, 3, 1, 3})), true, "several peaks");
        check(() -> isPeak(range(0, 1000), s.findPeakElement(range(0, 1000))), true, "1000 increasing numbers");
        summary();
    }

    // ---------------------------------------------------------- helpers for the tests

    static boolean isPeak(int[] nums, int i) {
        if (i < 0 || i >= nums.length) return false;
        boolean left = i == 0 || nums[i] > nums[i - 1];
        boolean right = i == nums.length - 1 || nums[i] > nums[i + 1];
        return left && right;
    }
}
