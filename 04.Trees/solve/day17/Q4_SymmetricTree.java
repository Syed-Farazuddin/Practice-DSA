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
        summary();
    }
}
