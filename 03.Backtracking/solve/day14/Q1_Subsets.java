package solve.day14;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 14 · Q1 · Subsets · Medium
 * https://leetcode.com/problems/subsets/
 *
 * Return all subsets (the power set) of nums, whose elements are distinct. Any order.
 *
 * Example 1:
 *   Input:  nums = [1,2,3]
 *   Output: [[],[1],[2],[3],[1,2],[1,3],[2,3],[1,2,3]]
 *   Why:    2^3 = 8 subsets, including the empty one.
 *
 * Constraints:
 *   - 1 <= nums.length <= 10
 *   - -10 <= nums[i] <= 10
 *   - all numbers are distinct
 *
 * Hint (only after 25 min stuck): At each index: take it or skip it. Add the current list at every
 * leaf.
 */
public class Q1_Subsets {

    public List<List<Integer>> subsets(int[] nums) {
        // TODO
        return new ArrayList<>();
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q1_Subsets();
        checkUnorderedDeep(() -> s.subsets(new int[] {1, 2, 3}),
                lists(new int[][] {{}, {1}, {2}, {3}, {1, 2}, {1, 3}, {2, 3}, {1, 2, 3}}), "[1,2,3]");
        checkUnorderedDeep(() -> s.subsets(new int[] {0}), lists(new int[][] {{}, {0}}), "[0]");
        checkUnorderedDeep(() -> s.subsets(new int[] {5, -3}), lists(new int[][] {{}, {5}, {-3}, {5, -3}}), "[5,-3]");
        checkUnorderedDeep(() -> s.subsets(new int[] {-10, 10}), lists(new int[][] {{}, {-10}, {10}, {-10, 10}}), "[-10,10]");
        checkUnorderedDeep(() -> s.subsets(new int[] {4, 1, 0, 9}),
                lists(new int[][] {{}, {4}, {1}, {0}, {9}, {4, 1}, {4, 0}, {4, 9}, {1, 0}, {1, 9}, {0, 9}, {4, 1, 0}, {4, 1, 9}, {4, 0, 9}, {1, 0, 9}, {4, 1, 0, 9}}), "[4,1,0,9]");
        checkUnorderedDeep(() -> s.subsets(new int[] {3, 2, 1}),
                lists(new int[][] {{}, {3}, {2}, {1}, {3, 2}, {3, 1}, {2, 1}, {3, 2, 1}}), "unsorted input");
        check(() -> s.subsets(new int[] {1, 2, 3, 4, 5, 6, 7, 8, 9, 10}).size(), 1024, "10 numbers → 1024 subsets");
        check(() -> s.subsets(new int[] {-10, -9, -8, -7, -6, -5, -4, -3, -2, -1}).size(),
                1024, "10 negative numbers → 1024 subsets");
        summary();
    }
}
