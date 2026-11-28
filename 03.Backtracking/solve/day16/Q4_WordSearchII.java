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
 * Example 1:
 *   Input:  board = [["o","a","a","n"],["e","t","a","e"],["i","h","k","r"],["i","f","l","v"]], words = ["oath","pea","eat","rain"]
 *   Output: ["eat","oath"]
 *   Why:    "oath" and "eat" can be traced; "pea" and "rain" can not.
 *
 * Constraints:
 *   - 1 <= m, n <= 12
 *   - 1 <= words.length <= 3 * 10^4
 *   - 1 <= words[i].length <= 10
 *   - words are distinct, lowercase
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
        checkUnordered(() -> s.findWords(grid("a"), new String[] {"a"}), list("a"), "1 x 1, found");
        checkUnordered(() -> s.findWords(grid("a"), new String[] {"a", "aa"}), list("a"), "'aa' would reuse the only cell");
        checkUnordered(() -> s.findWords(grid("ab", "cd"), new String[] {"ab", "ac", "ad", "abdc", "acdb"}),
                list("ab", "abdc", "ac", "acdb"), "2 x 2: no diagonals");
        checkUnordered(() -> s.findWords(grid("aa"), new String[] {"aaa"}), list(), "not enough cells");
        checkUnordered(() -> s.findWords(grid("oaan", "etae", "ihkr", "iflv"), new String[] {"oath", "oat", "oa", "o", "eat", "eats", "ea"}),
                list("ea", "eat", "o", "oa", "oat", "oath"), "words that are prefixes of each other");
        checkUnordered(() -> s.findWords(grid("ab", "aa"), new String[] {"aba", "baa", "bab", "aaab", "aaa", "aaaa", "aaba"}),
                list("aaa", "aaab", "aaba", "aba", "baa"), "repeated letters");
        checkUnordered(() -> s.findWords(grid("abc", "aed", "afg"), new String[] {"abcdefg", "gfedcbaaa", "eaabcdgfa", "befa", "dgc", "ade"}),
                list("abcdefg", "befa", "eaabcdgfa", "gfedcbaaa"), "3 x 3");
        checkUnordered(() -> s.findWords(grid("aaaaaaaaaaaa", "aaaaaaaaaaaa", "aaaaaaaaaaaa", "aaaaaaaaaaaa", "aaaaaaaaaaaa", "aaaaaaaaaaaa", "aaaaaaaaaaaa", "aaaaaaaaaaaa", "aaaaaaaaaaaa", "aaaaaaaaaaaa", "aaaaaaaaaaaa", "aaaaaaaaaaaa"), new String[] {"ab", "aab", "aaab", "aaaab", "aaaaab", "aaaaaab", "aaaaaaab", "aaaaaaaab", "aaaaaaaaab", "aaaaaaaaaa"}),
                list("aaaaaaaaaa"), "12 x 12 of a: trie pruning matters");
        summary();
    }
}
