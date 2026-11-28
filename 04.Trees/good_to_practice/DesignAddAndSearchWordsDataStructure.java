package good_to_practice;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Extra 3 · Design Add and Search Words Data Structure · Medium
 * https://leetcode.com/problems/design-add-and-search-words-data-structure/
 *
 * addWord(word) stores a word; search(word) returns true if any stored word matches, where '.'
 * matches any letter.
 *
 * Hint (only after 25 min stuck): Trie; on '.' try every child (DFS).
 */
public class DesignAddAndSearchWordsDataStructure {

    public DesignAddAndSearchWordsDataStructure() {
        // TODO
    }

    public void addWord(String word) {
        // TODO
    }

    public boolean search(String word) {
        // TODO
        return false;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var dict = new DesignAddAndSearchWordsDataStructure();
        dict.addWord("bad");
        dict.addWord("dad");
        dict.addWord("mad");
        check(() -> dict.search("pad"), false, "pad");
        check(() -> dict.search("bad"), true, "bad");
        check(() -> dict.search(".ad"), true, ".ad");
        check(() -> dict.search("b.."), true, "b..");
        summary();
    }
}
