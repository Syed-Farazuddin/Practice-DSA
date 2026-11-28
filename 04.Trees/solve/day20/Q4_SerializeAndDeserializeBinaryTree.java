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
        summary();
    }
}
