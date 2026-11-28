# Approaches · Backtracking

Every backtracking approach in the program. All of them are the same template (choose → recurse → un-choose);
what changes is the loop start, the skip rule and the pruning. Deep explanations: [`03.Backtracking/study/`](../03.Backtracking/study/).

```java
void dfs(int start, List<Integer> cur) {
    if (done(cur)) { res.add(new ArrayList<>(cur)); return; }   // copy!
    for (int i = start; i < n; i++) {
        if (skip(i)) continue;
        cur.add(nums[i]);
        dfs(NEXT, cur);          // i+1: no reuse · i: reuse · 0 + used[]: permutations
        cur.remove(cur.size() - 1);
    }
}
```

---

## B-1 · Subsets (take / skip)

**Spot it:** "all subsets", "power set", "all combinations of any size".

**Idea:** binary choice per element, or the loop form adding `cur` at every node.

**Used in:** [Subsets](../03.Backtracking/solve/day14/Q1_Subsets.java) · [Subsets II](../03.Backtracking/solve/day14/Q2_SubsetsII.java)
**Study:** `03.Backtracking/study/02-subsets-permutations-combinations.md` · "Subsets"

---

## B-2 · Skip duplicates at the same level

**Spot it:** the input has duplicates and the output must not.

**Idea:** sort; combinations: `if (i > start && a[i] == a[i-1]) continue;` permutations: `if (i > 0 && a[i] == a[i-1] && !used[i-1]) continue;`

**Used in:** [Subsets II](../03.Backtracking/solve/day14/Q2_SubsetsII.java) · [Combination Sum II](../03.Backtracking/solve/day14/Q5_CombinationSumII.java) · [Permutations II](../03.Backtracking/solve/day15/Q3_PermutationsII.java)
**Study:** `03.Backtracking/study/02-subsets-permutations-combinations.md`

---

## B-3 · Permutations

**Spot it:** "all orderings", "all arrangements".

**Idea:** loop over **all** indices each level with a `used[]` array (or swap into place).

**Used in:** [Permutations](../03.Backtracking/solve/day14/Q3_Permutations.java) · [Permutations II](../03.Backtracking/solve/day15/Q3_PermutationsII.java)
**Study:** `03.Backtracking/study/02-subsets-permutations-combinations.md` · "Permutations"

---

## B-4 · Combinations with a target

**Spot it:** "all combinations that sum to target", optionally with reuse or a fixed size `k`.

**Idea:** forward-only loop with a running remainder. Reuse → recurse with `i`; no reuse → `i + 1`. Sort + `break` when too big.

**Used in:** [Combination Sum](../03.Backtracking/solve/day14/Q4_CombinationSum.java) · [Combination Sum II](../03.Backtracking/solve/day14/Q5_CombinationSumII.java) · [Combination Sum III](../03.Backtracking/good_to_practice/CombinationSumIII.java)
**Study:** `03.Backtracking/study/02-subsets-permutations-combinations.md` · "Combinations"

---

## B-5 · Build a string position by position (with constraints)

**Spot it:** "generate all valid strings": phone letters, balanced parentheses.

**Idea:** one recursion level per output position; only branch into choices that keep the prefix valid.

**Used in:** [Letter Combinations](../03.Backtracking/solve/day15/Q1_LetterCombinationsOfAPhoneNumber.java) · [Generate Parentheses](../03.Backtracking/solve/day15/Q2_GenerateParentheses.java)
**Study:** `03.Backtracking/study/02-subsets-permutations-combinations.md` · "Strings are the same thing"

---

## B-6 · Partition a string

**Spot it:** "all ways to split s into pieces that are X" (palindromes, IP parts, words).

**Idea:** choose where the first piece ends; recurse on the rest. (Counting/min version → DP-8.)

**Used in:** [Palindrome Partitioning](../03.Backtracking/solve/day15/Q4_PalindromePartitioning.java) · [Restore IP Addresses](../03.Backtracking/good_to_practice/RestoreIPAddresses.java)
**Study:** `03.Backtracking/study/01-backtracking-template.md` · "Backtracking vs DP"

---

## B-7 · Grid backtracking (mark & restore)

**Spot it:** find a path of letters/cells on a board where a cell can't be reused.

```java
boolean dfs(char[][] b, int r, int c, int k) {
    if (k == word.length()) return true;
    if (out of bounds || b[r][c] != word.charAt(k)) return false;
    char t = b[r][c]; b[r][c] = '#';
    boolean ok = dfs(b,r+1,c,k+1) || dfs(b,r-1,c,k+1) || dfs(b,r,c+1,k+1) || dfs(b,r,c-1,k+1);
    b[r][c] = t; return ok;
}
```

**Used in:** [Word Search](../03.Backtracking/solve/day15/Q5_WordSearch.java) · [Word Search II](../03.Backtracking/solve/day16/Q4_WordSearchII.java)
**Study:** `03.Backtracking/study/03-constraint-search-and-pruning.md` · "Mark & restore on grids"

---

## B-8 · Constraint placement (N-Queens, Sudoku)

**Spot it:** place items on a board so no two conflict.

**Idea:** one decision per row/cell; keep `O(1)` lookup sets (columns, `r-c` diagonals, `r+c` anti-diagonals, boxes). Return boolean to stop at the first solution.

**Used in:** [N-Queens](../03.Backtracking/solve/day16/Q2_NQueens.java) · [Sudoku Solver](../03.Backtracking/solve/day16/Q3_SudokuSolver.java) · [N-Queens II](../03.Backtracking/good_to_practice/NQueensII.java)
**Study:** `03.Backtracking/study/03-constraint-search-and-pruning.md` · "N-Queens", "Sudoku Solver"

---

## B-9 · Bucket filling + pruning

**Spot it:** split items into `k` groups with equal sums (matchsticks, k-partition); remove the minimum number of characters.

**Idea:** each item goes into one bucket. Prune: sort descending, skip overfull buckets, skip buckets with the same fill, precompute exact removal counts.

**Used in:** [Matchsticks to Square](../03.Backtracking/solve/day16/Q1_MatchsticksToSquare.java) · [Remove Invalid Parentheses](../03.Backtracking/good_to_practice/RemoveInvalidParentheses.java) (see also DP-11 Partition to K Equal Sum Subsets)
**Study:** `03.Backtracking/study/03-constraint-search-and-pruning.md` · "Bucket filling", "Pruning"

---

## B-10 · Trie + backtracking

**Spot it:** search many words on a board at once.

**Idea:** a Trie of the words; DFS the board while walking the Trie; stop when there's no child.

**Used in:** [Word Search II](../03.Backtracking/solve/day16/Q4_WordSearchII.java)
**Study:** `03.Backtracking/study/03-constraint-search-and-pruning.md` · "Word Search II: Trie + backtracking"

---

## B-11 · Expression building

**Spot it:** insert operators between digits to hit a target.

**Idea:** carry `value` and the last operand so `*` can undo it: `value - last + last * cur`.

**Used in:** [Expression Add Operators](../03.Backtracking/good_to_practice/ExpressionAddOperators.java)
**Study:** `03.Backtracking/study/03-constraint-search-and-pruning.md` · "Expression problems"

---

## B-12 · Backtracking + memo

**Spot it:** "return all results", but subproblems repeat (the same suffix is reached many ways).

**Idea:** memoize `start index → list of results`.

**Used in:** [Word Break II](../03.Backtracking/good_to_practice/WordBreakII.java)
**Study:** `03.Backtracking/study/01-backtracking-template.md` · "Backtracking vs DP"
