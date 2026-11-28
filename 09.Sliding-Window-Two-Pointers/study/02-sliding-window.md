# Sliding Window

A **window** is a contiguous range `[left, right]`. Move `right` forward to grow it; move `left` forward to shrink it.
Each index enters and leaves once: **O(n)**.

Use it for **contiguous** subarrays/substrings with a condition: "longest/shortest substring such that...",
"count subarrays where...". (Subsequences, which aren't contiguous, are DP instead.)

## Fixed-size window (size k)

```java
int sum = 0, best = Integer.MIN_VALUE;
for (int right = 0; right < n; right++) {
    sum += nums[right];                              // add the new element
    if (right >= k) sum -= nums[right - k];          // drop the element that left
    if (right >= k - 1) best = Math.max(best, sum);  // window is full
}
```

Permutation in String / Find All Anagrams: fixed window of length `|p|` with letter counts `int[26]`; compare the counts.

## Variable-size window: the master template

```java
int left = 0, best = 0;
for (int right = 0; right < n; right++) {
    add(s[right]);                          // 1. expand: include s[right]
    while (windowIsInvalid()) {             // 2. shrink until valid again
        remove(s[left]);
        left++;
    }
    best = Math.max(best, right - left + 1); // 3. record (window is valid here)
}
```

| Problem | Window state | Invalid when |
|---|---|---|
| Longest Substring Without Repeating | count per char | the newest char's count > 1 |
| Longest Repeating Character Replacement | counts + max count | `length - maxCount > k` |
| Fruit Into Baskets | count map | more than 2 keys |
| Max Consecutive Ones III | zeros in window | zeros > k |
| Longest Subarray with Sum ≤ K (positives) | running sum | sum > k |

### Shortest window: record while shrinking

For "smallest window that satisfies X" (Minimum Window Substring, Minimum Size Subarray Sum), shrink **while the
window is valid**, recording the answer inside the loop:

```java
for (int right = 0; right < n; right++) {
    add(s[right]);
    while (windowIsValid()) {
        best = Math.min(best, right - left + 1);
        remove(s[left++]);
    }
}
```

**Minimum Window Substring:** `need[c]` = how many of `c` the window still needs; `missing` = total still needed.
Adding a char with `need[c] > 0` decrements `missing`. The window is valid when `missing == 0`.

## Counting subarrays: the "at most K" trick

"Count subarrays with **exactly** K distinct / K odd numbers" is hard to slide directly. But "at most K" is easy:
for each `right`, every window `[left..right]`, `[left+1..right]`, ..., `[right..right]` is valid → add `right - left + 1`.

```
exactly(K) = atMost(K) - atMost(K - 1)
```

Subarrays with K Different Integers, Count Number of Nice Subarrays, Binary Subarrays With Sum.

## When sliding window does NOT work

If the array has **negative numbers** and the condition is about the sum, shrinking doesn't necessarily help, so the
window has no monotonic behaviour. Use **prefix sums + HashMap** instead (Subarray Sum Equals K; see `10.Arrays-Hashing`).

## Monotonic deque: Sliding Window Maximum

Keep a deque of indexes whose values **decrease**. The front is the window's max.

```java
Deque<Integer> dq = new ArrayDeque<>();
for (int i = 0; i < n; i++) {
    while (!dq.isEmpty() && dq.peekFirst() <= i - k) dq.pollFirst();       // left the window
    while (!dq.isEmpty() && nums[dq.peekLast()] <= nums[i]) dq.pollLast(); // can never be the max again
    dq.addLast(i);
    if (i >= k - 1) res[i - k + 1] = nums[dq.peekFirst()];
}
```
