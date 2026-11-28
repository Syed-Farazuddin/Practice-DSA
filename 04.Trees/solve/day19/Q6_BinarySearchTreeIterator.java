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
 * Example 1:
 *   Input:  ["BSTIterator", "next", "next", "hasNext", "next", "hasNext", "next", "hasNext", "next", "hasNext"]
 *           [[[7,3,15,null,null,9,20]], [], [], [], [], [], [], [], [], []]
 *   Output: [null, 3, 7, true, 9, true, 15, true, 20, false]
 *
 * Constraints:
 *   - 1 <= number of nodes <= 10^5
 *   - next() is only called when hasNext() is true
 *   - aim for O(1) average time and O(h) memory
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
        System.out.println("\n— LeetCode example —");
        {
            var it = new Q6_BinarySearchTreeIterator(TreeNode.of(7, 3, 15, null, null, 9, 20));
            check(() -> it.next(), 3, "next() → 3");
            check(() -> it.next(), 7, "next() → 7");
            check(() -> it.hasNext(), true, "hasNext() → true");
            check(() -> it.next(), 9, "next() → 9");
            check(() -> it.hasNext(), true, "hasNext() → true");
            check(() -> it.next(), 15, "next() → 15");
            check(() -> it.hasNext(), true, "hasNext() → true");
            check(() -> it.next(), 20, "next() → 20");
            check(() -> it.hasNext(), false, "hasNext() → false");
        }
        System.out.println("\n— single node —");
        {
            var it = new Q6_BinarySearchTreeIterator(TreeNode.of(1));
            check(() -> it.hasNext(), true, "hasNext() → true");
            check(() -> it.next(), 1, "next() → 1");
            check(() -> it.hasNext(), false, "hasNext() → false");
        }
        System.out.println("\n— left chain 5-4-3-2-1 —");
        {
            var it = new Q6_BinarySearchTreeIterator(TreeNode.of(5, 4, null, 3, null, 2, null, 1));
            check(() -> it.next(), 1, "next() → 1");
            check(() -> it.next(), 2, "next() → 2");
            check(() -> it.next(), 3, "next() → 3");
            check(() -> it.next(), 4, "next() → 4");
            check(() -> it.next(), 5, "next() → 5");
            check(() -> it.hasNext(), false, "hasNext() → false");
        }
        System.out.println("\n— right chain 1-2-3 —");
        {
            var it = new Q6_BinarySearchTreeIterator(TreeNode.of(1, null, 2, null, 3));
            check(() -> it.hasNext(), true, "hasNext() → true");
            check(() -> it.next(), 1, "next() → 1");
            check(() -> it.next(), 2, "next() → 2");
            check(() -> it.hasNext(), true, "hasNext() → true");
            check(() -> it.next(), 3, "next() → 3");
            check(() -> it.hasNext(), false, "hasNext() → false");
        }
        System.out.println("\n— hasNext many times in a row does not advance —");
        {
            var it = new Q6_BinarySearchTreeIterator(TreeNode.of(2, 1, 3));
            check(() -> it.hasNext(), true, "hasNext() → true");
            check(() -> it.hasNext(), true, "hasNext() → true");
            check(() -> it.hasNext(), true, "hasNext() → true");
            check(() -> it.next(), 1, "next() → 1");
            check(() -> it.next(), 2, "next() → 2");
            check(() -> it.next(), 3, "next() → 3");
            check(() -> it.hasNext(), false, "hasNext() → false");
            check(() -> it.hasNext(), false, "hasNext() → false");
        }
        System.out.println("\n— perfect BST of 7 —");
        {
            var it = new Q6_BinarySearchTreeIterator(TreeNode.of(4, 2, 6, 1, 3, 5, 7));
            check(() -> it.next(), 1, "next() → 1");
            check(() -> it.next(), 2, "next() → 2");
            check(() -> it.next(), 3, "next() → 3");
            check(() -> it.next(), 4, "next() → 4");
            check(() -> it.next(), 5, "next() → 5");
            check(() -> it.next(), 6, "next() → 6");
            check(() -> it.next(), 7, "next() → 7");
            check(() -> it.hasNext(), false, "hasNext() → false");
        }
        summary();
    }
}
