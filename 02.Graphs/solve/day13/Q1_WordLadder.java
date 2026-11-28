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
 * Example 1:
 *   Input:  beginWord = "hit", endWord = "cog", wordList = ["hot","dot","dog","lot","log","cog"]
 *   Output: 5
 *   Why:    hit → hot → dot → dog → cog is 5 words.
 *
 * Example 2:
 *   Input:  beginWord = "hit", endWord = "cog", wordList = ["hot","dot","dog","lot","log"]
 *   Output: 0
 *   Why:    endWord must be in wordList.
 *
 * Constraints:
 *   - 1 <= beginWord.length <= 10
 *   - endWord.length == beginWord.length
 *   - 1 <= wordList.length <= 5000
 *   - beginWord != endWord, all words distinct, lowercase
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
        check(() -> s.ladderLength("a", "c", list("a", "b", "c")), 2, "one-letter words: a → c");
        check(() -> s.ladderLength("hot", "dog", list("hot", "dog")), 0, "two letters differ, no bridge word → 0");
        check(() -> s.ladderLength("hot", "dot", list("dot")), 2, "one step → 2");
        check(() -> s.ladderLength("hit", "hot", list("hot", "hit")), 2, "beginWord can be in the list");
        check(() -> s.ladderLength("lost", "cost", list("most", "fist", "lost", "cost", "fish")), 2, "lost → cost");
        check(() -> s.ladderLength("leet", "code", list("lest", "leet", "lose", "code", "lode", "robe", "lost")),
                6, "leet → code");
        check(() -> s.ladderLength("red", "tax", list("ted", "tex", "red", "tax", "tad", "den", "rex", "pee")),
                4, "red → tax, several shortest routes");
        check(() -> s.ladderLength("qa", "sq", list("si", "go", "se", "cm", "so", "ph", "mt", "db", "mb", "sb", "kr", "ln", "tm", "le", "av", "sm", "ar", "ci", "ca", "br", "ti", "ba", "to", "ra", "fa", "yo", "ow", "sn", "ya", "cr", "po", "fe", "ho", "ma", "re", "or", "rn", "au", "ur", "rh", "sr", "tc", "lt", "lo", "as", "fr", "nb", "yb", "if", "pb", "ge", "th", "pm", "rb", "sh", "co", "ga", "li", "ha", "hz", "no", "bi", "di", "hi", "qa", "pi", "os", "uh", "wm", "an", "me", "mo", "na", "la", "st", "er", "sc", "ne", "mn", "mi", "am", "ex", "pt", "io", "be", "fm", "ta", "tb", "ni", "mr", "pa", "he", "lr", "sq", "ye")),
                5, "qa → sq, 95 two-letter words");
        summary();
    }
}
