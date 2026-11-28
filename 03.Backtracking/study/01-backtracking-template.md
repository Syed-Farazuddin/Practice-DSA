# Backtracking: The Template

**Backtracking** builds a solution one choice at a time, and **undoes** the last choice when it leads nowhere,
to try the next option. It's a DFS over a **decision tree**: each level is a decision, each branch is an option,
each leaf is a complete candidate.

## The template (memorise this)

```java
void backtrack(State state, List<Answer> results) {
    if (isComplete(state)) {               // 1. GOAL: record a copy of the current solution
        results.add(copyOf(state));
        return;
    }
    for (Choice c : choices(state)) {      // 2. CHOICES at this level
        if (!isValid(state, c)) continue;  // 3. PRUNE invalid choices early
        make(state, c);                    // 4. CHOOSE
        backtrack(state, results);         // 5. EXPLORE
        undo(state, c);                    // 6. UN-CHOOSE (backtrack)
    }
}
```

**Choose → explore → un-choose.** If you forget step 6, choices leak into the sibling branches.

### The classic bug: adding the list itself, not a copy

```java
results.add(current);                    // WRONG: the same list object keeps changing
results.add(new ArrayList<>(current));   // RIGHT: a snapshot
```

## Complexity

Backtracking is exponential: it's about **how many nodes the decision tree has**.

| Problem | Leaves | Time |
|---|---|---|
| Subsets | 2ⁿ | O(n · 2ⁿ) (copying each subset costs n) |
| Permutations | n! | O(n · n!) |
| Combinations C(n, k) | C(n, k) | O(k · C(n, k)) |
| N-Queens | < n! | O(n!) |
| Sudoku | 9^(empty cells) worst case | pruning makes it fast in practice |
| Word Search | per start cell: 4 · 3^(L-1) | O(m · n · 3^L) |

The constraints tell you it's backtracking: `n ≤ 10..20`, or "return **all** ...".

## Backtracking vs DP

| | Backtracking | DP |
|---|---|---|
| Asks for | **all** solutions / any valid configuration | **count**, **min/max**, or **is it possible** |
| Subproblems | don't repeat (or the path matters) | repeat → cache them |
| Example | List all subsets summing to 8 | Count subsets summing to 8 |

If the question changes from "list them all" to "how many", try memoizing the backtracking: often it turns into DP.

## Pruning: what makes hard problems pass

1. **Check validity before recursing** (N-Queens: is this column or diagonal already attacked?).
2. **Sort first**, then `break` once a candidate is too big (Combination Sum: if `candidates[i] > remaining`, every later one is too).
3. **Skip duplicates** at the same level (Subsets II, Combination Sum II, Permutations II).
4. **Order big choices first** (Matchsticks to Square: try the longest sticks first so failures happen early).
5. **Symmetry**: if two buckets have the same fill, trying the second one is pointless.
6. **Early exit**: return `true` as soon as one solution is found when only one is needed (Sudoku).

## Mark & restore on grids

```java
boolean dfs(char[][] board, int r, int c, String word, int i) {
    if (i == word.length()) return true;
    if (r < 0 || c < 0 || r >= board.length || c >= board[0].length || board[r][c] != word.charAt(i)) return false;
    char saved = board[r][c];
    board[r][c] = '#';                                  // choose: mark used
    boolean found = dfs(board, r + 1, c, word, i + 1) || dfs(board, r - 1, c, word, i + 1)
                 || dfs(board, r, c + 1, word, i + 1) || dfs(board, r, c - 1, word, i + 1);
    board[r][c] = saved;                                // un-choose: restore
    return found;
}
```
