package solve.day16;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 16 · Q4 · Word Search II · Hard
 * https://leetcode.com/problems/word-search-ii/
 *
 * Return all words from the list that can be found on the board (Word Search rules).
 *
 * Hint (only after 25 min stuck): Put the words in a Trie, then DFS the board walking the Trie.
 * Remove found words to avoid duplicates.
 */
public class Q4_WordSearchII {

    public List<String> findWords(char[][] board, String[] words) {
        // TODO
        return new ArrayList<>();
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q4_WordSearchII();
        checkUnordered(() -> s.findWords(grid("oaan", "etae", "ihkr", "iflv"), new String[] {"oath", "pea", "eat", "rain"}),
                list("eat", "oath"), "4 x 4");
        checkUnordered(() -> s.findWords(grid("ab", "cd"), new String[] {"abcb"}), list(), "none");
        summary();
    }
}
