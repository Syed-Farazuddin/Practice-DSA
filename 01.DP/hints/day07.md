# Day 7 · Hints · Hard mix: bitmask, trees, matching

Open one hint at a time. 10 more minutes after each.

---

## Q1 · Word Break · [`Q1_WordBreak.java`](../solve/day07/Q1_WordBreak.java)

<details><summary>Hint 1 · Nudge</summary>

You're at index `i`. Which dictionary words could the next piece be? What's left after that piece?
</details>

<details><summary>Hint 2 · Approach</summary>

Same shape as Palindrome Partitioning II: try every first piece that's a dictionary word, recurse on the rest.
**DP-8 · front partition** (boolean).
</details>

<details><summary>Hint 3 · Almost there</summary>

`f(n) = true`; `f(i) = any word w with s.startsWith(w, i) && f(i + w.length())`. Put the words in a `HashSet` (or loop
over the dictionary). Memo array of `Boolean`.
</details>

---

## Q2 · House Robber III · [`Q2_HouseRobberIII.java`](../solve/day07/Q2_HouseRobberIII.java)

<details><summary>Hint 1 · Nudge</summary>

House Robber, but the houses form a binary tree. To decide a node, what do you need to know from each child?
</details>

<details><summary>Hint 2 · Approach</summary>

Two numbers per child: best if that child is robbed, best if it isn't. Return both from a postorder DFS.
**DP-10 · DP on trees**.
</details>

<details><summary>Hint 3 · Almost there</summary>

Return `{rob, skip}`. `rob = node.val + L.skip + R.skip`; `skip = max(L.rob, L.skip) + max(R.rob, R.skip)`.
Null → `{0, 0}`. Answer = max of the root's pair.
</details>

---

## Q3 · Partition to K Equal Sum Subsets · [`Q3_PartitionToKEqualSumSubsets.java`](../solve/day07/Q3_PartitionToKEqualSumSubsets.java)

<details><summary>Hint 1 · Nudge</summary>

`n <= 16`. That number is a hint by itself. How many subsets of 16 elements are there?
</details>

<details><summary>Hint 2 · Approach</summary>

`2^16 = 65536`, small enough to make "which elements are used" the DP state, as a bitmask. Fill buckets one at a
time. **DP-11 · bitmask DP** (backtracking with buckets also passes, see `03.Backtracking` Day 16).
</details>

<details><summary>Hint 3 · Almost there</summary>

`target = sum / k` (not divisible → false). `dp[mask]` = fill of the current bucket using the elements in `mask`
(`-1` = unreachable). From a reachable mask, add any unused `x` with `dp[mask] + x <= target`:
`dp[mask | bit] = (dp[mask] + x) % target`. Answer: `dp[full] == 0`.
</details>

---

## Q4 · Wildcard Matching · [`Q4_WildcardMatching.java`](../solve/day07/Q4_WildcardMatching.java)

<details><summary>Hint 1 · Nudge</summary>

Letters and `?` are easy: they consume one character each. The `*` is the problem. Instead of deciding how many
characters it eats, can it make one tiny decision at a time?
</details>

<details><summary>Hint 2 · Approach</summary>

Each step, `*` either stops (matches nothing more) or eats one more character and stays. **DP-5 · two-string DP**.
</details>

<details><summary>Hint 3 · Almost there</summary>

`p[j] == '*'`: `f(i, j-1) || f(i-1, j)`. `p[j] == '?' || p[j] == s[i]`: `f(i-1, j-1)`. Base: both empty → true;
`s` empty → true only if the rest of `p` is all `*`.
</details>

---

## Q5 · Regular Expression Matching · [`Q5_RegularExpressionMatching.java`](../solve/day07/Q5_RegularExpressionMatching.java)

<details><summary>Hint 1 · Nudge</summary>

Unlike wildcard `*`, here `*` belongs to the character **before** it. So read the pattern in units: either `x` or
`x*`. Going left to right, how do you know which unit you're looking at?
</details>

<details><summary>Hint 2 · Approach</summary>

Peek at `p[j+1]`. If it's `*`, the unit `x*` can match zero copies (skip 2 pattern chars) or, if `x` matches
`s[i]`, one more copy (move `i`, stay on `j`). **DP-5**, front-to-back.
</details>

<details><summary>Hint 3 · Almost there</summary>

`first = i < n && (p[j] == s[i] || p[j] == '.')`. If `j+1 < m && p[j+1] == '*'`:
`f(i, j+2) || (first && f(i+1, j))`. Else `first && f(i+1, j+1)`. Base: `j == m` → `i == n`.
</details>
