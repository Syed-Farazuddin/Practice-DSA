package solve.day20;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 20 · Q5 · Binary Tree Cameras · Hard
 * https://leetcode.com/problems/binary-tree-cameras/
 *
 * A camera on a node watches its parent, itself and its children. Return the minimum cameras
 * needed to watch every node.
 *
 * Hint (only after 25 min stuck): Greedy postorder with 3 states: needs a camera / has a camera /
 * covered. Put cameras on parents of leaves.
 */
public class Q5_BinaryTreeCameras {

    public int minCameraCover(TreeNode root) {
        // TODO
        return 0;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q5_BinaryTreeCameras();
        check(() -> s.minCameraCover(TreeNode.of(0, 0, null, 0, 0)), 1, "one camera");
        check(() -> s.minCameraCover(TreeNode.of(0, 0, null, 0, null, 0, null, null, 0)), 2, "a chain of 5");
        summary();
    }
}
