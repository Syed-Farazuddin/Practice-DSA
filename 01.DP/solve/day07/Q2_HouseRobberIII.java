package solve.day07;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 7 · Q2 · House Robber III · Medium
 * https://leetcode.com/problems/house-robber-iii/
 *
 * The houses form a binary tree. You can't rob a node and its direct parent on the same night.
 * Return the most money you can rob.
 *
 * Example 1:
 *   Input:  root = [3,2,3,null,3,null,1]
 *   Output: 7
 *   Why:    Rob the root (3) and the two grandchildren (3 and 1).
 *
 * Example 2:
 *   Input:  root = [3,4,5,1,3,null,1]
 *   Output: 9
 *   Why:    Rob the two children 4 and 5.
 *
 * Constraints:
 *   - 1 <= number of nodes <= 10^4
 *   - 0 <= Node.val <= 10^4
 *
 * Hint (only after 25 min stuck): DP on trees: return a pair {robThisNode, skipThisNode} from each
 * subtree.
 */
public class Q2_HouseRobberIII {

    public int rob(TreeNode root) {
        // TODO
        return 0;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q2_HouseRobberIII();
        check(() -> s.rob(TreeNode.of(3, 2, 3, null, 3, null, 1)), 7, "3 + 3 + 1");
        check(() -> s.rob(TreeNode.of(3, 4, 5, 1, 3, null, 1)), 9, "4 + 5");
        check(() -> s.rob(TreeNode.of(5)), 5, "one house");
        check(() -> s.rob(TreeNode.of(0)), 0, "one empty house");
        check(() -> s.rob(TreeNode.of(1, 2)), 2, "root and one child: take the child");
        check(() -> s.rob(TreeNode.of(2, 1)), 2, "root and one child: take the root");
        check(() -> s.rob(TreeNode.of(1, 2, 3)), 5, "children sum beats root");
        check(() -> s.rob(TreeNode.of(10, 1, 1)), 10, "root beats children");
        check(() -> s.rob(TreeNode.of(4, 1, null, 2, null, 3)), 7, "left chain 4-1-2-3: rob 4 and 3");
        check(() -> s.rob(TreeNode.of(2, 1, 3, null, 4)), 7, "[2,1,3,null,4] → 7");
        check(() -> s.rob(TreeNode.of(1, 2, 3, 4, 5, 6, 7)), 23, "full tree of 7");
        check(() -> s.rob(TreeNode.of(10, 1, 1, 1, 100, 1, 1)), 113, "skipping two levels in a row is allowed");
        check(() -> s.rob(TreeNode.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31)),
                399, "full tree of 31 nodes");
        summary();
    }
}
