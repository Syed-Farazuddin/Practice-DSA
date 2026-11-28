# Day 14 · Hints · Subsets, permutations, combinations

Open one hint at a time. 10 more minutes after each.

---

## Q1 · Subsets · [`Q1_Subsets.java`](../solve/day14/Q1_Subsets.java)

<details><summary>Hint 1 · Nudge</summary>

For each element, a subset either contains it or doesn't. How many decisions is that, and what does the tree of decisions look like?
</details>

<details><summary>Hint 2 · Approach</summary>

A binary decision tree of depth `n`; each leaf is one subset. Recurse on the index with a shared `List` you add to and remove from. **B-1 · take / skip**.
</details>

<details><summary>Hint 3 · Almost there</summary>

`dfs(i)`: if `i == n`, add `new ArrayList<>(cur)`. Else: `cur.add(nums[i]); dfs(i+1); cur.remove(last); dfs(i+1);`. Copy at the leaf, or every result is the same empty list.
</details>

---

## Q2 · Subsets II · [`Q2_SubsetsII.java`](../solve/day14/Q2_SubsetsII.java)

<details><summary>Hint 1 · Nudge</summary>

With `[1, 2, 2]`, which branches produce the same subset twice? Would sorting put the duplicates somewhere convenient?
</details>

<details><summary>Hint 2 · Approach</summary>

Use the **for-loop** form (`for i from start`) and add `cur` at every node. Sort; at the same depth, never start with the same value twice. **B-2 · skip duplicates at the same level**.
</details>

<details><summary>Hint 3 · Almost there</summary>

`if (i > start && nums[i] == nums[i-1]) continue;`. Note `i > start`, not `i > 0`: the duplicate is allowed **deeper** in the same branch.
</details>

---

## Q3 · Permutations · [`Q3_Permutations.java`](../solve/day14/Q3_Permutations.java)

<details><summary>Hint 1 · Nudge</summary>

For subsets order didn't matter, so you only looked forward. For permutations any unused element can go next. What do you need to track?
</details>

<details><summary>Hint 2 · Approach</summary>

Which elements are already placed: a `boolean[] used`. At each level loop over **all** indices. **B-3 · permutations**.
</details>

<details><summary>Hint 3 · Almost there</summary>

Leaf when `cur.size() == n`. For each `!used[i]`: mark, add, recurse, remove, unmark.
</details>

---

## Q4 · Combination Sum · [`Q4_CombinationSum.java`](../solve/day14/Q4_CombinationSum.java)

<details><summary>Hint 1 · Nudge</summary>

You can reuse a number. But `[2,3]` and `[3,2]` must count once. What rule stops you from producing both orders?
</details>

<details><summary>Hint 2 · Approach</summary>

Only pick from index `start` onwards (no looking back), and after picking `i`, recurse with `start = i` (reuse allowed). **B-4 · combinations with a target**.
</details>

<details><summary>Hint 3 · Almost there</summary>

`remaining == 0` → add copy. `remaining < 0` → return. Sort first and `break` when `candidates[i] > remaining` to prune.
</details>

---

## Q5 · Combination Sum II · [`Q5_CombinationSumII.java`](../solve/day14/Q5_CombinationSumII.java)

<details><summary>Hint 1 · Nudge</summary>

Two changes from Q4: each number at most once, and the input has duplicates. You've already solved each change separately today. Where?
</details>

<details><summary>Hint 2 · Approach</summary>

Q4's target logic + recurse with `i + 1` (no reuse) + Q2's duplicate skip. **B-4 + B-2**.
</details>

<details><summary>Hint 3 · Almost there</summary>

Sort. `if (i > start && c[i] == c[i-1]) continue;` `if (c[i] > remaining) break;` recurse `dfs(i + 1, remaining - c[i])`.
</details>
