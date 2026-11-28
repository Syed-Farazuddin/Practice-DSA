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
 * Example 1:
 *   Input:  root = [1,2,3,null,5,null,4]
 *   Output: [1,3,4]
 *   Why:    From the right you see 1, then 3, then 4.
 *
 * Example 2:
 *   Input:  root = [1,2,3,4]
 *   Output: [1,3,4]
 *   Why:    Nothing on the right reaches depth 2, so the left-side 4 is visible.
 *
 * Constraints:
 *   - 0 <= number of nodes <= 100
 *   - -100 <= Node.val <= 100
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
        check(() -> s.rightSideView(TreeNode.of()), list(), "empty");
        check(() -> s.rightSideView(TreeNode.of(1)), list(1), "one node");
        check(() -> s.rightSideView(TreeNode.of(1, 2, null, 3, null, 4)), list(1, 2, 3, 4), "left chain: every node is visible");
        check(() -> s.rightSideView(TreeNode.of(1, 2, 3, 4, 5, 6, 7)), list(1, 3, 7), "perfect tree: the right edge");
        check(() -> s.rightSideView(TreeNode.of(1, 2, 3, null, 5, null, null, 6)),
                list(1, 3, 5, 6), "deepest node is on the left side");
        summary();
    }
}
