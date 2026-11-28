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
 * Example 1:
 *   Input:  root = [10,5,-3,3,2,null,11,3,-2,null,1], targetSum = 8
 *   Output: 3
 *   Why:    5 → 3, 5 → 2 → 1, and -3 → 11.
 *
 * Constraints:
 *   - 0 <= number of nodes <= 1000
 *   - -10^9 <= Node.val <= 10^9
 *   - -1000 <= targetSum <= 1000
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
        check(() -> s.pathSum(TreeNode.of(), 0), 0, "empty tree → 0");
        check(() -> s.pathSum(TreeNode.of(1), 1), 1, "single node equals target");
        check(() -> s.pathSum(TreeNode.of(1), 0), 0, "single node, target 0");
        check(() -> s.pathSum(TreeNode.of(1, 2), 2), 1, "path does not have to start at the root");
        check(() -> s.pathSum(TreeNode.of(0, 1, 1), 1), 4, "zero at the root doubles paths");
        check(() -> s.pathSum(TreeNode.of(1, -1, 1, null, 1), 0), 2, "negative values cancel out");
        check(() -> s.pathSum(TreeNode.of(1, null, 2, null, 3, null, 4, null, 5), 3), 2, "chain, target 3");
        check(() -> s.pathSum(TreeNode.of(1000000000, 1000000000, null, 294967296, null, 1000000000, null, 1000000000, null, 1000000000), 0),
                0, "prefix sums overflow int (use long)");
        check(() -> s.pathSum(TreeNode.of(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0), 0),
                49, "15 zeros, target 0: every downward path counts");
        summary();
    }
}
