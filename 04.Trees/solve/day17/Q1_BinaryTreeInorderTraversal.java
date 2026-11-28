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
 * Example 1:
 *   Input:  root = [1,null,2,3]
 *   Output: [1,3,2]
 *   Why:    Left subtree (none), root 1, then the right subtree 2 → its left 3 comes first.
 *
 * Constraints:
 *   - 0 <= number of nodes <= 100
 *   - -100 <= Node.val <= 100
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
        check(() -> s.inorderTraversal(TreeNode.of(1)), list(1), "one node");
        check(() -> s.inorderTraversal(TreeNode.of(1, 2)), list(2, 1), "only a left child");
        check(() -> s.inorderTraversal(TreeNode.of(1, null, 2)), list(1, 2), "only a right child");
        check(() -> s.inorderTraversal(TreeNode.of(1, 2, null, 3, null, 4, null, 5, null, 6)),
                list(6, 5, 4, 3, 2, 1), "left chain: output is reversed");
        check(() -> s.inorderTraversal(TreeNode.of(1, null, 2, null, 3, null, 4, null, 5, null, 6)),
                list(1, 2, 3, 4, 5, 6), "right chain: output is in order");
        check(() -> s.inorderTraversal(TreeNode.of(4, 2, 6, 1, 3, 5, 7)), list(1, 2, 3, 4, 5, 6, 7), "BST: inorder is sorted");
        check(() -> s.inorderTraversal(TreeNode.of(-100, 100, -50)), list(100, -100, -50), "negative values");
        check(() -> s.inorderTraversal(TreeNode.of(0, 0, 0, 0, null, null, 0)), list(0, 0, 0, 0, 0), "duplicate values");
        check(() -> s.inorderTraversal(TreeNode.of(1, 2, null, 3, null, 4, null, 5, null, 6, null, 7, null, 8, null, 9, null, 10, null, 11, null, 12, null, 13, null, 14, null, 15, null, 16, null, 17, null, 18, null, 19, null, 20, null, 21, null, 22, null, 23, null, 24, null, 25, null, 26, null, 27, null, 28, null, 29, null, 30, null, 31, null, 32, null, 33, null, 34, null, 35, null, 36, null, 37, null, 38, null, 39, null, 40, null, 41, null, 42, null, 43, null, 44, null, 45, null, 46, null, 47, null, 48, null, 49, null, 50, null, 51, null, 52, null, 53, null, 54, null, 55, null, 56, null, 57, null, 58, null, 59, null, 60, null, 61, null, 62, null, 63, null, 64, null, 65, null, 66, null, 67, null, 68, null, 69, null, 70, null, 71, null, 72, null, 73, null, 74, null, 75, null, 76, null, 77, null, 78, null, 79, null, 80, null, 81, null, 82, null, 83, null, 84, null, 85, null, 86, null, 87, null, 88, null, 89, null, 90, null, 91, null, 92, null, 93, null, 94, null, 95, null, 96, null, 97, null, 98, null, 99, null, 100)),
                list(100, 99, 98, 97, 96, 95, 94, 93, 92, 91, 90, 89, 88, 87, 86, 85, 84, 83, 82, 81, 80, 79, 78, 77, 76, 75, 74, 73, 72, 71, 70, 69, 68, 67, 66, 65, 64, 63, 62, 61, 60, 59, 58, 57, 56, 55, 54, 53, 52, 51, 50, 49, 48, 47, 46, 45, 44, 43, 42, 41, 40, 39, 38, 37, 36, 35, 34, 33, 32, 31, 30, 29, 28, 27, 26, 25, 24, 23, 22, 21, 20, 19, 18, 17, 16, 15, 14, 13, 12, 11, 10, 9, 8, 7, 6, 5, 4, 3, 2, 1), "100-node left chain");
        summary();
    }
}
