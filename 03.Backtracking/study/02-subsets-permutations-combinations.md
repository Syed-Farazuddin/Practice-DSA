# Subsets, Permutations, Combinations

Three families cover most backtracking questions. Learn how they differ:

| Family | Order matters? | Each element used | Loop starts at | Typical size |
|---|---|---|---|---|
| **Subsets** | no | at most once | `start` | 2ⁿ |
| **Combinations** (size k / sum target) | no | once (or reuse) | `start` (or `i` if reuse) | C(n, k) |
| **Permutations** | **yes** | exactly once | `0`, skipping used | n! |

## Subsets

Style A: "take or skip" at every index (binary decision tree):

```java
void subsets(int[] nums, int i, List<Integer> cur, List<List<Integer>> out) {
    if (i == nums.length) { out.add(new ArrayList<>(cur)); return; }
    cur.add(nums[i]);                    // take
    subsets(nums, i + 1, cur, out);
    cur.remove(cur.size() - 1);          // undo
    subsets(nums, i + 1, cur, out);      // skip
}
```

Style B: a loop from `start` (every node of the tree is an answer). **This style handles duplicates easily**:

```java
void subsets(int[] nums, int start, List<Integer> cur, List<List<Integer>> out) {
    out.add(new ArrayList<>(cur));       // every path is a subset
    for (int i = start; i < nums.length; i++) {
        cur.add(nums[i]);
        subsets(nums, i + 1, cur, out);  // i + 1: each element at most once
        cur.remove(cur.size() - 1);
    }
}
```

### With duplicates (Subsets II)

Sort, then skip a value if it's equal to the previous one **at the same level**:

```java
Arrays.sort(nums);
// inside the loop:
if (i > start && nums[i] == nums[i - 1]) continue;
```

`i > start` (not `i > 0`): the first copy at each level is allowed; only its repeats at that same level are skipped.

## Combinations

**Combination Sum** (reuse allowed): recurse with `i` (stay).
**Combination Sum II** (each once, input has duplicates): recurse with `i + 1` and skip duplicates like Subsets II.

```java
void combine(int[] cand, int start, int remaining, List<Integer> cur, List<List<Integer>> out) {
    if (remaining == 0) { out.add(new ArrayList<>(cur)); return; }
    for (int i = start; i < cand.length; i++) {
        if (cand[i] > remaining) break;                 // sorted → prune everything after
        // Combination Sum II only: if (i > start && cand[i] == cand[i - 1]) continue;
        cur.add(cand[i]);
        combine(cand, i, remaining - cand[i], cur, out);   // i: reuse.  i + 1: no reuse
        cur.remove(cur.size() - 1);
    }
}
```

**Combinations C(n, k):** same loop over `1..n`, stop when `cur.size() == k`.
Pruning: stop the loop when not enough numbers are left: `i <= n - (k - cur.size()) + 1`.

## Permutations

Every position can take any **unused** element, so the loop starts at 0 and uses a `used[]` array:

```java
void permute(int[] nums, boolean[] used, List<Integer> cur, List<List<Integer>> out) {
    if (cur.size() == nums.length) { out.add(new ArrayList<>(cur)); return; }
    for (int i = 0; i < nums.length; i++) {
        if (used[i]) continue;
        used[i] = true;
        cur.add(nums[i]);
        permute(nums, used, cur, out);
        cur.remove(cur.size() - 1);
        used[i] = false;
    }
}
```

Alternative: swap `nums[start]` with each `nums[i]` (i ≥ start), recurse on `start + 1`, swap back. No extra list needed.

### With duplicates (Permutations II)

Sort, and skip `nums[i]` if it equals `nums[i-1]` **and `nums[i-1]` is not used** in the current branch:

```java
if (i > 0 && nums[i] == nums[i - 1] && !used[i - 1]) continue;
```

This forces equal values to be placed in their original order, so each distinct permutation is built once.

## Strings are the same thing

| Problem | Family |
|---|---|
| Letter Combinations of a Phone Number | One level per digit, one branch per letter (like permutations with fixed slots) |
| Generate Parentheses | Two choices per step, with validity rules: `open < n` to add `(`, `close < open` to add `)` |
| Palindrome Partitioning | Choose the end of the first piece (combinations of cut points), only if it's a palindrome |
| Restore IP Addresses | 4 levels, each takes 1-3 digits |
| Word Break II | Choose the next dictionary word that matches; memoize by start index |
