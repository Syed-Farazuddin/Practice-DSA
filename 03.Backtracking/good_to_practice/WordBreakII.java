package good_to_practice;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Extra 4 · Word Break II · Hard
 * https://leetcode.com/problems/word-break-ii/
 *
 * Return every way to add spaces to s so that each word is in the dictionary.
 *
 * Hint (only after 25 min stuck): Backtracking + memo on the start index (map start → list of
 * sentences).
 */
public class WordBreakII {

    public List<String> wordBreak(String s, List<String> wordDict) {
        // TODO
        return new ArrayList<>();
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new WordBreakII();
        checkUnordered(() -> s.wordBreak("catsanddog", list("cat", "cats", "and", "sand", "dog")),
                list("cats and dog", "cat sand dog"), "catsanddog");
        checkUnordered(() -> s.wordBreak("pineapplepenapple", list("apple", "pen", "applepen", "pine", "pineapple")),
                list("pine apple pen apple", "pineapple pen apple", "pine applepen apple"), "pineapplepenapple");
        checkUnordered(() -> s.wordBreak("catsandog", list("cats", "dog", "sand", "and", "cat")), list(), "no split");
        summary();
    }
}
