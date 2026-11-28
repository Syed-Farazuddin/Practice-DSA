package good_to_practice;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Extra 1 · Maximum Width of Binary Tree · Medium
 * https://leetcode.com/problems/maximum-width-of-binary-tree/
 *
 * Width of a level = distance between its leftmost and rightmost non-null nodes, counting the null
 * positions in between. Return the maximum width.
 *
 * Hint (only after 25 min stuck): BFS with heap-style indexes (left = 2i, right = 2i + 1).
 * Subtract the level's first index to avoid overflow.
 */
public class MaximumWidthOfBinaryTree {

    public int widthOfBinaryTree(TreeNode root) {
        // TODO
        return 0;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new MaximumWidthOfBinaryTree();
        check(() -> s.widthOfBinaryTree(TreeNode.of(1, 3, 2, 5, 3, null, 9)), 4, "example 1");
        check(() -> s.widthOfBinaryTree(TreeNode.of(1, 3, 2, 5, null, null, 9, 6, null, 7)), 7, "example 2");
        check(() -> s.widthOfBinaryTree(TreeNode.of(1, 3, 2, 5)), 2, "example 3");
        summary();
    }
}
