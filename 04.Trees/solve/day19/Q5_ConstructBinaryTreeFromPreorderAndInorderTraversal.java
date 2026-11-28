package solve.day19;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 19 · Q5 · Construct Binary Tree from Preorder and Inorder Traversal · Medium
 * https://leetcode.com/problems/construct-binary-tree-from-preorder-and-inorder-traversal/
 *
 * Rebuild the tree from its preorder and inorder traversals (values are unique).
 *
 * Hint (only after 25 min stuck): preorder[0] is the root; its index in inorder splits left and
 * right. Map value → inorder index.
 */
public class Q5_ConstructBinaryTreeFromPreorderAndInorderTraversal {

    public TreeNode buildTree(int[] preorder, int[] inorder) {
        // TODO
        return null;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q5_ConstructBinaryTreeFromPreorderAndInorderTraversal();
        check(() -> TreeNode.toList(s.buildTree(new int[] {3, 9, 20, 15, 7}, new int[] {9, 3, 15, 20, 7})),
                list(3, 9, 20, null, null, 15, 7), "5 nodes");
        check(() -> TreeNode.toList(s.buildTree(new int[] {-1}, new int[] {-1})), list(-1), "one node");
        summary();
    }
}
