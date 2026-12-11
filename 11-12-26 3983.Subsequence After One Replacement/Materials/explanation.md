# 3983. Subsequence After One Replacement

**Date:** 11-12-26  
**Difficulty:** Medium  
**Topics:** Two Pointers, Greedy, Prefix/Suffix Precomputation  
**Problem:** https://leetcode.com/problems/subsequence-after-one-replacement/

## Problem understanding

We are given two lowercase English strings, `s` and `t`. We may choose at most one position in `s` and replace that character with **any lowercase English letter**. We must determine whether the resulting `s` can be a subsequence of `t`.

A subsequence preserves relative character order, but its characters do not need to be contiguous.

## Key observation

Instead of trying every possible replacement character, choose a position `i` in `s` as the character to replace.

For this choice to work:

1. Every character before `i` must be matchable in `t`, in order.
2. Every character after `i` must be matchable in `t`, in order.
3. At least one unused position in `t` must remain between those two matched portions. The replaced character can be changed to the character at that position.

This suggests two greedy scans.

## Prefix precomputation

Create an array `prefix` of length `n`.

- Scan `s` and `t` from left to right.
- For each `s[i]`, find its earliest possible matching index in `t`.
- Store that index in `prefix[i]`.
- Store `-1` if it cannot be matched.

Greedily choosing the earliest match leaves as much room as possible for the remaining characters.

## Suffix precomputation

Create an array `suffix` of length `n`.

- Scan both strings from right to left.
- For each `s[i]`, find its latest possible matching index in `t`.
- Store that index in `suffix[i]`.
- Store `-1` if it cannot be matched.

Greedily choosing the latest match leaves as much room as possible for the preceding characters.

## Checking a replacement position

For every candidate index `i` in `s`, define:

- `left = -1` if `i == 0`; otherwise `prefix[i - 1]`.
- `right = m` if `i == n - 1`; otherwise `suffix[i + 1]`.

The prefix must exist unless the candidate is the first character. The suffix must exist unless the candidate is the last character.

We also need an unused position strictly between the two matched portions:

```text
left + 1 < right
```

If this holds for any candidate position, the answer is `true`. Otherwise, it is `false`.

The boundary values `-1` and `m` make the first-character and last-character cases work naturally.

## Example walkthrough

```text
s = "cat"
t = "chat"
```

The characters of `s` can already be matched in order in `t`:

- `c` matches at index 0.
- `a` matches at index 2.
- `t` matches at index 3.

So the answer is `true`. The problem allows **at most** one replacement, meaning zero replacements are also allowed.

Another valid transformation is replacing `a` with `h`, producing `"cht"`, which is also a subsequence of `"chat"`.

## Complexity analysis

Let `n = len(s)` and `m = len(t)`.

| Operation | Time |
|---|---:|
| Build prefix positions | O(n + m) |
| Build suffix positions | O(n + m) |
| Check all replacement positions | O(n) |

- **Time complexity:** O(n + m)
- **Auxiliary space complexity:** O(n), for the prefix and suffix arrays.

The scans are linear; no nested search over all replacement characters is needed.

## Important edge cases

1. **Already a subsequence:** Return `true`; replacement is optional.
2. **`s` longer than `t`:** Return `false`, because one replacement cannot change the string length.
3. **Single-character `s`:** Any non-empty `t` can match it after choosing a suitable replacement character.
4. **Replacement at the first position:** There is no prefix to match.
5. **Replacement at the last position:** There is no suffix to match.
6. **Replacement in the middle:** Both the prefix and suffix must fit on opposite sides of an available position in `t`.

## Final takeaway

The central idea is to reserve one position in `t` for the character we are allowed to replace. A greedy prefix scan and a greedy suffix scan tell us whether the remaining characters can fit around that reserved position.

This avoids brute-forcing all 26 replacement letters and gives an O(n + m) solution.
