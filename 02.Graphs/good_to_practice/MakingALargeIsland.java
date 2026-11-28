package good_to_practice;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Extra 2 · Making A Large Island · Hard
 * https://leetcode.com/problems/making-a-large-island/
 *
 * You may change at most one 0 into a 1. Return the size of the largest island possible.
 *
 * Hint (only after 25 min stuck): Label every island with an id and its size, then for each 0 add
 * up the distinct neighbouring islands.
 */
public class MakingALargeIsland {

    public int largestIsland(int[][] grid) {
        // TODO
        return 0;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new MakingALargeIsland();
        check(() -> s.largestIsland(new int[][] {{1, 0}, {0, 1}}), 3, "join the two 1s");
        check(() -> s.largestIsland(new int[][] {{1, 1}, {1, 0}}), 4, "fill the gap");
        check(() -> s.largestIsland(new int[][] {{1, 1}, {1, 1}}), 4, "no 0 to flip");
        summary();
    }
}
