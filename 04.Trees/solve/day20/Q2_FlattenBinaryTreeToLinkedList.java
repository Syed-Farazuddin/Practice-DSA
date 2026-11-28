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
 * Example 1:
 *   Input:  root = [1,2,5,3,4,null,6]
 *   Output: [1,null,2,null,3,null,4,null,5,null,6]
 *   Why:    Preorder 1,2,3,4,5,6 strung along right pointers.
 *
 * Constraints:
 *   - 0 <= number of nodes <= 2000
 *   - -100 <= Node.val <= 100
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
        check(() -> {
            TreeNode root = TreeNode.of();
            s.flatten(root);
            return TreeNode.toList(root);
        }, list(), "empty tree");
        check(() -> {
            TreeNode root = TreeNode.of(1, 2);
            s.flatten(root);
            return TreeNode.toList(root);
        }, list(1, null, 2), "left child moves to the right");
        check(() -> {
            TreeNode root = TreeNode.of(1, null, 2);
            s.flatten(root);
            return TreeNode.toList(root);
        }, list(1, null, 2), "already flat");
        check(() -> {
            TreeNode root = TreeNode.of(1, 2, null, 3, null, 4);
            s.flatten(root);
            return TreeNode.toList(root);
        }, list(1, null, 2, null, 3, null, 4), "left chain");
        check(() -> {
            TreeNode root = TreeNode.of(1, 2, 3, 4, 5, 6, 7);
            s.flatten(root);
            return TreeNode.toList(root);
        }, list(1, null, 2, null, 4, null, 5, null, 3, null, 6, null, 7), "perfect tree of 7");
        check(() -> {
            TreeNode root = TreeNode.of(1, 2, 3, null, 4, null, 5);
            s.flatten(root);
            return TreeNode.toList(root);
        }, list(1, null, 2, null, 4, null, 3, null, 5), "mixed shape");
        check(() -> {
            TreeNode root = TreeNode.leftChain(2000);
            s.flatten(root);
            return TreeNode.toList(root).size();
        }, 3999, "2000-node left chain");
        summary();
    }
}
