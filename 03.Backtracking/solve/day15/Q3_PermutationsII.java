package solve.day15;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 15 · Q3 · Permutations II · Medium
 * https://leetcode.com/problems/permutations-ii/
 *
 * Return all unique permutations of nums, which may contain duplicates.
 *
 * Example 1:
 *   Input:  nums = [1,1,2]
 *   Output: [[1,1,2],[1,2,1],[2,1,1]]
 *   Why:    Swapping the two 1s gives the same list, so only 3 unique permutations.
 *
 * Constraints:
 *   - 1 <= nums.length <= 8
 *   - -10 <= nums[i] <= 10
 *
 * Hint (only after 25 min stuck): Sort; skip nums[i] if it equals nums[i-1] and nums[i-1] is NOT
 * used in the current branch.
 */
public class Q3_PermutationsII {

    public List<List<Integer>> permuteUnique(int[] nums) {
        // TODO
        return new ArrayList<>();
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q3_PermutationsII();
        checkUnordered(() -> s.permuteUnique(new int[] {1, 1, 2}),
                lists(new int[][] {{1, 1, 2}, {1, 2, 1}, {2, 1, 1}}), "[1,1,2]");
        checkUnordered(() -> s.permuteUnique(new int[] {1, 2, 3}),
                lists(new int[][] {{1, 2, 3}, {1, 3, 2}, {2, 1, 3}, {2, 3, 1}, {3, 1, 2}, {3, 2, 1}}), "[1,2,3]");
        checkUnordered(() -> s.permuteUnique(new int[] {1}), lists(new int[][] {{1}}), "one number");
        checkUnordered(() -> s.permuteUnique(new int[] {2, 2}), lists(new int[][] {{2, 2}}), "[2,2] → one permutation");
        checkUnordered(() -> s.permuteUnique(new int[] {1, 1, 1}), lists(new int[][] {{1, 1, 1}}), "all the same");
        checkUnordered(() -> s.permuteUnique(new int[] {2, 1, 1}),
                lists(new int[][] {{1, 1, 2}, {1, 2, 1}, {2, 1, 1}}), "duplicates not first in the input");
        checkUnordered(() -> s.permuteUnique(new int[] {1, 2, 1, 2}),
                lists(new int[][] {{1, 1, 2, 2}, {1, 2, 1, 2}, {1, 2, 2, 1}, {2, 1, 1, 2}, {2, 1, 2, 1}, {2, 2, 1, 1}}), "two pairs → 6");
        checkUnordered(() -> s.permuteUnique(new int[] {0, -1, 0}),
                lists(new int[][] {{-1, 0, 0}, {0, -1, 0}, {0, 0, -1}}), "[0,-1,0]");
        check(() -> s.permuteUnique(new int[] {1, 2, 3, 4, 5, 6, 7, 8}).size(), 40320, "8 distinct → 40320");
        check(() -> s.permuteUnique(new int[] {1, 1, 2, 2, 3, 3, 4, 4}).size(), 2520, "four pairs → 8!/2^4 = 2520");
        check(() -> s.permuteUnique(new int[] {3, 3, 3, 3, 3, 3, 3, 3}).size(), 1, "eight 3s → 1");
        summary();
    }
}
