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
 * Example 1:
 *   Input:  matrix = [[1,5,9],[10,11,13],[12,13,15]], k = 8
 *   Output: 13
 *   Why:    Sorted: 1,5,9,10,11,12,13,13,15. The 8th is 13.
 *
 * Constraints:
 *   - n == matrix.length == matrix[i].length
 *   - 1 <= n <= 300
 *   - -10^9 <= matrix[i][j] <= 10^9
 *   - 1 <= k <= n^2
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
        check(() -> s.kthSmallest(new int[][] {{1, 2}, {1, 3}}, 1), 1, "k = 1");
        check(() -> s.kthSmallest(new int[][] {{1, 2}, {1, 3}}, 2), 1, "duplicates: 1 counted twice");
        check(() -> s.kthSmallest(new int[][] {{1, 2}, {1, 3}}, 4), 3, "k = n^2: the max");
        check(() -> s.kthSmallest(new int[][] {{1, 3, 5}, {6, 7, 12}, {11, 14, 14}}, 6), 11, "k = 6");
        check(() -> s.kthSmallest(new int[][] {{-1000000000, 0}, {0, 1000000000}}, 4),
                1000000000, "extreme values (mid can overflow)");
        check(() -> s.kthSmallest(new int[][] {{2, 2, 2}, {2, 2, 2}, {2, 2, 2}}, 5), 2, "all equal");
        check(() -> s.kthSmallest(java.util.stream.IntStream.range(0, 300).mapToObj(i -> range(i, i + 300)).toArray(int[][]::new), 45000),
                299, "300 x 300, k = 45000");
        summary();
    }
}
