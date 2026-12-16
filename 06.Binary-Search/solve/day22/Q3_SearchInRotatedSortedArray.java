package solve.day22;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 22 · Q3 · Search in Rotated Sorted Array · Medium
 * https://leetcode.com/problems/search-in-rotated-sorted-array/
 *
 * A sorted array of distinct values was rotated. Return the index of target, or -1. O(log n).
 *
 * Example 1:
 *   Input:  nums = [4,5,6,7,0,1,2], target = 0
 *   Output: 4
 *   Why:    0 is at index 4.
 *
 * Constraints:
 *   - 1 <= nums.length <= 5000
 *   - -10^4 <= nums[i], target <= 10^4
 *   - values are unique; nums is a sorted array rotated at some pivot
 *
 * Hint (only after 25 min stuck): One half around mid is always sorted. Check whether target lies
 * inside that half.
 */
public class Q3_SearchInRotatedSortedArray {

    public int search(int[] nums, int target) {
        int low = 0, high = nums.length - 1;

        while (low <= high) {
            int mid = (low + high) >>> 1;
            if (nums[mid] == target) return mid;
            if (nums[low] <= nums[mid]) {                       // left half [low..mid] is sorted
                if (nums[low] <= target && target < nums[mid]) high = mid - 1;
                else low = mid + 1;
            } else {                                            // right half [mid..high] is sorted
                if (nums[mid] < target && target <= nums[high]) low = mid + 1;
                else high = mid - 1;
            }
        }
        return -1;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q3_SearchInRotatedSortedArray();
        check(() -> s.search(new int[] {4, 5, 6, 7, 0, 1, 2}, 0), 4, "found 0");
        check(() -> s.search(new int[] {4, 5, 6, 7, 0, 1, 2}, 3), -1, "missing");
        check(() -> s.search(new int[] {1}, 0), -1, "one element");
        check(() -> s.search(new int[] {1}, 1), 0, "one element, found");
        check(() -> s.search(new int[] {1, 3}, 3), 1, "two elements, not rotated");
        check(() -> s.search(new int[] {3, 1}, 1), 1, "two elements, rotated");
        check(() -> s.search(new int[] {3, 1}, 3), 0, "two elements, rotated, first");
        check(() -> s.search(new int[] {1, 2, 3, 4, 5}, 4), 3, "not rotated");
        check(() -> s.search(new int[] {5, 1, 2, 3, 4}, 5), 0, "pivot at index 1, target at 0");
        check(() -> s.search(new int[] {2, 3, 4, 5, 1}, 1), 4, "target is the very last");
        check(() -> s.search(new int[] {4, 5, 6, 7, 0, 1, 2}, 7), 3, "last of the left half");
        check(() -> s.search(new int[] {4, 5, 6, 7, 0, 1, 2}, 4), 0, "first element");
        check(() -> s.search(new int[] {6, 7, 8, 1, 2, 3, 4, 5}, 8), 2, "[6,7,8,1,2,3,4,5], 8");
        check(() -> s.search(rotated(5000, 1234), 1233), 4999, "5000 numbers rotated by 1234");
        summary();
    }
}
