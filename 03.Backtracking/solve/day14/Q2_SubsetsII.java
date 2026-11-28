package solve.day14;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 14 · Q2 · Subsets II · Medium
 * https://leetcode.com/problems/subsets-ii/
 *
 * Same as Subsets, but nums may contain duplicates. The answer must not contain duplicate subsets.
 *
 * Hint (only after 25 min stuck): Sort first. In the loop, skip nums[i] when i > start and nums[i]
 * == nums[i-1].
 */
public class Q2_SubsetsII {

    public List<List<Integer>> subsetsWithDup(int[] nums) {
        // TODO
        return new ArrayList<>();
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q2_SubsetsII();
        checkUnorderedDeep(() -> s.subsetsWithDup(new int[] {1, 2, 2}),
                lists(new int[][] {{}, {1}, {1, 2}, {1, 2, 2}, {2}, {2, 2}}), "[1,2,2]");
        checkUnorderedDeep(() -> s.subsetsWithDup(new int[] {0}), lists(new int[][] {{}, {0}}), "[0]");
        summary();
    }
}
