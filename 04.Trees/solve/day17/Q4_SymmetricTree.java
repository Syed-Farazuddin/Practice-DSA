package solve.day17;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 17 · Q4 · Symmetric Tree · Easy
 * https://leetcode.com/problems/symmetric-tree/
 *
 * Is the tree a mirror of itself around its centre?
 *
 * Example 1:
 *   Input:  root = [1,2,2,null,3,null,3]
 *   Output: false
 *   Why:    Both 3s hang on the right; a mirror would need one on the left.
 *
 * Constraints:
 *   - 1 <= number of nodes <= 1000
 *   - -100 <= Node.val <= 100
 *
 * Hint (only after 25 min stuck): mirror(a, b): a.val == b.val && mirror(a.left, b.right) &&
 * mirror(a.right, b.left).
 */
public class Q4_SymmetricTree {

    public boolean isSymmetric(TreeNode root) {
        // TODO
        return false;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q4_SymmetricTree();
        check(() -> s.isSymmetric(TreeNode.of(1, 2, 2, 3, 4, 4, 3)), true, "symmetric");
        check(() -> s.isSymmetric(TreeNode.of(1, 2, 2, null, 3, null, 3)), false, "not symmetric");
        check(() -> s.isSymmetric(TreeNode.of(1)), true, "one node");
        check(() -> s.isSymmetric(TreeNode.of(1, 2)), false, "one child only");
        check(() -> s.isSymmetric(TreeNode.of(1, 2, 2)), true, "two equal children");
        check(() -> s.isSymmetric(TreeNode.of(1, 2, 3)), false, "two different children");
        check(() -> s.isSymmetric(TreeNode.of(1, 2, 2, 3, null, null, 3)), true, "mirror outside nodes");
        check(() -> s.isSymmetric(TreeNode.of(1, 2, 2, null, 3, 3)), true, "mirror inside nodes");
        check(() -> s.isSymmetric(TreeNode.of(1, 2, 2, 2, null, 2)), false, "same values, wrong shape");
        check(() -> s.isSymmetric(TreeNode.of(5, 4, 1, null, 1, null, 4, 2, null, 2)), false, "[5,4,1,null,1,null,4,2,null,2]");
        check(() -> s.isSymmetric(TreeNode.of(1, 2, 2, 3, 4, 4, 3, 5, 6, 7, 8, 8, 7, 6, 5)),
                true, "perfect symmetric tree of 15");
        summary();
    }
}
