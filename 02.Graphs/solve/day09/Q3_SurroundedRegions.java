package solve.day09;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 9 · Q3 · Surrounded Regions · Medium
 * https://leetcode.com/problems/surrounded-regions/
 *
 * Flip every 'O' region that is completely surrounded by 'X' into 'X'. An 'O' connected to the
 * border is never flipped. Modify board in place.
 *
 * Hint (only after 25 min stuck): Think backwards: DFS from every border O and mark it safe. Flip
 * everything else.
 */
public class Q3_SurroundedRegions {

    public void solve(char[][] board) {
        // TODO
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q3_SurroundedRegions();
        check(() -> {
            char[][] board = grid("XXXX", "XOOX", "XXOX", "XOXX");
            s.solve(board);
            return board;
        }, grid("XXXX", "XXXX", "XXXX", "XOXX"), "border O survives");
        check(() -> {
            char[][] board = grid("X");
            s.solve(board);
            return board;
        }, grid("X"), "single X");
        summary();
    }
}
