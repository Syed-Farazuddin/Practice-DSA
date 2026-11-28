# DP on Strings

Two strings → two indices: **`f(i, j)` = answer for `s1[0..i]` and `s2[0..j]`.**
At each step, compare `s1[i]` and `s2[j]`: they **match** or they **don't**.

## Longest Common Subsequence (LCS): the parent of the family

```
if s1[i] == s2[j]:  f(i, j) = 1 + f(i-1, j-1)            // use both characters
else:               f(i, j) = max( f(i-1, j), f(i, j-1) ) // drop one of them
f(-1, j) = f(i, -1) = 0                                   // an empty string has LCS 0
```

### The index shift trick for tabulation

Negative indices can't be array indexes, so shift everything by one: `dp[i][j]` means "first `i` chars of s1 and
first `j` chars of s2". Row 0 and column 0 are the empty-string base cases (already 0).

```java
int lcs(String a, String b) {
    int n = a.length(), m = b.length();
    int[][] dp = new int[n + 1][m + 1];
    for (int i = 1; i <= n; i++)
        for (int j = 1; j <= m; j++)
            dp[i][j] = a.charAt(i - 1) == b.charAt(j - 1)
                    ? 1 + dp[i - 1][j - 1]
                    : Math.max(dp[i - 1][j], dp[i][j - 1]);
    return dp[n][m];
}
```

Space-optimize: row `i` uses only row `i-1` → `prev[]` and `cur[]` of size `m + 1`.

### Printing the LCS (not just its length)

Keep the full table and walk back from `(n, m)`: if the characters match, take the character and go diagonal;
otherwise move toward the larger of `dp[i-1][j]` and `dp[i][j-1]`. Reverse what you collected.

## Problems derived from LCS

| Problem | Formula |
|---|---|
| Longest Palindromic Subsequence | `LCS(s, reverse(s))` |
| Min insertions to make a palindrome | `n - LPS(s)` |
| Delete Operation for Two Strings | `n + m - 2·LCS` |
| Shortest Common Supersequence (length) | `n + m - LCS` |
| Longest Common **Substring** | Like LCS, but on a mismatch `dp = 0` (the run breaks); answer = max cell |

## Edit Distance

Turn `word1` into `word2` with insert / delete / replace.

```
if a[i] == b[j]:  f(i, j) = f(i-1, j-1)                // free
else:             f(i, j) = 1 + min( f(i, j-1),         // insert b[j]
                                     f(i-1, j),         // delete a[i]
                                     f(i-1, j-1) )      // replace a[i] with b[j]
f(i, -1) = i + 1   (delete everything left in a)
f(-1, j) = j + 1   (insert everything left in b)
```

With the 1-shifted table: `dp[i][0] = i`, `dp[0][j] = j`.

## Distinct Subsequences (count)

How many times does `t` appear as a subsequence of `s`?

```
if s[i] == t[j]:  f(i, j) = f(i-1, j-1)   // use s[i] for t[j]
                          + f(i-1, j)     // or don't use s[i]
else:             f(i, j) = f(i-1, j)
f(i, -1) = 1   (t is used up: one way)
f(-1, j) = 0   (s is used up but t isn't)
```

## Wildcard Matching (`?` and `*`)

```
if p[j] == s[i] or p[j] == '?':  f(i, j) = f(i-1, j-1)
if p[j] == '*':                  f(i, j) = f(i, j-1)     // * matches empty
                                        || f(i-1, j)     // * eats s[i] and stays
else:                            false
Base: both empty → true. s empty, p non-empty → true only if p is all '*'. p empty, s non-empty → false.
```

## Regular Expression Matching (`.` and `x*`)

Easier as recursion **forward** from `(i, j)` = "does `s[i..]` match `p[j..]`?":

```java
boolean f(int i, int j) {
    if (j == p.length()) return i == s.length();
    boolean first = i < s.length() && (p.charAt(j) == s.charAt(i) || p.charAt(j) == '.');
    if (j + 1 < p.length() && p.charAt(j + 1) == '*')
        return f(i, j + 2)              // use "x*" zero times
            || (first && f(i + 1, j));  // use it once more, stay on the same pattern
    return first && f(i + 1, j + 1);
}
```

Add memo on `(i, j)`. Tabulation goes from the ends backwards (`i` from `n` down, `j` from `m` down).

## Checklist

- Two strings → `f(i, j)`. One string with "palindrome" → often `f(i, j)` on the **same** string (interval) or LCS with its reverse.
- Use the `n + 1` × `m + 1` table so empty prefixes are row/column 0.
- Always ask: what happens on a match, and on a mismatch?
