# 3872. Longest Arithmetic Sequence After Changing at Most One Element

**Date:** 17-12-2026  
**Difficulty:** Medium  
**Topics:** Arrays, Enumeration, Prefix/Suffix Preprocessing, Arithmetic Progressions  
**Optimal complexity:** O(n) time and O(n) space

[LeetCode Problem](https://leetcode.com/problems/longest-arithmetic-sequence-after-changing-at-most-one-element/)

## 1. Problem Understanding

We may replace at most one element with any integer. We then want the longest contiguous subarray whose adjacent differences are all equal:

`nums[i] - nums[i - 1] = d`

## 2. Everyday Analogy: People Standing on Steps

Imagine people standing on numbered steps. A group is arranged regularly when the gap between each consecutive pair is identical:

```text
2 -> 4 -> 6 -> 8 -> 10
     +2  +2  +2  +2
```

One person is on the wrong step. We may move only that person. The move can extend a regular group on the left, extend one on the right, or connect two regular groups.

That is the central idea of this problem.

## 3. Brute Force: Try Every Possibility

A straightforward strategy:

1. Generate every contiguous subarray.
2. Try every position in that subarray as the one element we may replace.
3. Check whether the other fixed values can share one common difference and whether a replacement can satisfy the chosen position.
4. Keep the maximum valid length.

There are O(n²) subarrays, O(n) possible replacement positions per subarray, and an O(n) scan to validate a candidate. This direct strategy is O(n⁴) time in the worst case.

It explains the search space, but is too slow for large inputs.

## 4. Mathematical Observation: The Replacement Is Forced

Suppose index i is replaced. Its immediate neighbors are `nums[i-1]` and `nums[i+1]`.

For the three values to have equal adjacent differences:

`x - nums[i-1] = nums[i+1] - x`

Therefore:

`x = (nums[i-1] + nums[i+1]) / 2`

and the required common difference is:

`d = (nums[i+1] - nums[i-1]) / 2`

The replacement must be an integer. If the neighbor difference is odd, this index cannot connect both neighbors.

We do not need to try arbitrary values: each interior index has at most one replacement value that connects its two neighbors.

## 5. Better Approach: Prefix and Suffix Runs

Repeatedly scanning left and right for every candidate would be expensive. Precompute information in both directions.

### 5.1 Prefix array: pre

`pre[i]` stores the length and common difference of the longest arithmetic subarray ending at i.

Let `d = nums[i] - nums[i-1]`.

- If the run ending at i-1 has the same difference, extend its length by one.
- Otherwise, start a run of length 2 using the adjacent pair.

Example:

```text
nums:        [2, 4, 6, 9, 12]
differences:    2  2  3   3
pre lengths: [1, 2, 3, 2, 3]
```

### 5.2 Suffix array: suf

`suf[i]` stores the length and common difference of the longest arithmetic subarray starting at i. Build it from right to left.

For the same example:

```text
nums:         [2, 4, 6, 9, 12]
suf lengths:  [3, 2, 1, 2, 1]
```

Now the best run ending or starting at any index is available in O(1).

## 6. Optimal Approach: Three Cases

For every interior index i:

1. Compute `neighbor_diff = nums[i+1] - nums[i-1]`.
2. If it is odd, skip this index.
3. Otherwise, set `d = neighbor_diff // 2`.

Then evaluate:

### Case A — Extend from the left

If the run ending at i-1 has difference d, include the replaced element and the right neighbor:

`pre[i-1].length + 2`

### Case B — Extend from the right

If the run starting at i+1 has difference d, include the left neighbor and replaced element:

`suf[i+1].length + 2`

### Case C — Join both sides

If both runs have difference d, join them through the replaced element:

`pre[i-1].length + 1 + suf[i+1].length`

The extra 1 is the replaced element itself.

## 7. Endpoint Replacements

First calculate the longest arithmetic subarray that already exists.

- If its length is n, return n.
- Otherwise, at least one element is immediately outside that best run. Replacing that adjacent element with the required next or previous value extends the run by one.

Thus, initialize the answer to the existing best length plus one. The interior-index loop checks whether a replacement can do even better by joining or extending runs.

## 8. Algorithm Summary

1. Build `pre` from left to right.
2. Track the longest existing arithmetic subarray.
3. Return n if the entire array is already arithmetic.
4. Set the baseline answer to the existing best plus one.
5. Build `suf` from right to left.
6. Enumerate every interior replacement index and evaluate the three cases.
7. Return the maximum.

## 9. Complexity

| Operation | Time |
|---|---:|
| Build prefix runs | O(n) |
| Build suffix runs | O(n) |
| Check all replacement positions | O(n) |
| **Total** | **O(n)** |

- **Time:** O(n)
- **Extra space:** O(n)

## 10. Edge Cases

- Already arithmetic: return n.
- Negative common difference: decreasing sequences are valid.
- Zero common difference: equal values are valid.
- Odd neighbor difference: no integer midpoint; skip.
- Only one side matches: extend that side.
- Both sides match: join both runs.
- Best run touches an endpoint: the baseline plus-one case covers an endpoint replacement.

## 11. Implementations

The code files contain the optimal O(n) implementation:
- [Python3](./Solution-Python3-O1.py)
- [Java](./Solution-Java-O1.java)
- [Rust](./Solution-Rust-O1.rs)

## 12. Takeaway

The key insight is that the neighbors determine the only possible replacement value. Prefix and suffix preprocessing tells us how far equal-difference runs extend on both sides, so each replacement position can be evaluated in constant time.
