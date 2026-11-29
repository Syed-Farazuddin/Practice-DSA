package solve.day26;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 26 · Q1 · Two Sum · Easy
 * https://leetcode.com/problems/two-sum/
 *
 * Return the indices of the two numbers that add up to target (any order).
 *
 * Example 1:
 *   Input:  nums = [2,7,11,15], target = 9
 *   Output: [0,1]
 *   Why:    nums[0] + nums[1] = 2 + 7 = 9.
 *
 * Example 2:
 *   Input:  nums = [3,2,4], target = 6
 *   Output: [1,2]
 *   Why:    Do not use 3 twice: the answer is 2 + 4.
 *
 * Constraints:
 *   - 2 <= nums.length <= 10^4
 *   - -10^9 <= nums[i], target <= 10^9
 *   - exactly one valid answer
 *
 * Hint (only after 25 min stuck): HashMap from value to index; look up target - nums[i] before
 * inserting nums[i].
 */
public class Q1_TwoSum {

    public int[] twoSum(int[] nums, int target) {
        return twoSumUsingHashmaps(nums,target);
    }

    public int[] twoSumUsingSorting(int [] nums, int target){
        Arrays.sort(nums);
        int first = 0;
        int last = nums.length - 1;

        while(first <= last){
            int sum = nums[first] + nums[last];
            int mid = (first + last) / 2;
            if(sum > target){
                last = mid - 1;
            }else if(sum < target){
                first = mid + 1;
            }else return new int[]{first,last};
        }

        return new int[]{-1,-1};
    }

    public int[] twoSumUsingHashmaps(int [] nums, int target){
        HashMap<Integer,Integer> map = new HashMap<>(nums.length + 1);
        for(int i = 0 ; i < nums.length; i++) {
            map.put(nums[i], i);
        }

        for (int i = 0 ;i < nums.length; i++) {
            int num = nums[i];
            int curr = target - num;
            if (map.containsKey(curr)) {
                int val = map.get(curr);
                if(val == i) continue;
                int[] result = new int[]{val, i};
                Arrays.sort(result);
                return result;
            }
        }

        return new int[]{-1,-1};
     }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q1_TwoSum();
        checkUnorderedArray(() -> s.twoSum(new int[] {2, 7, 11, 15}, 9), new int[] {0, 1}, "example 1");
        checkUnorderedArray(() -> s.twoSum(new int[] {3, 2, 4}, 6), new int[] {1, 2}, "example 2");
        checkUnorderedArray(() -> s.twoSum(new int[] {3, 3}, 6), new int[] {0, 1}, "duplicates");
        checkUnorderedArray(() -> s.twoSum(new int[] {1, 5}, 6), new int[] {0, 1}, "only two numbers");
        checkUnorderedArray(() -> s.twoSum(new int[] {-1, -2, -3, -4, -5}, -8), new int[] {2, 4}, "negatives");
        checkUnorderedArray(() -> s.twoSum(new int[] {0, 4, 3, 0}, 0), new int[] {0, 3}, "two zeros");
        checkUnorderedArray(() -> s.twoSum(new int[] {5, 75, 25}, 100), new int[] {1, 2}, "not sorted");
        checkUnorderedArray(() -> s.twoSum(new int[] {1000000000, -1000000000, 3}, 0), new int[] {0, 1}, "extreme values");
        checkUnorderedArray(() -> s.twoSum(new int[] {-3, 4, 3, 90}, 0), new int[] {0, 2}, "opposites");
        checkUnorderedArray(() -> s.twoSum(new int[] {2, 5, 5, 11}, 10), new int[] {1, 2}, "equal pair in the middle");
        checkUnorderedArray(() -> s.twoSum(range(0, 10000), 19997),
                new int[] {9998, 9999}, "10000 numbers: the last two (O(n^2) is slow)");
        summary();
    }
}
