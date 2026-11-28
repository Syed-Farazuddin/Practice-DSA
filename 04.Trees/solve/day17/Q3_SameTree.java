package solve.day17;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 17 · Q3 · Same Tree · Easy
 * https://leetcode.com/problems/same-tree/
 *
 * Are the two trees identical in shape and values?
 *
 * Example 1:
 *   Input:  p = [1,2], q = [1,null,2]
 *   Output: false
 *   Why:    2 is a left child in one tree, a right child in the other.
 *
 * Constraints:
 *   - 0 <= number of nodes <= 100
 *   - -10^4 <= Node.val <= 10^4
 *
 * Hint (only after 25 min stuck): Both null → true; one null → false; compare values and recurse.
 */
public class Q3_SameTree {

    public boolean isSameTree(TreeNode p, TreeNode q) {
        // TODO
        return false;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q3_SameTree();
        check(() -> s.isSameTree(TreeNode.of(1, 2, 3), TreeNode.of(1, 2, 3)), true, "same");
        check(() -> s.isSameTree(TreeNode.of(1, 2), TreeNode.of(1, null, 2)), false, "different shape");
        check(() -> s.isSameTree(TreeNode.of(1, 2, 1), TreeNode.of(1, 1, 2)), false, "same values, swapped");
        check(() -> s.isSameTree(TreeNode.of(), TreeNode.of()), true, "both empty → true");
        check(() -> s.isSameTree(TreeNode.of(1), TreeNode.of()), false, "one empty");
        check(() -> s.isSameTree(TreeNode.of(), TreeNode.of(1)), false, "other one empty");
        check(() -> s.isSameTree(TreeNode.of(1), TreeNode.of(1)), true, "single equal nodes");
        check(() -> s.isSameTree(TreeNode.of(1), TreeNode.of(2)), false, "single different nodes");
        check(() -> s.isSameTree(TreeNode.of(1, 2, 3, 4), TreeNode.of(1, 2, 3)), false, "extra node deep down");
        check(() -> s.isSameTree(TreeNode.of(1, 2, 3, null, 4), TreeNode.of(1, 2, 3, 4)),
                false, "same values, different position");
        check(() -> s.isSameTree(TreeNode.of(0, -10000, 10000), TreeNode.of(0, -10000, 10000)), true, "extreme values");
        check(() -> s.isSameTree(TreeNode.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, 62, 63, 64, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 91, 92, 93, 94, 95, 96, 97, 98, 99, 100), TreeNode.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, 62, 63, 64, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 91, 92, 93, 94, 95, 96, 97, 98, 99, 100)),
                true, "two equal trees of 100");
        summary();
    }
}
