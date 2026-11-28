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
        checkUnordered(() -> s.permuteUnique(new int[] {1, 1, 2}), lists(new int[][] {{1, 1, 2}, {1, 2, 1}, {2, 1, 1}}), "[1,1,2]");
        checkUnordered(() -> s.permuteUnique(new int[] {1, 2, 3}),
                lists(new int[][] {{1, 2, 3}, {1, 3, 2}, {2, 1, 3}, {2, 3, 1}, {3, 1, 2}, {3, 2, 1}}), "[1,2,3]");
        summary();
    }
}
