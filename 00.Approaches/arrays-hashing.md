# Approaches · Arrays, Hashing & Bits

Deep explanations: [`10.Arrays-Hashing/study/`](../10.Arrays-Hashing/study/).

---

## A-1 · Complement lookup

**Spot it:** "find two items that combine into a target" in an unsorted array.

**Idea:** `HashMap` of what you've seen; look up `target - x` **before** inserting `x`.

**Used in:** [Two Sum](../10.Arrays-Hashing/solve/day26/Q1_TwoSum.java)
**Study:** `01-hashing-and-prefix-sums.md` · "Hash maps and sets"

---

## A-2 · XOR tricks

**Spot it:** "every element appears twice except one", `O(1)` space; swapping; missing number.

**Idea:** `a ^ a = 0`, `a ^ 0 = a`, order doesn't matter.

**Used in:** [Single Number](../10.Arrays-Hashing/solve/day26/Q2_SingleNumber.java)
**Study:** `02-bit-manipulation.md` · "XOR properties"

---

## A-3 · Canonical key grouping

**Spot it:** group items that are "equivalent" (anagrams, same pattern, same shifted string).

**Idea:** compute a normalized key (sorted letters, count signature) → `Map<key, List>`.

**Used in:** [Group Anagrams](../10.Arrays-Hashing/solve/day26/Q3_GroupAnagrams.java)
**Study:** `01-hashing-and-prefix-sums.md` · "Hash maps and sets"

---

## A-4 · Prefix / suffix passes

**Spot it:**
- "for each `i`, combine everything **except** `i`" (product, sum, max of the others) and "no division allowed"
- "for each `i`, what's the biggest / smallest / count **to its left** and **to its right**" (rain water, candy)
- "many range-sum queries on an array that never changes" (prefix sums turn each query into O(1))

**Idea:** a prefix is "everything up to here", a suffix is "everything from here to the end". Compute both in one sweep each, then combine:
- Left-to-right sweep: store what's to the left of `i`, then fold in `nums[i]`.
- Right-to-left sweep: multiply or combine with what's to the right of `i`, then fold in `nums[i]`.

**Java skeleton** (product except self; the same shape works for max-left/max-right):

```java
int n = nums.length;
int[] result = new int[n];
int prefix = 1;
for (int i = 0; i < n; i++) { result[i] = prefix; prefix *= nums[i]; }   // left side
int suffix = 1;
for (int i = n - 1; i >= 0; i--) { result[i] *= suffix; suffix *= nums[i]; } // right side
return result;
```

**Variants by what you combine:**

| Combine | Identity (start value) | Example problem |
|---|---|---|
| product | `1` | Product of Array Except Self |
| sum | `0` | Running sum; prefix sums for range queries |
| max / min | `Integer.MIN_VALUE` / `MAX_VALUE` | Trapping Rain Water (left max, right max) |
| count | `0` | "how many earlier values are smaller" |

**Pitfalls:**
- **Don't use division** to get "everything except `i`". A zero breaks it, and an overflowing total breaks it even without a zero (see `Q4_ProductOfArrayExceptSelf.java`, `betterApproach`).
- Start each running value at the identity (`1` for product, `0` for sum), so the first and last positions work without special cases.
- The second pass must use the values from the first pass, so keep the result array separate or combine into it as shown.

**Used in:** [Product of Array Except Self](../10.Arrays-Hashing/solve/day26/Q4_ProductOfArrayExceptSelf.java) (`betterApproach`) · [Trapping Rain Water](../07.Stack/solve/day23/Q5_TrappingRainWater.java) (the array version of the left-max / right-max idea)
**Study:** `01-hashing-and-prefix-sums.md` · "Prefix sums" and "Prefix and suffix products"

---

## A-5 · HashSet + sequence starts

**Spot it:** longest run of consecutive values in `O(n)`.

**Idea:** only start counting at `x` where `x - 1` is absent.

**Used in:** [Longest Consecutive Sequence](../10.Arrays-Hashing/solve/day26/Q5_LongestConsecutiveSequence.java)
**Study:** `01-hashing-and-prefix-sums.md` · "Hash maps and sets"

---

## A-6 · Prefix sum + HashMap of counts

**Spot it:** count subarrays with sum = k (negatives allowed), equal 0s and 1s, sum divisible by k.

```java
Map<Integer, Integer> seen = new HashMap<>(Map.of(0, 1));
int sum = 0, count = 0;
for (int x : nums) { sum += x; count += seen.getOrDefault(sum - k, 0); seen.merge(sum, 1, Integer::sum); }
```

**Used in:** [Subarray Sum Equals K](../10.Arrays-Hashing/solve/day26/Q6_SubarraySumEqualsK.java) · [Path Sum III](../04.Trees/solve/day18/Q5_PathSumIII.java)
**Study:** `01-hashing-and-prefix-sums.md` · "Prefix sums"

---

## A-7 · Cyclic sort / index as hash

**Spot it:** values in `1..n`, find missing/duplicate, `O(1)` extra space.

**Idea:** swap each value `v` to index `v - 1`; then scan for the first mismatch.

**Used in:** [First Missing Positive](../10.Arrays-Hashing/good_to_practice/FirstMissingPositive.java)
**Study:** `01-hashing-and-prefix-sums.md` · "In-place index tricks"

---

## A-8 · Boyer-Moore voting

**Spot it:** element(s) appearing more than `n/2` or `n/3` times, `O(1)` space.

**Idea:** candidates + counters that cancel against other values; verify with a second pass.

**Used in:** [Majority Element II](../10.Arrays-Hashing/good_to_practice/MajorityElementII.java)
**Study:** `01-hashing-and-prefix-sums.md` · "Boyer-Moore voting"

---

## A-9 · In-place matrix markers

**Spot it:** modify a matrix based on its own contents with `O(1)` extra space.

**Idea:** use the first row/column as flag storage; remember their own state separately.

**Used in:** [Set Matrix Zeroes](../10.Arrays-Hashing/good_to_practice/SetMatrixZeroes.java)
**Study:** `01-hashing-and-prefix-sums.md` · "Matrix in-place tricks"

---

## A-10 · Next permutation

**Spot it:** "next lexicographically greater arrangement".

**Idea:** find the last ascent `i`, swap with the last element bigger than `a[i]`, reverse the suffix.

**Used in:** [Next Permutation](../10.Arrays-Hashing/good_to_practice/NextPermutation.java)
**Study:** `01-hashing-and-prefix-sums.md` · "Next Permutation"

---

## A-11 · Merge-sort counting

**Spot it:** count pairs `i < j` with a condition on values (inversions, range sums, smaller after self).

**Idea:** during merge sort, both halves are sorted, so two forward-only pointers count cross pairs.

**Used in:** [Count of Range Sum](../10.Arrays-Hashing/good_to_practice/CountOfRangeSum.java) · [Count of Smaller Numbers After Self](../04.Trees/good_to_practice/CountOfSmallerNumbersAfterSelf.java) (alt.)
**Study:** `04.Trees/study/06-segment-tree-and-fenwick.md` · "Classic use: counting inversions"

---

## A-12 · DP on bits

**Spot it:** bit counts for all numbers `0..n`.

**Idea:** `bits[i] = bits[i >> 1] + (i & 1)`.

**Used in:** [Counting Bits](../10.Arrays-Hashing/good_to_practice/CountingBits.java)
**Study:** `02-bit-manipulation.md` · "Counting Bits (DP on bits)"
