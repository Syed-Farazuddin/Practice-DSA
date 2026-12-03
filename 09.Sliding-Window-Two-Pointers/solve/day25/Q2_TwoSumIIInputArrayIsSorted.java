package solve.day25;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 25 · Q2 · Two Sum II - Input Array Is Sorted · Medium
 * https://leetcode.com/problems/two-sum-ii-input-array-is-sorted/
 *
 * numbers is sorted. Return the 1-indexed positions [i, j] of the two numbers that add up to
 * target.
 *
 * Example 1:
 *   Input:  numbers = [2,7,11,15], target = 9
 *   Output: [1,2]
 *   Why:    2 + 7 = 9, at positions 1 and 2 (1-indexed).
 *
 * Constraints:
 *   - 2 <= numbers.length <= 3 * 10^4
 *   - -1000 <= numbers[i] <= 1000, sorted
 *   - exactly one solution; you may not use the same element twice
 *   - use O(1) extra space
 *
 * Hint (only after 25 min stuck): Left and right pointers: sum too small → move left up; too big →
 * move right down.
 */
public class Q2_TwoSumIIInputArrayIsSorted {

    public int[] twoSum(int[] numbers, int target) {
        int ptr1 = 0, ptr2 = numbers.length - 1;
        while(ptr1 < ptr2){
            int sum = numbers[ptr1] + numbers[ptr2];

            if(sum == target)  {
                return new int[]{ptr1+1, ptr2+1};
            }else if(sum > target){
                ptr2--;
            }else{
                ptr1++;
            }
        }
        return new int[0];
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q2_TwoSumIIInputArrayIsSorted();
        check(() -> s.twoSum(new int[] {2, 7, 11, 15}, 9), new int[] {1, 2}, "example 1");
        check(() -> s.twoSum(new int[] {2, 3, 4}, 6), new int[] {1, 3}, "example 2");
        check(() -> s.twoSum(new int[] {-1, 0}, -1), new int[] {1, 2}, "negatives");
        check(() -> s.twoSum(new int[] {1, 2}, 3), new int[] {1, 2}, "only two numbers");
        check(() -> s.twoSum(new int[] {0, 0, 3, 4}, 0), new int[] {1, 2}, "two zeros");
        check(() -> s.twoSum(new int[] {5, 25, 75}, 100), new int[] {2, 3}, "last two");
        check(() -> s.twoSum(new int[] {1, 2, 3, 4, 4, 9, 56, 90}, 8), new int[] {4, 5}, "duplicate pair 4 + 4");
        check(() -> s.twoSum(new int[] {-1000, -1, 0, 1, 1000}, 0), new int[] {1, 5}, "-1000 + 1000");
        check(() -> s.twoSum(new int[] {-5, -3, -1, 2, 4, 6}, -8), new int[] {1, 2}, "two negatives");
        check(() -> s.twoSum(range(-15000, 15000), 29997), new int[] {29999, 30000}, "30000 numbers (O(n^2) is too slow)");
        summary();
    }
}
