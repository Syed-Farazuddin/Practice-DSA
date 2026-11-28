package solve.day15;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 15 · Q5 · Word Search · Medium
 * https://leetcode.com/problems/word-search/
 *
 * Can word be built from letters of sequentially adjacent cells (up/down/left/right), using each
 * cell once?
 *
 * Hint (only after 25 min stuck): DFS from each cell; mark the cell (e.g. with #) before recursing
 * and restore it after.
 */
public class Q5_WordSearch {

    public boolean exist(char[][] board, String word) {
        // TODO
        return false;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q5_WordSearch();
        check(() -> s.exist(grid("ABCE", "SFCS", "ADEE"), "ABCCED"), true, "ABCCED");
        check(() -> s.exist(grid("ABCE", "SFCS", "ADEE"), "SEE"), true, "SEE");
        check(() -> s.exist(grid("ABCE", "SFCS", "ADEE"), "ABCB"), false, "ABCB reuses a cell");
        summary();
    }
}
