package good_to_practice;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Extra 3 · Cherry Pickup II · Hard
 * https://leetcode.com/problems/cherry-pickup-ii/
 *
 * Two robots start at the top-left and top-right of the grid and move down one row at a time
 * (down-left, down, or down-right). They collect the cherries on their cells; a shared cell counts
 * once. Return the maximum cherries collected.
 *
 * Hint (only after 25 min stuck): 3D DP: f(row, col1, col2), trying all 9 move pairs.
 */
public class CherryPickupII {

    public int cherryPickup(int[][] grid) {
        // TODO
        return 0;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new CherryPickupII();
        check(() -> s.cherryPickup(new int[][] {{3, 1, 1}, {2, 5, 1}, {1, 5, 5}, {2, 1, 1}}), 24, "4 x 3");
        check(() -> s.cherryPickup(new int[][] {{1, 0, 0, 0, 0, 0, 1}, {2, 0, 0, 0, 0, 3, 0}, {2, 0, 9, 0, 0, 0, 0},
                {0, 3, 0, 5, 4, 0, 0}, {1, 0, 2, 3, 0, 0, 6}}), 28, "5 x 7");
        summary();
    }
}
