# Good to practice · Hints · Sliding Window & Two Pointers

Open one hint at a time. 10 more minutes after each.

---

## 1 · Container With Most Water · [`ContainerWithMostWater.java`](../good_to_practice/ContainerWithMostWater.java)

<details><summary>Hint 1 · Nudge</summary>

Start with the widest container. To have any chance of more water when you narrow it, which line must you move?
</details>

<details><summary>Hint 2 · Approach</summary>

The shorter one: it limits the height; keeping it while width shrinks can only lose. **W-9 · greedy pointer move**.
</details>

<details><summary>Hint 3 · Almost there</summary>

`area = min(h[l], h[r]) * (r - l)`; `h[l] < h[r] ? l++ : r--`.
</details>

---

## 2 · Permutation in String · [`PermutationInString.java`](../good_to_practice/PermutationInString.java)

<details><summary>Hint 1 · Nudge</summary>

A permutation of `s1` has exactly `s1`'s letter counts and length. So what size is the window?
</details>

<details><summary>Hint 2 · Approach</summary>

Fixed size `s1.length()`. Slide it, keeping letter counts. **W-6 · fixed window**.
</details>

<details><summary>Hint 3 · Almost there</summary>

Two `int[26]`; add `s2[r]`, remove `s2[r - len]` once `r >= len`; `Arrays.equals` each step (26 is constant).
</details>

---

## 3 · Fruit Into Baskets · [`FruitIntoBaskets.java`](../good_to_practice/FruitIntoBaskets.java)

<details><summary>Hint 1 · Nudge</summary>

Rephrase: longest subarray with at most 2 distinct values.
</details>

<details><summary>Hint 2 · Approach</summary>

**W-3 · variable window** with a count map.
</details>

<details><summary>Hint 3 · Almost there</summary>

Shrink while `map.size() > 2`; remove a key when its count drops to 0.
</details>

---

## 4 · Sliding Window Maximum · [`SlidingWindowMaximum.java`](../good_to_practice/SlidingWindowMaximum.java)

<details><summary>Hint 1 · Nudge</summary>

If a newer element is bigger than an older one in the window, can the older one ever be the max again?
</details>

<details><summary>Hint 2 · Approach</summary>

No: drop it. Keep a deque of indexes with **decreasing** values. **W-8 · monotonic deque**.
</details>

<details><summary>Hint 3 · Almost there</summary>

Pop back while `nums[back] <= nums[i]`; push `i`; pop front if `front <= i - k`; from `i >= k - 1` the front is the max.
</details>

---

## 5 · Subarrays with K Different Integers · [`SubarraysWithKDifferentIntegers.java`](../good_to_practice/SubarraysWithKDifferentIntegers.java)

<details><summary>Hint 1 · Nudge</summary>

"Exactly k" windows don't shrink nicely. "At most k" do. Can you get "exactly" from two "at most"s?
</details>

<details><summary>Hint 2 · Approach</summary>

`exactly(k) = atMost(k) - atMost(k - 1)`. **W-7 · at-most-K trick**.
</details>

<details><summary>Hint 3 · Almost there</summary>

`atMost(k)`: variable window; after shrinking, `count += r - l + 1` (number of valid subarrays ending at `r`).
</details>
