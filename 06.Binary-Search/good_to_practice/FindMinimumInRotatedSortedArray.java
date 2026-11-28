package good_to_practice;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Extra 1 · Find Minimum in Rotated Sorted Array · Medium
 * https://leetcode.com/problems/find-minimum-in-rotated-sorted-array/
 *
 * Return the minimum of a rotated sorted array of distinct values. O(log n).
 *
 * Example 1:
 *   Input:  nums = [11,13,15,17]
 *   Output: 11
 *   Why:    Rotated n times = back to sorted: the first element.
 *
 * Constraints:
 *   - 1 <= n <= 5000
 *   - -5000 <= nums[i] <= 5000, all unique
 *   - nums is sorted and rotated between 1 and n times
 *
 * Hint (only after 25 min stuck): Compare nums[mid] with nums[hi].
 */
public class FindMinimumInRotatedSortedArray {

    public int findMin(int[] nums) {
        // TODO
        return 0;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new FindMinimumInRotatedSortedArray();
        check(() -> s.findMin(new int[] {3, 4, 5, 1, 2}), 1, "example 1");
        check(() -> s.findMin(new int[] {4, 5, 6, 7, 0, 1, 2}), 0, "example 2");
        check(() -> s.findMin(new int[] {11, 13, 15, 17}), 11, "not rotated");
        check(() -> s.findMin(new int[] {1}), 1, "one element");
        check(() -> s.findMin(new int[] {2, 1}), 1, "two elements, rotated");
        check(() -> s.findMin(new int[] {1, 2}), 1, "two elements, sorted");
        check(() -> s.findMin(new int[] {2, 3, 4, 5, 1}), 1, "minimum at the end");
        check(() -> s.findMin(new int[] {5, 1, 2, 3, 4}), 1, "minimum at index 1");
        check(() -> s.findMin(new int[] {-5000, 5000}), -5000, "extreme values");
        check(() -> s.findMin(new int[] {3, 1, 2}), 1, "[3,1,2]");
        check(() -> s.findMin(rotated(5000, 4999)), 0, "5000 numbers, minimum at index 1");
        summary();
    }
}
