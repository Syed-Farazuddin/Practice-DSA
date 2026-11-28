# Day 6 · Hints · Partition & interval DP

Open one hint at a time. 10 more minutes after each.

---

## Q1 · Maximal Square · [`Q1_MaximalSquare.java`](../solve/day06/Q1_MaximalSquare.java)

<details><summary>Hint 1 · Nudge</summary>

Let `(i, j)` be the **bottom-right** corner of a square of 1s. What limits how big that square can be?
</details>

<details><summary>Hint 2 · Approach</summary>

The squares ending at its top, left and top-left neighbours. The smallest of the three limits you. **DP-2 · grid DP**
(not interval DP, it just lives on this day).
</details>

<details><summary>Hint 3 · Almost there</summary>

If `m[i][j] == '1'`: `side = 1 + min(top, left, topLeft)`, else `0`. Track the max side; return `side * side`.
Note the input is `char`, compare to `'1'`.
</details>

---

## Q2 · Palindrome Partitioning II · [`Q2_PalindromePartitioningII.java`](../solve/day06/Q2_PalindromePartitioningII.java)

<details><summary>Hint 1 · Nudge</summary>

Stand at index `i`. The first piece starting here goes from `i` to some `j`. What must be true of that piece, and
what's left after it?
</details>

<details><summary>Hint 2 · Approach</summary>

Try every `j` where `s[i..j]` is a palindrome; the rest `s[j+1..]` is the same problem. **DP-8 · front partition**.
</details>

<details><summary>Hint 3 · Almost there</summary>

`f(i) = min over palindromic s[i..j] of 1 + f(j+1)`, `f(n) = 0`. This counts pieces, so answer = `f(0) - 1`.
Precompute `isPal[i][j]` (`s[i]==s[j] && isPal[i+1][j-1]`) to get `O(n²)` instead of `O(n³)`.
</details>

---

## Q3 · Minimum Cost to Cut a Stick · [`Q3_MinimumCostToCutAStick.java`](../solve/day06/Q3_MinimumCostToCutAStick.java)

<details><summary>Hint 1 · Nudge</summary>

Order matters, so greedy fails. Pick the **first** cut on a segment. What two independent problems does it leave?
</details>

<details><summary>Hint 2 · Approach</summary>

The left part and the right part, each with only the cuts that lie inside it. A segment is described by two
cut indices `(i, j)`. **DP-9 · interval DP (MCM shape)**.
</details>

<details><summary>Hint 3 · Almost there</summary>

Sort `cuts`, add `0` and `n` at the ends. `f(i, j) = min over k in (i, j) of (c[j] - c[i]) + f(i, k) + f(k, j)`;
`f(i, i+1) = 0`. Tabulate by increasing gap `j - i`.
</details>

---

## Q4 · Burst Balloons · [`Q4_BurstBalloons.java`](../solve/day06/Q4_BurstBalloons.java)

<details><summary>Hint 1 · Nudge</summary>

If you pick which balloon bursts **first**, its neighbours change afterwards and the two sides aren't independent.
Is there a choice that keeps the sides independent?
</details>

<details><summary>Hint 2 · Approach</summary>

Pick which balloon bursts **last** in range `(i, j)`. When it bursts, everything else in the range is gone, so its
neighbours are exactly `i` and `j`. **DP-9**, "last one" trick.
</details>

<details><summary>Hint 3 · Almost there</summary>

Pad with `1` on both ends. `f(i, j)` (exclusive bounds) `= max over k in (i, j) of a[i]*a[k]*a[j] + f(i, k) + f(k, j)`.
Same loops as Q3.
</details>
