# Constraint Search: N-Queens, Sudoku, Word Search II, Buckets

These are backtracking problems with **rules** a partial solution must satisfy. The skill is checking those rules in O(1).

## N-Queens

Place one queen per **row**, so rows never clash. For each row, try every column, and check three things in O(1):

| Conflict | Index | Range |
|---|---|---|
| Same column | `col` | `0..n-1` |
| Same "\\" diagonal | `row - col` (constant along it) | shift by `n - 1` → `0..2n-2` |
| Same "/" anti-diagonal | `row + col` (constant along it) | `0..2n-2` |

```java
void place(int row, int n, boolean[] cols, boolean[] diag, boolean[] anti, char[][] board, List<List<String>> out) {
    if (row == n) { out.add(toStrings(board)); return; }
    for (int c = 0; c < n; c++) {
        int d = row - c + n - 1, a = row + c;
        if (cols[c] || diag[d] || anti[a]) continue;
        cols[c] = diag[d] = anti[a] = true;
        board[row][c] = 'Q';
        place(row + 1, n, cols, diag, anti, board, out);
        board[row][c] = '.';
        cols[c] = diag[d] = anti[a] = false;
    }
}
```

**N-Queens II** (count only) uses the same code. Even faster with bitmasks for the three sets.

## Sudoku Solver

```java
boolean solve(char[][] b) {
    for (int r = 0; r < 9; r++)
        for (int c = 0; c < 9; c++) {
            if (b[r][c] != '.') continue;
            for (char d = '1'; d <= '9'; d++) {
                if (!canPlace(b, r, c, d)) continue;
                b[r][c] = d;
                if (solve(b)) return true;      // stop at the first solution
                b[r][c] = '.';
            }
            return false;                       // no digit fits this cell → backtrack
        }
    return true;                                // no empty cell left
}
```

Box index for `(r, c)`: `(r / 3) * 3 + c / 3`. Faster version: keep `boolean[9][10]` arrays for rows, columns and
boxes so `canPlace` is O(1) instead of scanning 27 cells.

## Word Search II: Trie + backtracking

Searching each word separately is too slow. Put all words in a **Trie**, then DFS the board **once** from each cell,
walking down the Trie as you go. A dead Trie branch stops the DFS immediately.

```java
void dfs(char[][] b, int r, int c, TrieNode node, List<String> out) {
    if (r < 0 || c < 0 || r >= b.length || c >= b[0].length) return;
    char ch = b[r][c];
    if (ch == '#' || node.next[ch - 'a'] == null) return;
    node = node.next[ch - 'a'];
    if (node.word != null) { out.add(node.word); node.word = null; }   // found; null it to avoid duplicates
    b[r][c] = '#';
    dfs(b, r + 1, c, node, out); dfs(b, r - 1, c, node, out);
    dfs(b, r, c + 1, node, out); dfs(b, r, c - 1, node, out);
    b[r][c] = ch;
}
```

Store the full word at its last Trie node (`node.word`) so you don't need a StringBuilder.

## Bucket filling: Matchsticks / K Equal Sum Subsets

Fill `k` buckets of size `total / k`:

```java
boolean fill(int[] sticks, int i, int[] sides, int target) {
    if (i == sticks.length) return true;                  // all used, every side == target
    for (int s = 0; s < sides.length; s++) {
        if (sides[s] + sticks[i] > target) continue;
        if (s > 0 && sides[s] == sides[s - 1]) continue;  // symmetric bucket: same result as before
        sides[s] += sticks[i];
        if (fill(sticks, i + 1, sides, target)) return true;
        sides[s] -= sticks[i];
    }
    return false;
}
```

Sort `sticks` **descending** first, and check `total % k == 0` and `max <= target` before starting.
Bitmask DP is the alternative when `n ≤ 16`.

## Expression problems

**Expression Add Operators:** carry `value` (the result so far) and `last` (the last operand) so `*` can undo the
previous addition: `value - last + last * cur`, with the new `last = last * cur`. Skip numbers with a leading zero.
Use `long`.

**Remove Invalid Parentheses:** first count how many `(` and `)` must be removed, then backtrack removing exactly that
many, skipping consecutive equal characters to avoid duplicate results.
