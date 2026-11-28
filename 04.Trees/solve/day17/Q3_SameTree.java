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
        summary();
    }
}
