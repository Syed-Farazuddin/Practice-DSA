package good_to_practice;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Extra 7 · Word Ladder II · Hard
 * https://leetcode.com/problems/word-ladder-ii/
 *
 * Return all shortest transformation sequences from beginWord to endWord (see Word Ladder).
 *
 * Hint (only after 25 min stuck): BFS level by level recording parents (or distances), then
 * backtrack from endWord to build the paths.
 */
public class WordLadderII {

    public List<List<String>> findLadders(String beginWord, String endWord, List<String> wordList) {
        // TODO
        return new ArrayList<>();
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new WordLadderII();
        checkUnordered(() -> s.findLadders("hit", "cog", list("hot", "dot", "dog", "lot", "log", "cog")),
                strLists(new String[][] {{"hit", "hot", "dot", "dog", "cog"}, {"hit", "hot", "lot", "log", "cog"}}), "two ladders");
        checkUnordered(() -> s.findLadders("hit", "cog", list("hot", "dot", "dog", "lot", "log")), list(), "no ladder");
        summary();
    }
}
