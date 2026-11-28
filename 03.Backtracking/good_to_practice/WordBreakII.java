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
 * Example 1:
 *   Input:  s = "catsanddog", wordDict = ["cat","cats","and","sand","dog"]
 *   Output: ["cat sand dog","cats and dog"]
 *   Why:    "cats and dog" and "cat sand dog".
 *
 * Constraints:
 *   - 1 <= s.length <= 20
 *   - 1 <= wordDict.length <= 1000
 *   - 1 <= wordDict[i].length <= 10
 *   - words are distinct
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
                list("cat sand dog", "cats and dog"), "catsanddog");
        checkUnordered(() -> s.wordBreak("pineapplepenapple", list("apple", "pen", "applepen", "pine", "pineapple")),
                list("pine apple pen apple", "pine applepen apple", "pineapple pen apple"), "pineapplepenapple");
        checkUnordered(() -> s.wordBreak("catsandog", list("cats", "dog", "sand", "and", "cat")), list(), "no split");
        checkUnordered(() -> s.wordBreak("a", list("a")), list("a"), "single word");
        checkUnordered(() -> s.wordBreak("a", list("b")), list(), "no match");
        checkUnordered(() -> s.wordBreak("aaa", list("a", "aa")), list("a a a", "a aa", "aa a"), "aaa with a and aa");
        checkUnordered(() -> s.wordBreak("aaaa", list("a", "aa", "aaa", "aaaa")),
                list("a a a a", "a a aa", "a aa a", "a aaa", "aa a a", "aa aa", "aaa a", "aaaa"), "aaaa → 8 sentences");
        checkUnordered(() -> s.wordBreak("abcd", list("a", "abc", "b", "cd")), list("a b cd"), "abcd");
        checkUnordered(() -> s.wordBreak("leetcode", list("leet", "code", "lee", "tcode")),
                list("lee tcode", "leet code"), "two splits of leetcode");
        checkUnordered(() -> s.wordBreak("aaaaaaaaaaaaaaaaaaab", list("a", "aa", "aaa", "aaaa", "aaaaa")),
                list(), "'a...ab': no sentence, but tons of partial splits (memo helps)");
        summary();
    }
}
