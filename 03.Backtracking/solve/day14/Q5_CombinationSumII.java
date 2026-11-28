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
 * Example 1:
 *   Input:  candidates = [10,1,2,7,6,1,5], target = 8
 *   Output: [[1,1,6],[1,2,5],[1,7],[2,6]]
 *   Why:    Each number used at most once; [1,7] appears once even though there are two 1s.
 *
 * Constraints:
 *   - 1 <= candidates.length <= 100
 *   - 1 <= candidates[i] <= 50
 *   - 1 <= target <= 30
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
        checkUnorderedDeep(() -> s.combinationSum2(new int[] {2, 5, 2, 1, 2}, 5),
                lists(new int[][] {{1, 2, 2}, {5}}), "target 5");
        checkUnorderedDeep(() -> s.combinationSum2(new int[] {1}, 1), lists(new int[][] {{1}}), "single number equals target");
        checkUnorderedDeep(() -> s.combinationSum2(new int[] {1}, 2), lists(new int[][] {}), "can not reuse");
        checkUnorderedDeep(() -> s.combinationSum2(new int[] {2, 2, 2}, 4),
                lists(new int[][] {{2, 2}}), "duplicates: [2,2] only once");
        checkUnorderedDeep(() -> s.combinationSum2(new int[] {3, 1, 3, 5, 1, 1}, 8),
                lists(new int[][] {{1, 1, 1, 5}, {1, 1, 3, 3}, {3, 5}}), "[3,1,3,5,1,1], target 8");
        checkUnorderedDeep(() -> s.combinationSum2(new int[] {4, 4, 2, 1, 4, 2, 2, 1, 3}, 6),
                lists(new int[][] {{1, 1, 2, 2}, {1, 1, 4}, {1, 2, 3}, {2, 2, 2}, {2, 4}}), "many duplicates");
        checkUnorderedDeep(() -> s.combinationSum2(new int[] {50, 40}, 30),
                lists(new int[][] {}), "every number bigger than target");
        checkUnorderedDeep(() -> s.combinationSum2(new int[] {1, 1, 1, 1, 1}, 3), lists(new int[][] {{1, 1, 1}}), "all ones");
        checkUnorderedDeep(() -> s.combinationSum2(new int[] {1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, 30),
                lists(new int[][] {{1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}}), "hundred 1s, target 30 → just one combination (needs the duplicate skip)");
        checkUnorderedDeep(() -> s.combinationSum2(new int[] {14, 6, 25, 9, 30, 20, 33, 34, 28, 30, 16, 12, 31, 9, 9, 12, 34, 16, 25, 32, 8, 7, 30, 12, 33, 20, 21, 29, 24, 17, 27, 34, 11, 17, 30, 6, 32, 21, 27, 17, 16, 8, 24, 12, 12, 28, 11, 33, 10, 32, 22, 13, 34, 18, 12}, 27),
                lists(new int[][] {{6, 6, 7, 8}, {6, 7, 14}, {6, 8, 13}, {6, 9, 12}, {6, 10, 11}, {6, 21}, {7, 8, 12}, {7, 9, 11}, {7, 20}, {8, 8, 11}, {8, 9, 10}, {9, 9, 9}, {9, 18}, {10, 17}, {11, 16}, {13, 14}, {27}}), "55 numbers, target 27");
        summary();
    }
}
