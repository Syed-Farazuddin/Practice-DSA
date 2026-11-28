package good_to_practice;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Extra 2 · Recover Binary Search Tree · Medium
 * https://leetcode.com/problems/recover-binary-search-tree/
 *
 * Exactly two nodes of a BST were swapped by mistake. Fix the tree without changing its structure.
 *
 * Example 1:
 *   Input:  root = [1,3,null,null,2]
 *   Output: [3,1,null,null,2]
 *   Why:    1 and 3 were swapped.
 *
 * Example 2:
 *   Input:  root = [3,1,4,null,null,2]
 *   Output: [2,1,4,null,null,3]
 *   Why:    2 and 3 were swapped.
 *
 * Constraints:
 *   - 2 <= number of nodes <= 1000
 *   - -2^31 <= Node.val <= 2^31 - 1
 *   - exactly two values are swapped
 *
 * Hint (only after 25 min stuck): Inorder should be sorted: find the first and last place where
 * prev > current, then swap those values.
 */
public class RecoverBinarySearchTree {

    public void recoverTree(TreeNode root) {
        // TODO
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new RecoverBinarySearchTree();
        check(() -> {
            TreeNode root = TreeNode.of(1, 3, null, null, 2);
            s.recoverTree(root);
            return TreeNode.toList(root);
        }, list(3, 1, null, null, 2), "[1,3,null,null,2]");
        check(() -> {
            TreeNode root = TreeNode.of(3, 1, 4, null, null, 2);
            s.recoverTree(root);
            return TreeNode.toList(root);
        }, list(2, 1, 4, null, null, 3), "[3,1,4,null,null,2]");
        check(() -> {
            TreeNode root = TreeNode.of(1, 2);
            s.recoverTree(root);
            return TreeNode.toList(root);
        }, list(2, 1), "two nodes");
        check(() -> {
            TreeNode root = TreeNode.of(2, null, 1);
            s.recoverTree(root);
            return TreeNode.toList(root);
        }, list(1, null, 2), "two nodes on the right");
        check(() -> {
            TreeNode root = TreeNode.of(2, 3, 1);
            s.recoverTree(root);
            return TreeNode.toList(root);
        }, list(2, 1, 3), "root children swapped");
        check(() -> {
            TreeNode root = TreeNode.of(4, 2, 6, 3, 1, 5, 7);
            s.recoverTree(root);
            return TreeNode.toList(root);
        }, list(4, 2, 6, 1, 3, 5, 7), "adjacent in inorder (1 and 3)");
        check(() -> {
            TreeNode root = TreeNode.of(4, 7, 6, 1, 3, 5, 2);
            s.recoverTree(root);
            return TreeNode.toList(root);
        }, list(4, 2, 6, 1, 3, 5, 7), "far apart in inorder (2 and 7)");
        check(() -> {
            TreeNode root = TreeNode.of(5, 3, 9, -2147483648, 2);
            s.recoverTree(root);
            return TreeNode.toList(root);
        }, list(5, 2, 9, -2147483648, 3), "[5,3,9,-2147483648,2]");
        check(() -> {
            TreeNode root = TreeNode.of(2147483647, null, -2147483648);
            s.recoverTree(root);
            return TreeNode.toList(root);
        }, list(-2147483648, null, 2147483647), "MIN and MAX swapped");
        summary();
    }
}
