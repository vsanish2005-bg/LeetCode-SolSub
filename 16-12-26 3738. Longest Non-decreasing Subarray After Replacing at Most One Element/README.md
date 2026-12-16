# 3738. Longest Non-decreasing Subarray After Replacing at Most One Element

**Date:** 16-12-2026  
**LeetCode:** [Problem 3738](https://leetcode.com/problems/longest-non-decreasing-subarray-after-replacing-at-most-one-element/)

## Problem in simple words

Given an integer array, find the maximum length of a **contiguous** non-decreasing subarray after changing at most one element. "Non-decreasing" means every element is greater than or equal to the element before it; equal adjacent values are allowed.

We may also leave the array unchanged, so an already non-decreasing array is a valid case.

## Why a simple sliding window is not enough

A normal two-pointer scan can find non-decreasing runs, but when it encounters a drop, immediately restarting can miss a solution that uses the one allowed replacement to join the runs on both sides.

For example:

```text
nums = [1, 2, 3, 1, 5]
                 ^
```

Changing the element at index 3 from `1` to `4` gives:

```text
[1, 2, 3, 4, 5]
```

The answer is `5`. The key is not merely to repair the adjacent pair; it is to ask whether the non-decreasing run before the replaced position can be joined to the run after it.

---

## Approach 1 — Prefix and suffix DP

### State definitions

- `left[i]`: length of the longest non-decreasing contiguous subarray **ending** at index `i`.
- `right[i]`: length of the longest non-decreasing contiguous subarray **starting** at index `i`.

Build them with two linear passes:

- If `nums[i - 1] <= nums[i]`, then `left[i] = left[i - 1] + 1`; otherwise it remains 1.
- If `nums[i] <= nums[i + 1]`, then `right[i] = right[i + 1] + 1`; otherwise it remains 1.

Start the answer with `max(left)`, which covers the option of making no replacement.

### Try replacing each index

Imagine index `i` is the one position we are allowed to change.

Let:

- `a = left[i - 1]` (the run immediately to its left, or 0 if there is no left side).
- `b = right[i + 1]` (the run immediately to its right, or 0 if there is no right side).

If both sides exist, they can be joined through the replacement when:

```text
nums[i - 1] <= nums[i + 1]
```

This is a **non-decreasing** condition, so equality is valid. We can choose a replacement value between the two neighbours, and the joined length is `a + 1 + b`.

If `nums[i - 1] > nums[i + 1]`, one replacement cannot make both boundaries non-decreasing at once. We can still extend either side through the replaced position, so consider `a + 1` and `b + 1`.

At an array boundary, the missing side has length zero. This also handles replacing the first or last element.

### Worked example

For `[1, 2, 3, 1, 5]`, the DP arrays are:

```text
nums  = [1, 2, 3, 1, 5]
left  = [1, 2, 3, 1, 2]
right = [3, 2, 1, 2, 1]
```

Replace index 3:

- `a = left[2] = 3`, representing `[1, 2, 3]`.
- `b = right[4] = 1`, representing `[5]`.
- The neighbours satisfy `nums[2] <= nums[4]`, i.e. `3 <= 5`.
- The best joined length is `3 + 1 + 1 = 5`.

### Complexity

- **Time:** `O(n)` — two DP passes and one pass over replacement positions.
- **Extra space:** `O(n)` — the `left` and `right` arrays.

Implementations: `Solution-Python3-DP.py`, `Solution-Java.java`, and `Solution-Rust.rs`.

---

## Approach 2 — Segment-based, O(1) auxiliary space

The same idea can be expressed using maximal non-decreasing runs instead of storing every DP value.

Scan each maximal non-decreasing segment:

- `prev`: length of the previous segment.
- `curr`: length of the current segment.
- `l`: first index of the current segment.

A single segment can always be extended by at most one using the replacement, so consider `curr + 1`, capped at `n`.

To merge the previous and current segments, we can repair one of the two elements at the drop between them:

1. Replace the last element of the previous segment. This is possible when the previous segment has length 1, the current segment has length 1, or `nums[l - 2] <= nums[l]`.
2. Replace the first element of the current segment. This is possible when the previous segment has length 1, the current segment has length 1, or `nums[l - 1] <= nums[l + 1]`.

If either repair is possible, consider `prev + curr`: the replaced boundary element is already included in one of those two segment lengths, so it must **not** be counted a second time.

The length-one checks also protect the boundary accesses: when a segment has length one, there is no outside neighbour on that side to check.

### Complexity

- **Time:** `O(n)` — every element is visited a constant number of times.
- **Extra space:** `O(1)` — only a few counters are maintained.

Implementations: `Solution-Python3-O1.py`, `Solution-Java-O1.java`, and `Solution-Rust-O1.rs`.

---

## Which implementation should I use?

| Approach | Time | Extra space | Main idea |
|---|---:|---:|---|
| Prefix + suffix DP | O(n) | O(n) | Store the best run on both sides of every index |
| Segment-based | O(n) | O(1) | Store lengths of only adjacent maximal runs |

Both approaches are linear-time. The DP version is often easier to understand and verify; the segment version saves auxiliary memory.

## Files

- `Solution-Python3-DP.py` — prefix/suffix DP
- `Solution-Python3-O1.py` — segment-based constant-space approach
- `Solution-Java.java` and `Solution-Rust.rs` — prefix/suffix DP
- `Solution-Java-O1.java` and `Solution-Rust-O1.rs` — segment-based approach
