package solve.day07;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 7 · Q2 · House Robber III · Medium
 * https://leetcode.com/problems/house-robber-iii/
 *
 * The houses form a binary tree. You can't rob a node and its direct parent on the same night.
 * Return the most money you can rob.
 *
 * Hint (only after 25 min stuck): DP on trees: return a pair {robThisNode, skipThisNode} from each
 * subtree.
 */
public class Q2_HouseRobberIII {

    public int rob(TreeNode root) {
        // TODO
        return 0;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q2_HouseRobberIII();
        check(() -> s.rob(TreeNode.of(3, 2, 3, null, 3, null, 1)), 7, "3 + 3 + 1");
        check(() -> s.rob(TreeNode.of(3, 4, 5, 1, 3, null, 1)), 9, "4 + 5");
        summary();
    }
}
