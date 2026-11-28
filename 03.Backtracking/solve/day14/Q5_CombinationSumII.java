package solve.day14;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 14 · Q5 · Combination Sum II · Medium
 * https://leetcode.com/problems/combination-sum-ii/
 *
 * Each candidate may be used once and candidates may contain duplicates. Return all unique
 * combinations that sum to target.
 *
 * Hint (only after 25 min stuck): Same duplicate-skipping rule as Subsets II, and recurse with i +
 * 1.
 */
public class Q5_CombinationSumII {

    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        // TODO
        return new ArrayList<>();
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q5_CombinationSumII();
        checkUnorderedDeep(() -> s.combinationSum2(new int[] {10, 1, 2, 7, 6, 1, 5}, 8),
                lists(new int[][] {{1, 1, 6}, {1, 2, 5}, {1, 7}, {2, 6}}), "target 8");
        checkUnorderedDeep(() -> s.combinationSum2(new int[] {2, 5, 2, 1, 2}, 5), lists(new int[][] {{1, 2, 2}, {5}}), "target 5");
        summary();
    }
}
