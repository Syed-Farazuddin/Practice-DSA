# Day 26 · Hints · Arrays, hashing & bits

Open one hint at a time. 10 more minutes after each.

---

## Q1 · Two Sum · [`Q1_TwoSum.java`](../solve/day26/Q1_TwoSum.java)

<details><summary>Hint 1 · Nudge</summary>

For each number `x`, you know exactly which partner you need. How can you check "have I seen it?" in `O(1)`?
</details>

<details><summary>Hint 2 · Approach</summary>

`HashMap<value, index>` of numbers seen so far. **A-1 · complement lookup**.
</details>

<details><summary>Hint 3 · Almost there</summary>

Look up `target - nums[i]` **before** inserting `nums[i]` (so you don't pair an element with itself).
</details>

---

## Q2 · Single Number · [`Q2_SingleNumber.java`](../solve/day26/Q2_SingleNumber.java)

<details><summary>Hint 1 · Nudge</summary>

`O(1)` extra space rules out a set. Is there an operation where pairs cancel themselves out?
</details>

<details><summary>Hint 2 · Approach</summary>

XOR: `a ^ a = 0`, `a ^ 0 = a`, order doesn't matter. **A-2 · XOR tricks**.
</details>

<details><summary>Hint 3 · Almost there</summary>

`int x = 0; for (int n : nums) x ^= n; return x;`
</details>

---

## Q3 · Group Anagrams · [`Q3_GroupAnagrams.java`](../solve/day26/Q3_GroupAnagrams.java)

<details><summary>Hint 1 · Nudge</summary>

Two words are anagrams if they become the same after some transformation. Which transformation?
</details>

<details><summary>Hint 2 · Approach</summary>

Sorting the letters (or counting them). Use that as a **key** in a map. **A-3 · canonical key grouping**.
</details>

<details><summary>Hint 3 · Almost there</summary>

`char[] c = s.toCharArray(); Arrays.sort(c); map.computeIfAbsent(new String(c), k -> new ArrayList<>()).add(s);`
</details>

---

## Q4 · Product of Array Except Self · [`Q4_ProductOfArrayExceptSelf.java`](../solve/day26/Q4_ProductOfArrayExceptSelf.java)

<details><summary>Hint 1 · Nudge</summary>

No division allowed. The product of everything except `nums[i]` = (product of everything to the left) × (everything to the right).
</details>

<details><summary>Hint 2 · Approach</summary>

Prefix products and suffix products. **A-4 · prefix / suffix passes**.
</details>

<details><summary>Hint 3 · Almost there</summary>

Pass 1: `ans[i] = left; left *= nums[i]`. Pass 2 from the right: `ans[i] *= right; right *= nums[i]`. `O(1)` extra space.
</details>

---

## Q5 · Longest Consecutive Sequence · [`Q5_LongestConsecutiveSequence.java`](../solve/day26/Q5_LongestConsecutiveSequence.java)

<details><summary>Hint 1 · Nudge</summary>

Sorting is `O(n log n)`. With a `HashSet`, counting upward from every number is `O(n²)` worst case. Which numbers are worth counting from?
</details>

<details><summary>Hint 2 · Approach</summary>

Only the **starts** of sequences: `x` where `x - 1` isn't in the set. **A-5 · set + sequence starts**.
</details>

<details><summary>Hint 3 · Almost there</summary>

For each `x` in the set (loop the set, not the array, to skip duplicates) with no `x - 1`: count `x, x+1, ...`. Each number is walked once → `O(n)`.
</details>

---

## Q6 · Subarray Sum Equals K · [`Q6_SubarraySumEqualsK.java`](../solve/day26/Q6_SubarraySumEqualsK.java)

<details><summary>Hint 1 · Nudge</summary>

Numbers can be negative, so sliding window doesn't work. Sum of `nums[i..j]` = `prefix[j] - prefix[i-1]`. Rearrange that for "= k".
</details>

<details><summary>Hint 2 · Approach</summary>

At `j`, you need earlier prefixes equal to `prefix[j] - k`. Count them with a map. **A-6 · prefix sum + HashMap**.
</details>

<details><summary>Hint 3 · Almost there</summary>

`map = {0: 1}` (the empty prefix). `sum += x; count += map.getOrDefault(sum - k, 0); map.merge(sum, 1, Integer::sum);`
</details>
