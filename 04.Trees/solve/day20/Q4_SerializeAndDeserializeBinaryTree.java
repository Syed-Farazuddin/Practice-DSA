package solve.day20;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 20 · Q4 · Serialize and Deserialize Binary Tree · Hard
 * https://leetcode.com/problems/serialize-and-deserialize-binary-tree/
 *
 * Design serialize(root) → String and deserialize(String) → tree, so that
 * deserialize(serialize(t)) rebuilds the same tree.
 *
 * Example 1:
 *   Input:  data = [1,2,3,null,null,4,5]
 *   Output: [1,2,3,null,null,4,5]
 *   Why:    Whatever string you choose, deserialize(serialize(root)) must rebuild this exact tree.
 *
 * Constraints:
 *   - 0 <= number of nodes <= 10^4
 *   - -1000 <= Node.val <= 1000
 *   - any string format is fine, as long as the round trip works
 *
 * Hint (only after 25 min stuck): Preorder with a marker like "#" for null, split by commas; read
 * back with an index or a queue.
 */
public class Q4_SerializeAndDeserializeBinaryTree {

    public String serialize(TreeNode root) {
        // TODO
        return "";
    }

    public TreeNode deserialize(String data) {
        // TODO
        return null;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q4_SerializeAndDeserializeBinaryTree();
        check(() -> TreeNode.toList(s.deserialize(s.serialize(TreeNode.of(1, 2, 3, null, null, 4, 5)))),
                list(1, 2, 3, null, null, 4, 5), "round trip");
        check(() -> TreeNode.toList(s.deserialize(s.serialize(TreeNode.of()))), list(), "empty tree");
        check(() -> TreeNode.toList(s.deserialize(s.serialize(TreeNode.of(-1, null, -2, -3)))),
                list(-1, null, -2, -3), "negatives");
        check(() -> TreeNode.toList(s.deserialize(s.serialize(TreeNode.of(1)))), list(1), "one node");
        check(() -> TreeNode.toList(s.deserialize(s.serialize(TreeNode.of(1000, -1000)))),
                list(1000, -1000), "extreme values (multi-digit, signs)");
        check(() -> TreeNode.toList(s.deserialize(s.serialize(TreeNode.of(1, 2, null, 3, null, 4, null, 5, null, 6)))),
                list(1, 2, null, 3, null, 4, null, 5, null, 6), "left chain");
        check(() -> TreeNode.toList(s.deserialize(s.serialize(TreeNode.of(1, null, 2, null, 3, null, 4, null, 5, null, 6)))),
                list(1, null, 2, null, 3, null, 4, null, 5, null, 6), "right chain");
        check(() -> TreeNode.toList(s.deserialize(s.serialize(TreeNode.of(0, 0, 0, 0, null, null, 0)))),
                list(0, 0, 0, 0, null, null, 0), "duplicate values");
        check(() -> TreeNode.toList(s.deserialize(s.serialize(TreeNode.of(5, 4, 7, 3, null, 2, null, -1, null, 9)))),
                list(5, 4, 7, 3, null, 2, null, -1, null, 9), "[5,4,7,3,null,2,null,-1,null,9]");
        check(() -> TreeNode.toList(s.deserialize(s.serialize(TreeNode.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, 62, 63)))),
                list(1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, 62, 63), "perfect tree of 63");
        check(() -> TreeNode.toList(s.deserialize(s.serialize(TreeNode.leftChain(10000)))).size(), 19999, "10000-node chain");
        summary();
    }
}
