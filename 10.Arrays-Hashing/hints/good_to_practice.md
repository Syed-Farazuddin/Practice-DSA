# Good to practice · Hints · Arrays, Hashing & Bits

Open one hint at a time. 10 more minutes after each.

---

## 1 · Counting Bits · [`CountingBits.java`](../good_to_practice/CountingBits.java)

<details><summary>Hint 1 · Nudge</summary>

`i >> 1` is `i` with its last bit removed. How does the bit count of `i` relate to that of `i >> 1`?
</details>

<details><summary>Hint 2 · Approach</summary>

Same bits plus possibly the last one. **A-12 · DP on bits**.
</details>

<details><summary>Hint 3 · Almost there</summary>

`bits[i] = bits[i >> 1] + (i & 1)`.
</details>

---

## 2 · Majority Element II · [`MajorityElementII.java`](../good_to_practice/MajorityElementII.java)

<details><summary>Hint 1 · Nudge</summary>

How many numbers can appear **more than n/3** times at most?
</details>

<details><summary>Hint 2 · Approach</summary>

Two. Boyer-Moore voting with two candidates and two counters. **A-8**.
</details>

<details><summary>Hint 3 · Almost there</summary>

Order of checks: matches c1 → `n1++`; matches c2 → `n2++`; `n1 == 0` → take c1; `n2 == 0` → take c2; else both `--`. Then a **second pass** to verify counts.
</details>

---

## 3 · Set Matrix Zeroes · [`SetMatrixZeroes.java`](../good_to_practice/SetMatrixZeroes.java)

<details><summary>Hint 1 · Nudge</summary>

You need to remember which rows and columns to zero. `O(1)` space means storing that **inside** the matrix. Where?
</details>

<details><summary>Hint 2 · Approach</summary>

The first row and first column as markers. **A-9 · in-place markers**.
</details>

<details><summary>Hint 3 · Almost there</summary>

First record whether row 0 / col 0 themselves contain a zero. Mark, then zero cells from `(1,1)`, then handle row 0 and col 0 last.
</details>

---

## 4 · Next Permutation · [`NextPermutation.java`](../good_to_practice/NextPermutation.java)

<details><summary>Hint 1 · Nudge</summary>

A descending suffix is already the biggest arrangement of those digits. So which position is the first one that can still grow?
</details>

<details><summary>Hint 2 · Approach</summary>

The element right before the descending suffix. Swap it with the smallest bigger value in the suffix, then make the suffix smallest. **A-10**.
</details>

<details><summary>Hint 3 · Almost there</summary>

`i` = last index with `a[i] < a[i+1]`. If found: `j` = last index with `a[j] > a[i]`; swap. Reverse `a[i+1..]` (works for `i = -1` too).
</details>

---

## 5 · First Missing Positive · [`FirstMissingPositive.java`](../good_to_practice/FirstMissingPositive.java)

<details><summary>Hint 1 · Nudge</summary>

The answer is in `1..n+1`. If every value `v` sat at index `v - 1`, how would you read the answer?
</details>

<details><summary>Hint 2 · Approach</summary>

Put each value in its "home" by swapping. **A-7 · cyclic sort**.
</details>

<details><summary>Hint 3 · Almost there</summary>

`while (1 <= a[i] && a[i] <= n && a[a[i]-1] != a[i]) swap(i, a[i]-1)`. Then the first `i` with `a[i] != i + 1` → `i + 1`, else `n + 1`.
</details>

---

## 6 · Count of Range Sum · [`CountOfRangeSum.java`](../good_to_practice/CountOfRangeSum.java)

<details><summary>Hint 1 · Nudge</summary>

Range sum = `P[j] - P[i]`. You need to count pairs `i < j` with that difference in `[lower, upper]`. Counting pairs with an order condition... which sort counts inversions?
</details>

<details><summary>Hint 2 · Approach</summary>

Merge sort over prefix sums; during the merge, count for each left `P[i]` how many right `P[j]` fall in `[P[i] + lower, P[i] + upper]`. **A-11 · merge-sort counting**.
</details>

<details><summary>Hint 3 · Almost there</summary>

`long[] P` of size `n + 1`. For a sorted left half, two pointers `lo`, `hi` in the sorted right half only move forward → `O(n log n)`.
</details>
