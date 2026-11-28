package good_to_practice;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Extra 5 · Vertical Order Traversal of a Binary Tree · Hard
 * https://leetcode.com/problems/vertical-order-traversal-of-a-binary-tree/
 *
 * Group nodes by column (left child = col - 1, right child = col + 1), left to right. Within a
 * column order by row, and by value when row and column are equal.
 *
 * Example 1:
 *   Input:  root = [1,2,3,4,5,6,7]
 *   Output: [[4],[2],[1,5,6],[3],[7]]
 *   Why:    5 and 6 share row 2, column 0, so they are sorted by value.
 *
 * Constraints:
 *   - 1 <= number of nodes <= 1000
 *   - 0 <= Node.val <= 1000
 *
 * Hint (only after 25 min stuck): Collect (col, row, val) for every node, sort, then group by col.
 */
public class VerticalOrderTraversalOfABinaryTree {

    public List<List<Integer>> verticalTraversal(TreeNode root) {
        // TODO
        return new ArrayList<>();
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new VerticalOrderTraversalOfABinaryTree();
        check(() -> s.verticalTraversal(TreeNode.of(3, 9, 20, null, null, 15, 7)),
                lists(new int[][] {{9}, {3, 15}, {20}, {7}}), "example 1");
        check(() -> s.verticalTraversal(TreeNode.of(1, 2, 3, 4, 5, 6, 7)),
                lists(new int[][] {{4}, {2}, {1, 5, 6}, {3}, {7}}), "example 2");
        check(() -> s.verticalTraversal(TreeNode.of(1, 2, 3, 4, 6, 5, 7)),
                lists(new int[][] {{4}, {2}, {1, 5, 6}, {3}, {7}}), "ties sorted by value");
        check(() -> s.verticalTraversal(TreeNode.of(1)), lists(new int[][] {{1}}), "one node");
        check(() -> s.verticalTraversal(TreeNode.of(1, 2, null, 3, null, 4)),
                lists(new int[][] {{4}, {3}, {2}, {1}}), "left chain: one node per column");
        check(() -> s.verticalTraversal(TreeNode.of(3, 1, 4, 0, 2, 2)),
                lists(new int[][] {{0}, {1}, {3, 2, 2}, {4}}), "[3,1,4,0,2,2]: duplicate values in the same cell");
        check(() -> s.verticalTraversal(TreeNode.of(0, 8, 1, null, null, 3, 2, null, 4, 5, null, null, 7, 6)),
                lists(new int[][] {{8}, {0, 3, 6}, {1, 4, 5}, {2, 7}}), "zig-zag tree");
        check(() -> s.verticalTraversal(TreeNode.of(1, 2, 3, null, 4, 5)),
                lists(new int[][] {{2}, {1, 4, 5}, {3}}), "4 and 5 meet in column 0 on the same row");
        check(() -> s.verticalTraversal(TreeNode.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31)),
                lists(new int[][] {{16}, {8}, {4, 17, 18, 20, 24}, {2, 9, 10, 12}, {1, 5, 6, 19, 21, 22, 25, 26, 28}, {3, 11, 13, 14}, {7, 23, 27, 29, 30}, {15}, {31}}), "perfect tree of 31");
        summary();
    }
}
