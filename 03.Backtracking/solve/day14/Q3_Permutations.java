package solve.day14;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 14 · Q3 · Permutations · Medium
 * https://leetcode.com/problems/permutations/
 *
 * Return all permutations of distinct integers nums, in any order.
 *
 * Example 1:
 *   Input:  nums = [1,2,3]
 *   Output: [[1,2,3],[1,3,2],[2,1,3],[2,3,1],[3,1,2],[3,2,1]]
 *   Why:    3! = 6 orderings.
 *
 * Constraints:
 *   - 1 <= nums.length <= 6
 *   - -10 <= nums[i] <= 10
 *   - all numbers are distinct
 *
 * Hint (only after 25 min stuck): A used[] array, or swap elements into place.
 */
public class Q3_Permutations {

    public List<List<Integer>> permute(int[] nums) {
        // TODO
        return new ArrayList<>();
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q3_Permutations();
        checkUnordered(() -> s.permute(new int[] {1, 2, 3}),
                lists(new int[][] {{1, 2, 3}, {1, 3, 2}, {2, 1, 3}, {2, 3, 1}, {3, 1, 2}, {3, 2, 1}}), "[1,2,3]");
        checkUnordered(() -> s.permute(new int[] {0, 1}), lists(new int[][] {{0, 1}, {1, 0}}), "[0,1]");
        checkUnordered(() -> s.permute(new int[] {1}), lists(new int[][] {{1}}), "[1]");
        checkUnordered(() -> s.permute(new int[] {-1, 0, 1}),
                lists(new int[][] {{-1, 0, 1}, {-1, 1, 0}, {0, -1, 1}, {0, 1, -1}, {1, -1, 0}, {1, 0, -1}}), "[-1,0,1]");
        checkUnordered(() -> s.permute(new int[] {3, 1, 2}),
                lists(new int[][] {{3, 1, 2}, {3, 2, 1}, {1, 3, 2}, {1, 2, 3}, {2, 3, 1}, {2, 1, 3}}), "unsorted input");
        checkUnordered(() -> s.permute(new int[] {1, 2, 3, 4}),
                lists(new int[][] {{1, 2, 3, 4}, {1, 2, 4, 3}, {1, 3, 2, 4}, {1, 3, 4, 2}, {1, 4, 2, 3}, {1, 4, 3, 2}, {2, 1, 3, 4}, {2, 1, 4, 3}, {2, 3, 1, 4}, {2, 3, 4, 1}, {2, 4, 1, 3}, {2, 4, 3, 1}, {3, 1, 2, 4}, {3, 1, 4, 2}, {3, 2, 1, 4}, {3, 2, 4, 1}, {3, 4, 1, 2}, {3, 4, 2, 1}, {4, 1, 2, 3}, {4, 1, 3, 2}, {4, 2, 1, 3}, {4, 2, 3, 1}, {4, 3, 1, 2}, {4, 3, 2, 1}}), "4 numbers → 24");
        check(() -> s.permute(new int[] {1, 2, 3, 4, 5, 6}).size(), 720, "6 numbers → 720");
        check(() -> s.permute(new int[] {-10, -5, 0, 5, 10}).size(), 120, "5 numbers → 120");
        summary();
    }
}
