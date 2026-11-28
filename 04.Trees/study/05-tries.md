# Tries (Prefix Trees)

A **Trie** stores strings character by character. Each node represents a prefix; its children are the possible next
characters. Words that share a prefix share the path.

```
insert: "app", "apple", "bat"

        (root)
        /    \
       a      b
       |      |
       p      a
       |      |
       p*     t*
       |
       l
       |
       e*          * = isEnd (a word ends here)
```

| Operation | Time |
|---|---|
| insert(word) | O(L) |
| search(word) | O(L) |
| startsWith(prefix) | O(L) |
| Space | O(total characters × alphabet size) worst case |

`L` = length of the word. It doesn't depend on how many words are stored: that's the advantage over a `HashSet` when
you need **prefix** queries.

## Implementation

```java
class Trie {
    private static class Node {
        Node[] next = new Node[26];
        boolean isEnd;
    }

    private final Node root = new Node();

    public void insert(String word) {
        Node cur = root;
        for (char c : word.toCharArray()) {
            int i = c - 'a';
            if (cur.next[i] == null) cur.next[i] = new Node();
            cur = cur.next[i];
        }
        cur.isEnd = true;
    }

    public boolean search(String word) {
        Node n = walk(word);
        return n != null && n.isEnd;
    }

    public boolean startsWith(String prefix) {
        return walk(prefix) != null;
    }

    private Node walk(String s) {
        Node cur = root;
        for (char c : s.toCharArray()) {
            cur = cur.next[c - 'a'];
            if (cur == null) return null;
        }
        return cur;
    }
}
```

For a bigger or unknown alphabet use `Map<Character, Node> next = new HashMap<>()`.

## Wildcard search ('.' matches any letter)

On a `.`, try every non-null child recursively:

```java
boolean search(Node node, String word, int i) {
    if (node == null) return false;
    if (i == word.length()) return node.isEnd;
    char c = word.charAt(i);
    if (c == '.') {
        for (Node child : node.next)
            if (search(child, word, i + 1)) return true;
        return false;
    }
    return search(node.next[c - 'a'], word, i + 1);
}
```

## Where tries appear

| Problem | How the Trie helps |
|---|---|
| Implement Trie / Add and Search Words | Directly |
| Word Search II | Search all words on the board in one DFS: stop as soon as the prefix isn't in the Trie |
| Autocomplete / search suggestions | Walk to the prefix node, then DFS for words below it |
| Longest common prefix | Walk while the node has exactly one child and isn't a word end |
| Replace words with their shortest root | Walk each word until the first `isEnd` |
| Maximum XOR of two numbers | **Binary trie**: insert numbers bit by bit (31 → 0); for each number, greedily walk the opposite bit |
