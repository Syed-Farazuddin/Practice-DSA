package good_to_practice;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Extra 6 · Maximal Rectangle · Hard
 * https://leetcode.com/problems/maximal-rectangle/
 *
 * In a grid of '0'/'1', return the area of the largest rectangle containing only '1's.
 *
 * Hint (only after 25 min stuck): Each row is the base of a histogram of heights; run Largest
 * Rectangle in Histogram per row.
 */
public class MaximalRectangle {

    public int maximalRectangle(char[][] matrix) {
        // TODO
        return 0;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new MaximalRectangle();
        check(() -> s.maximalRectangle(grid("10100", "10111", "11111", "10010")), 6, "example 1");
        check(() -> s.maximalRectangle(grid("0")), 0, "no 1s");
        check(() -> s.maximalRectangle(grid("1")), 1, "one cell");
        summary();
    }
}
