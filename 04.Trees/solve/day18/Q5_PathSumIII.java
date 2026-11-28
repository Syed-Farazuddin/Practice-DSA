package solve.day18;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 18 · Q5 · Path Sum III · Medium
 * https://leetcode.com/problems/path-sum-iii/
 *
 * Count the downward paths (any start, any end, going parent → child) whose values sum to
 * targetSum.
 *
 * Hint (only after 25 min stuck): Prefix sums on the root-to-node path + a HashMap of counts
 * (remove on the way back up). Use long.
 */
public class Q5_PathSumIII {

    public int pathSum(TreeNode root, int targetSum) {
        // TODO
        return 0;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q5_PathSumIII();
        check(() -> s.pathSum(TreeNode.of(10, 5, -3, 3, 2, null, 11, 3, -2, null, 1), 8), 3, "target 8");
        check(() -> s.pathSum(TreeNode.of(5, 4, 8, 11, null, 13, 4, 7, 2, null, null, 5, 1), 22), 3, "target 22");
        summary();
    }
}
