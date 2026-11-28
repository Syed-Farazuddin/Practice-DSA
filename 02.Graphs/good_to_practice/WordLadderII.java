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
 * Example 1:
 *   Input:  beginWord = "hit", endWord = "cog", wordList = ["hot","dot","dog","lot","log","cog"]
 *   Output: [["hit","hot","dot","dog","cog"],["hit","hot","lot","log","cog"]]
 *   Why:    Both ladders have 5 words; none is shorter.
 *
 * Example 2:
 *   Input:  beginWord = "hit", endWord = "cog", wordList = ["hot","dot","dog","lot","log"]
 *   Output: []
 *   Why:    endWord is not in the list.
 *
 * Constraints:
 *   - 1 <= beginWord.length <= 5
 *   - 1 <= wordList.length <= 500
 *   - all words have the same length and are distinct, lowercase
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
        checkUnordered(() -> s.findLadders("hit", "cog", list("hot", "dot", "dog", "lot", "log")),
                strLists(new String[][] {}), "no ladder");
        checkUnordered(() -> s.findLadders("a", "c", list("a", "b", "c")),
                strLists(new String[][] {{"a", "c"}}), "one-letter words: a → c directly");
        checkUnordered(() -> s.findLadders("hot", "dog", list("hot", "dog")), strLists(new String[][] {}), "no bridge word");
        checkUnordered(() -> s.findLadders("hot", "dot", list("dot")), strLists(new String[][] {{"hot", "dot"}}), "one step");
        checkUnordered(() -> s.findLadders("red", "tax", list("ted", "tex", "red", "tax", "tad", "den", "rex", "pee")),
                strLists(new String[][] {{"red", "ted", "tad", "tax"}, {"red", "rex", "tex", "tax"}, {"red", "ted", "tex", "tax"}}), "red → tax: three shortest ladders");
        checkUnordered(() -> s.findLadders("hot", "dog", list("hot", "dog", "cog", "pot", "dot")),
                strLists(new String[][] {{"hot", "dot", "dog"}}), "hot → dot → dog");
        checkUnordered(() -> s.findLadders("a", "b", list("b")),
                strLists(new String[][] {{"a", "b"}}), "single letter, one step");
        checkUnordered(() -> s.findLadders("lost", "miss", list("most", "mist", "miss", "lost", "fist", "fish")),
                strLists(new String[][] {{"lost", "most", "mist", "miss"}}), "lost → most → mist → miss");
        checkUnordered(() -> s.findLadders("aaaaa", "ggggg", list("aaaaa", "caaaa", "cbaaa", "daaaa", "dbaaa", "eaaaa", "ebaaa", "faaaa", "fbaaa", "gaaaa", "gbaaa", "haaaa", "hbaaa", "iaaaa", "ibaaa", "jaaaa", "jbaaa", "kaaaa", "kbaaa", "laaaa", "lbaaa", "maaaa", "mbaaa", "naaaa", "nbaaa", "oaaaa", "obaaa", "paaaa", "pbaaa", "bbaaa", "bbcaa", "bbcba", "bbcbb", "bbcbc", "bbcbd", "bbcbe", "bbcbf", "bbcbg", "bbcbh", "bbcbi", "bbcbj", "bbcbk", "bbcbl", "bbcbm", "bbcbn", "bbcbo", "bbcbp", "bbcbq", "bbcbr", "bbcbs", "bbcbt", "bbcbu", "bbcbv", "bbcbw", "bbcbx", "bbcby", "bbcbz", "ggggg")),
                strLists(new String[][] {}), "endWord unreachable in a big list");
        summary();
    }
}
