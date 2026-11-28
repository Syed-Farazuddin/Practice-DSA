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
        summary();
    }
}
