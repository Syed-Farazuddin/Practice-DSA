# Bit Manipulation

## Operators

| Operator | Meaning | Example (`a = 0b1100`, `b = 0b1010`) |
|---|---|---|
| `a & b` | AND: 1 where both are 1 | `0b1000` |
| `a \| b` | OR: 1 where either is 1 | `0b1110` |
| `a ^ b` | XOR: 1 where they differ | `0b0110` |
| `~a` | NOT: flip every bit | |
| `a << k` | shift left = multiply by 2ᵏ | |
| `a >> k` | shift right, keeps the sign (arithmetic) | |
| `a >>> k` | shift right, fills with 0 (logical) | use for negative numbers |

## XOR properties (the most useful)

- `x ^ x = 0`, `x ^ 0 = x`
- Commutative and associative: order doesn't matter.

So XOR-ing a list where everything appears twice except one element leaves that element: **Single Number**.
Missing Number: XOR all indexes `0..n` and all values; the leftover is the missing one.

## Single-bit operations

| Task | Code |
|---|---|
| Is bit `i` set? | `(x >> i & 1) == 1` |
| Set bit `i` | `x \| (1 << i)` |
| Clear bit `i` | `x & ~(1 << i)` |
| Toggle bit `i` | `x ^ (1 << i)` |
| Lowest set bit | `x & -x` (used by Fenwick trees) |
| Clear the lowest set bit | `x & (x - 1)` |
| Is a power of two? | `x > 0 && (x & (x - 1)) == 0` |
| Count set bits | `Integer.bitCount(x)`, or loop `x &= x - 1` |

## Counting Bits (DP on bits)

`bits[i] = bits[i >> 1] + (i & 1)`: `i` has the same bits as `i / 2`, plus its last bit.

## Subsets as bitmasks

All subsets of `n` elements = the numbers `0 .. 2ⁿ - 1`; bit `j` says whether element `j` is included.

```java
for (int mask = 0; mask < (1 << n); mask++) {
    List<Integer> subset = new ArrayList<>();
    for (int j = 0; j < n; j++)
        if ((mask >> j & 1) == 1) subset.add(nums[j]);
}
```

Iterate over the submasks of `mask`: `for (int s = mask; s > 0; s = (s - 1) & mask)`.

Used in bitmask DP (see `01.DP/study/08-advanced-dp-trees-bitmask-digit.md`) and BFS over `(node, visitedMask)`.

## Other classics

| Problem | Trick |
|---|---|
| Single Number II (others appear 3 times) | Count each bit position mod 3 |
| Single Number III (two unique numbers) | XOR all → `x ^ y`; split the numbers by any bit set in it |
| Reverse Bits | Build the result bit by bit: `res = (res << 1) \| (n & 1); n >>>= 1;` |
| Sum of Two Integers without `+` | `sum = a ^ b`, `carry = (a & b) << 1`, repeat until no carry |
| Maximum XOR of Two Numbers | Binary trie, choosing the opposite bit greedily |
