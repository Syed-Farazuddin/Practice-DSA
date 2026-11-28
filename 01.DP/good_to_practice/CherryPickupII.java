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
 * Example 1:
 *   Input:  grid = [[3,1,1],[2,5,1],[1,5,5],[2,1,1]]
 *   Output: 24
 *   Why:    Robot 1: 3+2+5+2 = 12. Robot 2: 1+5+5+1 = 12. Total 24.
 *
 * Constraints:
 *   - 2 <= rows, cols <= 70
 *   - 0 <= grid[i][j] <= 100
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
        check(() -> s.cherryPickup(new int[][] {{1, 0, 0, 0, 0, 0, 1}, {2, 0, 0, 0, 0, 3, 0}, {2, 0, 9, 0, 0, 0, 0}, {0, 3, 0, 5, 4, 0, 0}, {1, 0, 2, 3, 0, 0, 6}}),
                28, "5 x 7");
        check(() -> s.cherryPickup(new int[][] {{1, 1}, {1, 1}}), 4, "2 x 2");
        check(() -> s.cherryPickup(new int[][] {{0, 0}, {0, 0}}), 0, "all zero");
        check(() -> s.cherryPickup(new int[][] {{5, 5}, {5, 5}, {5, 5}}), 30, "3 x 2: both robots take one column each");
        check(() -> s.cherryPickup(new int[][] {{0, 0, 0}, {0, 9, 0}, {0, 0, 0}}), 9, "shared cell counts only once");
        check(() -> s.cherryPickup(new int[][] {{1, 0, 1}, {0, 100, 0}}), 102, "both want the same cell");
        check(() -> s.cherryPickup(new int[][] {{100, 100, 100, 100, 100}, {100, 100, 100, 100, 100}, {100, 100, 100, 100, 100}, {100, 100, 100, 100, 100}}),
                800, "all max values");
        check(() -> s.cherryPickup(new int[][] {{0, 7, 14, 21, 28, 35, 42, 49, 56, 63}, {13, 20, 27, 34, 41, 48, 55, 62, 69, 76}, {26, 33, 40, 47, 54, 61, 68, 75, 82, 89}, {39, 46, 53, 60, 67, 74, 81, 88, 95, 1}, {52, 59, 66, 73, 80, 87, 94, 0, 7, 14}, {65, 72, 79, 86, 93, 100, 6, 13, 20, 27}, {78, 85, 92, 99, 5, 12, 19, 26, 33, 40}, {91, 98, 4, 11, 18, 25, 32, 39, 46, 53}, {3, 10, 17, 24, 31, 38, 45, 52, 59, 66}, {16, 23, 30, 37, 44, 51, 58, 65, 72, 79}}),
                1229, "10 x 10");
        check(() -> s.cherryPickup(randGrid(70, 70, 0, 100, 70)), 11300, "70 x 70 (needs O(rows·cols^2) DP)");
        summary();
    }
}
