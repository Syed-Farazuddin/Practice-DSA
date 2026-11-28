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
 * Example 1:
 *   Input:  root = [1,3,2,5,3,null,9]
 *   Output: 4
 *   Why:    The last level spans 5, 3, null, 9 → width 4.
 *
 * Constraints:
 *   - 1 <= number of nodes <= 3000
 *   - the answer fits in a 32-bit int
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
        check(() -> s.widthOfBinaryTree(TreeNode.of(1)), 1, "one node");
        check(() -> s.widthOfBinaryTree(TreeNode.of(1, 2, null, 3, null, 4, null, 5)), 1, "left chain → 1");
        check(() -> s.widthOfBinaryTree(TreeNode.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15)),
                8, "perfect tree of 15 → 8");
        check(() -> s.widthOfBinaryTree(TreeNode.of(1, 2, 3, 4, null, null, 5)), 4, "outermost nodes only");
        check(() -> s.widthOfBinaryTree(TreeNode.of(1, 1, 1, 1, null, null, 1, 1, null, null, 1)),
                8, "width grows on the last level");
        check(() -> s.widthOfBinaryTree(TreeNode.of(0, 0, 0, null, 0, 0, null, null, 0, 0)),
                2, "[0,0,0,null,0,0,null,null,0,0] → 2");
        check(() -> s.widthOfBinaryTree(TreeNode.of(1, 2, 3, 4, null, null, 5, 6, null, null, 7)),
                8, "two arms spreading apart → 8");
        summary();
    }
}
