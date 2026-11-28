package solve.day10;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 10 · Q5 · Alien Dictionary · Hard
 * https://www.geeksforgeeks.org/problems/alien-dictionary/1
 *
 * words are sorted in an alien language's alphabet. Return the order of the letters that appear in
 * words, or "" if the order is impossible. (Every test here has exactly one valid answer.)
 *
 * Example 1:
 *   Input:  words = ["baa","abcd","abca","cab","cad"]
 *   Output: "bdac"
 *   Why:    baa < abcd gives b < a; abcd < abca gives d < a; abca < cab gives a < c; cab < cad
 *             gives b < d.
 *
 * Example 2:
 *   Input:  words = ["abc","ab"]
 *   Output: ""
 *   Why:    "ab" is a prefix of "abc", so it must come first.
 *
 * Constraints:
 *   - 1 <= words.length <= 500
 *   - 1 <= words[i].length <= 100
 *   - lowercase English letters only
 *
 * Hint (only after 25 min stuck): Compare each adjacent pair of words: the first differing letter
 * gives an edge. Then topological sort.
 */
public class Q5_AlienDictionary {

    public String alienOrder(String[] words) {
        // TODO
        return "";
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q5_AlienDictionary();
        check(() -> s.alienOrder(new String[] {"baa", "abcd", "abca", "cab", "cad"}), "bdac", "5 words");
        check(() -> s.alienOrder(new String[] {"caa", "aaa", "aab"}), "cab", "3 words");
        check(() -> s.alienOrder(new String[] {"abc", "ab"}), "", "longer word before its prefix is invalid");
        check(() -> s.alienOrder(new String[] {"z"}), "z", "one word, one letter");
        check(() -> s.alienOrder(new String[] {"z", "z"}), "z", "same word twice");
        check(() -> s.alienOrder(new String[] {"z", "x"}), "zx", "two letters");
        check(() -> s.alienOrder(new String[] {"z", "x", "z"}), "", "z < x and x < z: cycle");
        check(() -> s.alienOrder(new String[] {"wrt", "wrf", "er", "ett", "rftt"}), "wertf", "wrt / wrf / er / ett / rftt");
        check(() -> s.alienOrder(new String[] {"b", "a"}), "ba", "two one-letter words");
        check(() -> s.alienOrder(new String[] {"x", "xy", "y"}), "xy", "a prefix before the longer word is fine");
        check(() -> s.alienOrder(new String[] {"ab", "ac", "bc"}), "abc", "ab < ac gives b < c, ac < bc gives a < b");
        check(() -> s.alienOrder(new String[] {"a", "b", "c", "d", "e", "f"}), "abcdef", "six one-letter words");
        check(() -> s.alienOrder(new String[] {"f", "e", "d", "c", "b", "a"}), "fedcba", "reverse alphabet");
        check(() -> s.alienOrder(new String[] {"abc", "bca", "cab", "abc"}), "", "cycle a < b < c < a");
        summary();
    }
}
