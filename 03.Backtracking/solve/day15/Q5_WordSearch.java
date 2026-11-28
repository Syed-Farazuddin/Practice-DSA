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
 * Example 1:
 *   Input:  board = [["A","B","C","E"],["S","F","C","S"],["A","D","E","E"]], word = "ABCCED"
 *   Output: true
 *   Why:    A → B → C → C → E → D through neighbouring cells.
 *
 * Example 2:
 *   Input:  board = [["A","B","C","E"],["S","F","C","S"],["A","D","E","E"]], word = "ABCB"
 *   Output: false
 *   Why:    The second B would have to be the same cell as the first.
 *
 * Constraints:
 *   - 1 <= m, n <= 6
 *   - 1 <= word.length <= 15
 *   - board and word are English letters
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
        check(() -> s.exist(grid("A"), "A"), true, "1 x 1, match");
        check(() -> s.exist(grid("A"), "B"), false, "1 x 1, no match");
        check(() -> s.exist(grid("A"), "AA"), false, "word longer than the board");
        check(() -> s.exist(grid("AB", "CD"), "ABDC"), true, "around a 2 x 2 square");
        check(() -> s.exist(grid("AB", "CD"), "AD"), false, "diagonal does not count");
        check(() -> s.exist(grid("ab", "cd"), "AB"), false, "case matters");
        check(() -> s.exist(grid("aaa", "aab", "aaa"), "aaaaaaab"), true, "many dead ends before the b");
        check(() -> s.exist(grid("CAA", "AAA", "BCD"), "AAB"), true, "CAA/AAA/BCD, AAB");
        check(() -> s.exist(grid("ABCE", "SFES", "ADEE"), "ABCESEEEFS"), true, "long winding word");
        check(() -> s.exist(grid("AAAAAA", "AAAAAA", "AAAAAA", "AAAAAA", "AAAAAA", "AAAAAA"), "AAAAAAAAAAAAAAB"),
                false, "6 x 6 of A, word ends in B (prune early or it is slow)");
        summary();
    }
}
