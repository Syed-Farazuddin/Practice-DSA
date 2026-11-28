package solve.day08;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 8 · Q2 · Flood Fill · Easy
 * https://leetcode.com/problems/flood-fill/
 *
 * Starting at image[sr][sc], recolour that pixel and every 4-directionally connected pixel of the
 * same original colour to color. Return the image.
 *
 * Hint (only after 25 min stuck): DFS on the grid. If the new colour equals the old one, return
 * immediately (or you loop forever).
 */
public class Q2_FloodFill {

    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        // TODO
        return image;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q2_FloodFill();
        check(() -> s.floodFill(new int[][] {{1, 1, 1}, {1, 1, 0}, {1, 0, 1}}, 1, 1, 2),
                new int[][] {{2, 2, 2}, {2, 2, 0}, {2, 0, 1}}, "fill from the centre");
        check(() -> s.floodFill(new int[][] {{0, 0, 0}, {0, 0, 0}}, 0, 0, 0),
                new int[][] {{0, 0, 0}, {0, 0, 0}}, "same colour: nothing changes");
        summary();
    }
}
