package solve.day18;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 18 · Q3 · Binary Tree Right Side View · Medium
 * https://leetcode.com/problems/binary-tree-right-side-view/
 *
 * Return the values you would see standing on the right of the tree, top to bottom.
 *
 * Hint (only after 25 min stuck): Last node of each BFS level, or DFS right-first adding the first
 * node seen at each depth.
 */
public class Q3_BinaryTreeRightSideView {

    public List<Integer> rightSideView(TreeNode root) {
        // TODO
        return new ArrayList<>();
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q3_BinaryTreeRightSideView();
        check(() -> s.rightSideView(TreeNode.of(1, 2, 3, null, 5, null, 4)), list(1, 3, 4), "example 1");
        check(() -> s.rightSideView(TreeNode.of(1, 2, 3, 4)), list(1, 3, 4), "a deeper left node shows");
        check(() -> s.rightSideView(TreeNode.of(1, null, 3)), list(1, 3), "example 2");
        summary();
    }
}
