package good_to_practice;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Extra 1 · Combination Sum III · Medium
 * https://leetcode.com/problems/combination-sum-iii/
 *
 * Find all combinations of k distinct numbers from 1-9 that sum to n.
 *
 * Hint (only after 25 min stuck): Combinations of 1..9 with two stopping conditions: size k and
 * sum n.
 */
public class CombinationSumIII {

    public List<List<Integer>> combinationSum3(int k, int n) {
        // TODO
        return new ArrayList<>();
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new CombinationSumIII();
        checkUnorderedDeep(() -> s.combinationSum3(3, 7), lists(new int[][] {{1, 2, 4}}), "k = 3, n = 7");
        checkUnorderedDeep(() -> s.combinationSum3(3, 9), lists(new int[][] {{1, 2, 6}, {1, 3, 5}, {2, 3, 4}}), "k = 3, n = 9");
        checkUnorderedDeep(() -> s.combinationSum3(4, 1), lists(new int[][] {}), "impossible");
        summary();
    }
}
