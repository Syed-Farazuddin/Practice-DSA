# Day 16 · Hints · Constraint search & pruning

Open one hint at a time. 10 more minutes after each.

---

## Q1 · Matchsticks to Square · [`Q1_MatchsticksToSquare.java`](../solve/day16/Q1_MatchsticksToSquare.java)

<details><summary>Hint 1 · Nudge</summary>

Each side has a fixed length. Think of 4 empty buckets. Each matchstick goes into exactly one. What's the recursion?
</details>

<details><summary>Hint 2 · Approach</summary>

For stick `i`, try putting it into each bucket that still has room; recurse on `i + 1`. **B-9 · bucket filling with pruning**.
</details>

<details><summary>Hint 3 · Almost there</summary>

`sum % 4 != 0` → false. Sort **descending** (big sticks fail fast). Skip a bucket if it has the same fill as a bucket you already tried for this stick (symmetric). Use `long` if needed.
</details>

---

## Q2 · N-Queens · [`Q2_NQueens.java`](../solve/day16/Q2_NQueens.java)

<details><summary>Hint 1 · Nudge</summary>

Two queens can't share a row, so exactly one queen per row. That turns the search into: for each row, which column?
</details>

<details><summary>Hint 2 · Approach</summary>

Recurse row by row, trying each safe column. "Safe" = column, diagonal and anti-diagonal unused. **B-8 · constraint placement**.
</details>

<details><summary>Hint 3 · Almost there</summary>

Diagonal id `r - c + n - 1`, anti-diagonal id `r + c`. Three `boolean[]` arrays; set before recursing, unset after. Build the board strings at the leaf.
</details>

---

## Q3 · Sudoku Solver · [`Q3_SudokuSolver.java`](../solve/day16/Q3_SudokuSolver.java)

<details><summary>Hint 1 · Nudge</summary>

Find any empty cell. You have at most 9 options. If none of them leads to a solution, what does that mean about an earlier choice?
</details>

<details><summary>Hint 2 · Approach</summary>

Recursive `solve()` returns boolean: try each valid digit, recurse, undo on failure. **B-8**.
</details>

<details><summary>Hint 3 · Almost there</summary>

Box index `(r / 3) * 3 + c / 3`. Track `rows[9][10]`, `cols[9][10]`, `boxes[9][10]` booleans for `O(1)` checks. Return `true` immediately on success so the board isn't undone.
</details>

---

## Q4 · Word Search II · [`Q4_WordSearchII.java`](../solve/day16/Q4_WordSearchII.java)

<details><summary>Hint 1 · Nudge</summary>

Running Word Search once per word repeats the same board walks. Many words share prefixes. Which data structure lets one DFS check all words at once?
</details>

<details><summary>Hint 2 · Approach</summary>

A **Trie** of all words. DFS the board while walking down the Trie; stop as soon as the Trie has no child for the letter. **B-10 · Trie + backtracking**.
</details>

<details><summary>Hint 3 · Almost there</summary>

Store the full word at its end node (`node.word`). When found: add it and set `node.word = null` (no duplicates). Mark & restore cells like Q5 of Day 15.
</details>
