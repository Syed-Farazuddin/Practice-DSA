package solve.day20;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 20 · Q1 · Implement Trie (Prefix Tree) · Medium
 * https://leetcode.com/problems/implement-trie-prefix-tree/
 *
 * Implement insert(word), search(word) and startsWith(prefix).
 *
 * Hint (only after 25 min stuck): Each node: children[26] + an isEnd flag.
 */
public class Q1_ImplementTrie {

    public Q1_ImplementTrie() {
        // TODO
    }

    public void insert(String word) {
        // TODO
    }

    public boolean search(String word) {
        // TODO
        return false;
    }

    public boolean startsWith(String prefix) {
        // TODO
        return false;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var trie = new Q1_ImplementTrie();
        trie.insert("apple");
        check(() -> trie.search("apple"), true, "search apple");
        check(() -> trie.search("app"), false, "search app before inserting it");
        check(() -> trie.startsWith("app"), true, "startsWith app");
        trie.insert("app");
        check(() -> trie.search("app"), true, "search app after inserting it");
        summary();
    }
}
