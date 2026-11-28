package solve.day10;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 10 · Q5 · Alien Dictionary · Hard
 * https://www.geeksforgeeks.org/problems/alien-dictionary/1
 *
 * words are sorted in an alien language's alphabet. Return the order of the letters that appear in
 * words, or "" if the order is impossible. (Both tests here have exactly one valid answer.)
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
        summary();
    }
}
