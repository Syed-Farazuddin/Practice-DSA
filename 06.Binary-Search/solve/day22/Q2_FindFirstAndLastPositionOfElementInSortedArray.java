package solve.day22;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 22 · Q2 · Find First and Last Position of Element in Sorted Array · Medium
 * https://leetcode.com/problems/find-first-and-last-position-of-element-in-sorted-array/
 *
 * Return [first, last] index of target in the sorted array, or [-1, -1]. O(log n).
 *
 * Example 1:
 *   Input:  nums = [5,7,7,8,8,10], target = 8
 *   Output: [3,4]
 *   Why:    8 is at indexes 3 and 4.
 *
 * Constraints:
 *   - 0 <= nums.length <= 10^5
 *   - -10^9 <= nums[i], target <= 10^9
 *   - nums is sorted ascending
 *
 * Hint (only after 25 min stuck): Two binary searches: lower bound of target, and lower bound of
 * target + 1, minus one.
 */
public class Q2_FindFirstAndLastPositionOfElementInSortedArray {

    public int[] searchRange(int[] nums, int target) {
        int first = binarySearch(nums, target);
        if (first == nums.length || nums[first] != target) return new int[] {-1, -1};
        int last = binarySearch(nums, target + 1) - 1;
        return new int[] {first, last};
    }

    public int binarySearch(int [] nums, int target){
        int lo = 0, hi = nums.length;
        while (lo < hi) {
            int mid = (lo + hi) >>> 1;
            if (nums[mid] < target) lo = mid + 1;
            else hi = mid;
        }
        return lo;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q2_FindFirstAndLastPositionOfElementInSortedArray();
        check(() -> s.searchRange(new int[] {5, 7, 7, 8, 8, 10}, 8), new int[] {3, 4}, "two 8s");
        check(() -> s.searchRange(new int[] {5, 7, 7, 8, 8, 10}, 6), new int[] {-1, -1}, "missing");
        check(() -> s.searchRange(new int[] {}, 0), new int[] {-1, -1}, "empty");
        check(() -> s.searchRange(new int[] {1}, 1), new int[] {0, 0}, "one element, found");
        check(() -> s.searchRange(new int[] {1}, 0), new int[] {-1, -1}, "one element, missing");
        check(() -> s.searchRange(new int[] {2, 2}, 2), new int[] {0, 1}, "all elements equal target");
        check(() -> s.searchRange(new int[] {1, 2, 3}, 1), new int[] {0, 0}, "at the start");
        check(() -> s.searchRange(new int[] {1, 2, 3}, 3), new int[] {2, 2}, "at the end");
        check(() -> s.searchRange(new int[] {1, 2, 2, 2, 2, 3}, 2), new int[] {1, 4}, "a run in the middle");
        check(() -> s.searchRange(new int[] {-1000000000, 1000000000}, 1000000000), new int[] {1, 1}, "extreme values");
        check(() -> s.searchRange(filled(100000, 7), 7),
                new int[] {0, 99999}, "100000 copies (linear scan from the hit is O(n))");
        check(() -> s.searchRange(range(0, 100000), 99999), new int[] {99999, 99999}, "100000 distinct, last one");
        summary();
    }
}
