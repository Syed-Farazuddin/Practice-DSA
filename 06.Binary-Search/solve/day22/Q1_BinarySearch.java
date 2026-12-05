package solve.day22;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 22 · Q1 · Binary Search · Easy
 * https://leetcode.com/problems/binary-search/
 *
 * Return the index of target in the sorted array nums, or -1.
 *
 * Example 1:
 *   Input:  nums = [-1,0,3,5,9,12], target = 9
 *   Output: 4
 *   Why:    9 is at index 4.
 *
 * Example 2:
 *   Input:  nums = [-1,0,3,5,9,12], target = 2
 *   Output: -1
 *   Why:    2 is not in the array.
 *
 * Constraints:
 *   - 1 <= nums.length <= 10^4
 *   - -10^4 < nums[i], target < 10^4
 *   - nums is sorted ascending, values are unique
 *
 * Hint (only after 25 min stuck): lo <= hi loop, mid = lo + (hi - lo) / 2.
 */
public class Q1_BinarySearch {

    public int search(int[] nums, int target) {
        int low = 0, high = nums.length - 1;

        while(low <= high){
            int mid = (low + high + 1) / 2;

            if(nums[mid] == target){
                return mid;
            }else if(nums[mid] > target){
                high= mid - 1;
            }else {
                low = mid + 1;
            }
        }
        return -1;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q1_BinarySearch();
        check(() -> s.search(new int[] {-1, 0, 3, 5, 9, 12}, 9), 4, "found");
        check(() -> s.search(new int[] {-1, 0, 3, 5, 9, 12}, 2), -1, "missing");
        check(() -> s.search(new int[] {5}, 5), 0, "one element, found");
        check(() -> s.search(new int[] {5}, -5), -1, "one element, missing");
        check(() -> s.search(new int[] {1, 3}, 1), 0, "first of two");
        check(() -> s.search(new int[] {1, 3}, 3), 1, "last of two");
        check(() -> s.search(new int[] {1, 3}, 2), -1, "between the two");
        check(() -> s.search(new int[] {-1, 0, 3, 5, 9, 12}, -1), 0, "first element");
        check(() -> s.search(new int[] {-1, 0, 3, 5, 9, 12}, 12), 5, "last element");
        check(() -> s.search(new int[] {-1, 0, 3, 5, 9, 12}, -9999), -1, "smaller than everything");
        check(() -> s.search(new int[] {-1, 0, 3, 5, 9, 12}, 9999), -1, "bigger than everything");
        check(() -> s.search(range(-5000, 5000), 4999), 9999, "10000 numbers, last one");
        check(() -> s.search(range(-5000, 5000), -5000), 0, "10000 numbers, first one");
        summary();
    }
}
