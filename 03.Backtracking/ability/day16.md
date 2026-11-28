# Day 16 · Ability · Constraint search & pruning

## Approach map

| Q | Problem | Approach | vs previous |
|---|---|---|---|
| Q1 | Matchsticks to Square | B-9 · bucket filling + pruning | start |
| Q2 | N-Queens | B-8 · one choice per row, O(1) safety checks | 🔀 place items under constraints |
| Q3 | Sudoku Solver | B-8 · boolean-returning search | ➕ stop on the first solution |
| Q4 | Word Search II | B-10 · Trie + grid backtracking | 🔀 needs a Trie (04.Trees Day 20) |

Hard problems pass on **pruning**. If your solution is right but times out, the gap is pruning, not the approach.

---

## Solved Day 15 but stuck on Q1

- **What's new:** each item goes into one of `k` buckets, and you need pruning to be fast enough.
- **Learn:** [`study/03-constraint-search-and-pruning.md`](../study/03-constraint-search-and-pruning.md) · "Bucket filling: Matchsticks / K Equal Sum Subsets" + "Pruning: what makes hard problems pass".
- **Bridge drill:** list 3 pruning rules and why each is safe: sort descending, skip overfull buckets, skip buckets with equal fill.
- **Retry with:** "Stick `i` into some bucket with room; recurse on `i + 1`."

## Solved Q1 → unlock Q2 🔀

- **What's new:** structure the search so constraints are checked in `O(1)`: one queen per row, sets for columns and both diagonals.
- **Learn:** same file · "N-Queens".
- **Bridge drill:** on a 4×4 grid write `r - c` and `r + c` in each cell. Same number = same diagonal.
- **Retry with:** "Row by row; a column is safe if its column and both diagonals are free."

## Solved Q2 → unlock Q3

- **What's new:** the recursion returns **boolean** and stops at the first solution (don't undo after success). Three constraint sets again (row, column, box).
- **Learn:** same file · "Sudoku Solver".
- **Bridge drill:** write `boxId(r, c)` and check it on `(4, 7)` → 5.
- **Retry with:** "First empty cell, try 1-9, recurse; `true` bubbles straight up."

## Solved Q3 → unlock Q4 🔀

- **What's new:** a **Trie** guides the DFS so many words are searched in one pass.
- **Learn:** [`04.Trees/study/05-tries.md`](../../04.Trees/study/05-tries.md) (whole file) and `study/03-constraint-search-and-pruning.md` · "Word Search II: Trie + backtracking". Solving [`04.Trees/solve/day20/Q1_ImplementTrie.java`](../../04.Trees/solve/day20/Q1_ImplementTrie.java) first is the best bridge.
- **Bridge drill:** build a Trie for `["oath", "oat"]` on paper. Mark where `word` is stored.
- **Retry with:** "Day 15 Word Search, but follow Trie children instead of one word."
