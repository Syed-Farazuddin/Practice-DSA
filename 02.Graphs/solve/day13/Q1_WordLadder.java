package solve.day13;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 13 · Q1 · Word Ladder · Hard
 * https://leetcode.com/problems/word-ladder/
 *
 * Transform beginWord into endWord changing one letter at a time; every intermediate word must be
 * in wordList. Return the number of words in the shortest sequence, or 0.
 *
 * Hint (only after 25 min stuck): BFS where neighbours are the words one letter away. Try all 26
 * letters at each position.
 */
public class Q1_WordLadder {

    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
        // TODO
        return 0;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q1_WordLadder();
        check(() -> s.ladderLength("hit", "cog", list("hot", "dot", "dog", "lot", "log", "cog")), 5, "hit → cog");
        check(() -> s.ladderLength("hit", "cog", list("hot", "dot", "dog", "lot", "log")), 0, "cog is not in the list");
        summary();
    }
}
