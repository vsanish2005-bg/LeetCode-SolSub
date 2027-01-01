# 278. First Bad Version

**Problem:** [LeetCode – First Bad Version](https://leetcode.com/problems/first-bad-version/)

## Approach: Binary Search on the Boundary

The versions are ordered so that every version before the first bad version is good, and every version from the first bad version onward is bad.

This creates a monotonic sequence:

`Good, Good, ..., Bad, Bad, ...`

Instead of searching for an exact value, we search for the **first version that satisfies `isBadVersion(version) == true`**.

## Algorithm

1. Initialize `left = 1` and `right = n`.
2. While `left < right`, calculate the middle version:
   `mid = left + (right - left) // 2`.
3. If `isBadVersion(mid)` is true, the first bad version is at `mid` or somewhere to its left. Set `right = mid`.
4. Otherwise, `mid` is good, so the first bad version must be to its right. Set `left = mid + 1`.
5. When `left == right`, that position is the first bad version. Return it.

We keep `mid` in the search range when it is bad because it may itself be the answer.

## Complexity Analysis

- **Time:** (O(\log n)) — the search interval is approximately halved in every iteration.
- **Space:** (O(1)) — only a constant number of variables are used.

## Key Takeaway

This is a **boundary binary search** pattern. The important distinction from ordinary binary search is that we are finding the first `true` in a monotonic Boolean sequence, not an exact target.
