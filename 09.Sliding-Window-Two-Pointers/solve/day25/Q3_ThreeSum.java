package solve.day25;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 25 · Q3 · 3Sum · Medium
 * https://leetcode.com/problems/3sum/
 *
 * Return all unique triplets that sum to 0.
 *
 * Example 1:
 *   Input:  nums = [-1,0,1,2,-1,-4]
 *   Output: [[-1,-1,2],[-1,0,1]]
 *   Why:    [-1,0,1] appears twice by index but only once in the answer.
 *
 * Constraints:
 *   - 3 <= nums.length <= 3000
 *   - -10^5 <= nums[i] <= 10^5
 *
 * Hint (only after 25 min stuck): Sort; fix i, then Two Sum II on the rest. Skip equal values to
 * avoid duplicates.
 */
public class Q3_ThreeSum {

    public List<List<Integer>> threeSum(int[] nums) {
        // TODO
        return new ArrayList<>();
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q3_ThreeSum();
        checkUnorderedDeep(() -> s.threeSum(new int[] {-1, 0, 1, 2, -1, -4}),
                lists(new int[][] {{-1, -1, 2}, {-1, 0, 1}}), "example 1");
        checkUnorderedDeep(() -> s.threeSum(new int[] {0, 1, 1}), lists(new int[][] {}), "none");
        checkUnorderedDeep(() -> s.threeSum(new int[] {0, 0, 0}), lists(new int[][] {{0, 0, 0}}), "zeros");
        checkUnorderedDeep(() -> s.threeSum(new int[] {0, 0, 0, 0}),
                lists(new int[][] {{0, 0, 0}}), "four zeros: still one triplet");
        checkUnorderedDeep(() -> s.threeSum(new int[] {1, 2, -3}), lists(new int[][] {{-3, 1, 2}}), "exactly three numbers");
        checkUnorderedDeep(() -> s.threeSum(new int[] {1, 2, 3}), lists(new int[][] {}), "all positive");
        checkUnorderedDeep(() -> s.threeSum(new int[] {-1, -2, -3}), lists(new int[][] {}), "all negative");
        checkUnorderedDeep(() -> s.threeSum(new int[] {-2, 0, 1, 1, 2}),
                lists(new int[][] {{-2, 0, 2}, {-2, 1, 1}}), "[-2,0,1,1,2]");
        checkUnorderedDeep(() -> s.threeSum(new int[] {-4, -2, -2, -2, 0, 1, 2, 2, 2, 3, 3, 4, 4, 6, 6}),
                lists(new int[][] {{-4, -2, 6}, {-4, 0, 4}, {-4, 1, 3}, {-4, 2, 2}, {-2, -2, 4}, {-2, 0, 2}}), "many duplicates");
        checkUnorderedDeep(() -> s.threeSum(new int[] {3, 0, -2, -1, 1, 2}),
                lists(new int[][] {{-2, -1, 3}, {-2, 0, 2}, {-1, 0, 1}}), "unsorted");
        checkUnorderedDeep(() -> s.threeSum(filled(3000, 0)),
                lists(new int[][] {{0, 0, 0}}), "3000 zeros → one triplet (watch for duplicates and O(n^3))");
        check(() -> s.threeSum(rand(3000, -100000, 100000, 21)).size(), 16335, "3000 random numbers");
        summary();
    }
}
