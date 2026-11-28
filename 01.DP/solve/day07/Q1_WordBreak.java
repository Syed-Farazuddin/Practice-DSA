package solve.day07;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 7 · Q1 · Word Break · Medium
 * https://leetcode.com/problems/word-break/
 *
 * Can s be split into a sequence of dictionary words? Words may be reused.
 *
 * Hint (only after 25 min stuck): f(i) = true if some word matches at i and f(i + word.length) is
 * true.
 */
public class Q1_WordBreak {

    public boolean wordBreak(String s, List<String> wordDict) {
        // TODO
        return false;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q1_WordBreak();
        check(() -> s.wordBreak("leetcode", list("leet", "code")), true, "leet code");
        check(() -> s.wordBreak("applepenapple", list("apple", "pen")), true, "apple pen apple");
        check(() -> s.wordBreak("catsandog", list("cats", "dog", "sand", "and", "cat")), false, "catsandog");
        summary();
    }
}
