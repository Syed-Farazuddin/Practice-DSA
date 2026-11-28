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
 * Example 1:
 *   Input:  s = "leetcode", wordDict = ["leet","code"]
 *   Output: true
 *   Why:    "leet" + "code".
 *
 * Example 2:
 *   Input:  s = "applepenapple", wordDict = ["apple","pen"]
 *   Output: true
 *   Why:    Words may be reused: "apple" + "pen" + "apple".
 *
 * Example 3:
 *   Input:  s = "catsandog", wordDict = ["cats","dog","sand","and","cat"]
 *   Output: false
 *   Why:    "cats"+"and" leaves "og"; "cat"+"sand" leaves "og".
 *
 * Constraints:
 *   - 1 <= s.length <= 300
 *   - 1 <= wordDict.length <= 1000
 *   - 1 <= wordDict[i].length <= 20
 *   - all words are distinct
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
        check(() -> s.wordBreak("a", list("a")), true, "single letter word");
        check(() -> s.wordBreak("a", list("b")), false, "single letter, no match");
        check(() -> s.wordBreak("aaaaaaa", list("aaaa", "aaa")), true, "aaa + aaaa");
        check(() -> s.wordBreak("cars", list("car", "ca", "rs")), true, "greedy 'car' fails, 'ca' + 'rs' works");
        check(() -> s.wordBreak("goalspecial", list("go", "goal", "goals", "special")), true, "goalspecial");
        check(() -> s.wordBreak("bb", list("a", "b", "bbb", "bbbb")), true, "bb");
        check(() -> s.wordBreak("abcd", list("a", "abc", "b", "cd")), true, "abcd");
        check(() -> s.wordBreak("aaab", list("a", "aa", "aaa")), false, "trailing letter never matches");
        check(() -> s.wordBreak("a".repeat(150) + "b", list("a", "aa", "aaa", "aaaa", "aaaaa", "aaaaaa", "aaaaaaa", "aaaaaaaa", "aaaaaaaaa", "aaaaaaaaaa")),
                false, "'aaa...ab': plain recursion explodes, memo needed");
        check(() -> s.wordBreak("ab".repeat(150), list("a", "b", "ab", "ba")), true, "300 letters");
        summary();
    }
}
