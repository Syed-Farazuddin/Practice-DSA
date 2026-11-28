package solve.day17;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 17 · Q1 · Binary Tree Inorder Traversal · Easy
 * https://leetcode.com/problems/binary-tree-inorder-traversal/
 *
 * Return the inorder traversal (left, root, right). Do it recursively, then iteratively with a
 * stack.
 *
 * Hint (only after 25 min stuck): Iterative: go left pushing nodes; pop, visit, then move to the
 * right child.
 */
public class Q1_BinaryTreeInorderTraversal {

    public List<Integer> inorderTraversal(TreeNode root) {
        // TODO
        return new ArrayList<>();
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q1_BinaryTreeInorderTraversal();
        check(() -> s.inorderTraversal(TreeNode.of(1, null, 2, 3)), list(1, 3, 2), "[1,null,2,3]");
        check(() -> s.inorderTraversal(TreeNode.of()), list(), "empty tree");
        check(() -> s.inorderTraversal(TreeNode.of(1, 2, 3, 4, 5, null, 8, null, null, 6, 7, 9)),
                list(4, 2, 6, 5, 7, 1, 3, 9, 8), "bigger tree");
        summary();
    }
}
