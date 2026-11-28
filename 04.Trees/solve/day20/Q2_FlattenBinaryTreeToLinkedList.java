package solve.day20;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 20 · Q2 · Flatten Binary Tree to Linked List · Medium
 * https://leetcode.com/problems/flatten-binary-tree-to-linked-list/
 *
 * Flatten the tree in place into a "linked list" using right pointers, in preorder. All left
 * pointers become null.
 *
 * Hint (only after 25 min stuck): Reverse postorder (right, left, root) with a "prev" pointer, or
 * Morris-style rewiring.
 */
public class Q2_FlattenBinaryTreeToLinkedList {

    public void flatten(TreeNode root) {
        // TODO
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q2_FlattenBinaryTreeToLinkedList();
        check(() -> {
            TreeNode root = TreeNode.of(1, 2, 5, 3, 4, null, 6);
            s.flatten(root);
            return TreeNode.toList(root);
        }, list(1, null, 2, null, 3, null, 4, null, 5, null, 6), "6 nodes");
        check(() -> {
            TreeNode root = TreeNode.of(0);
            s.flatten(root);
            return TreeNode.toList(root);
        }, list(0), "one node");
        summary();
    }
}
