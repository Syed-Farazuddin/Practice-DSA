package solve.day19;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 19 · Q6 · Binary Search Tree Iterator · Medium
 * https://leetcode.com/problems/binary-search-tree-iterator/
 *
 * Design an iterator over the BST's inorder traversal: next() returns the next smallest value and
 * hasNext() says whether one exists. Aim for O(h) memory.
 *
 * Hint (only after 25 min stuck): A stack holding the left spine. next() pops, then pushes the
 * left spine of the right child.
 */
public class Q6_BinarySearchTreeIterator {

    public Q6_BinarySearchTreeIterator(TreeNode root) {
        // TODO
    }

    public int next() {
        // TODO
        return 0;
    }

    public boolean hasNext() {
        // TODO
        return false;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var it = new Q6_BinarySearchTreeIterator(TreeNode.of(7, 3, 15, null, null, 9, 20));
        check(() -> it.next(), 3, "next → 3");
        check(() -> it.next(), 7, "next → 7");
        check(() -> it.hasNext(), true, "hasNext → true");
        check(() -> it.next(), 9, "next → 9");
        check(() -> it.next(), 15, "next → 15");
        check(() -> it.next(), 20, "next → 20");
        check(() -> it.hasNext(), false, "hasNext → false");
        summary();
    }
}
