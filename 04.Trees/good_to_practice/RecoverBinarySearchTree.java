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
        }, list(3, 1, null, null, 2), "1 and 3 swapped");
        check(() -> {
            TreeNode root = TreeNode.of(3, 1, 4, null, null, 2);
            s.recoverTree(root);
            return TreeNode.toList(root);
        }, list(2, 1, 4, null, null, 3), "2 and 3 swapped");
        summary();
    }
}
