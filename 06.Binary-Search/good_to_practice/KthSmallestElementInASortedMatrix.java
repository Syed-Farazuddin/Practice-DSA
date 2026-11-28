package good_to_practice;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Extra 4 · Kth Smallest Element in a Sorted Matrix · Medium
 * https://leetcode.com/problems/kth-smallest-element-in-a-sorted-matrix/
 *
 * Rows and columns are sorted ascending. Return the kth smallest element.
 *
 * Hint (only after 25 min stuck): Binary search on the VALUE; count elements <= mid by walking
 * from the bottom-left corner.
 */
public class KthSmallestElementInASortedMatrix {

    public int kthSmallest(int[][] matrix, int k) {
        // TODO
        return 0;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new KthSmallestElementInASortedMatrix();
        check(() -> s.kthSmallest(new int[][] {{1, 5, 9}, {10, 11, 13}, {12, 13, 15}}, 8), 13, "k = 8");
        check(() -> s.kthSmallest(new int[][] {{-5}}, 1), -5, "1 x 1");
        summary();
    }
}
