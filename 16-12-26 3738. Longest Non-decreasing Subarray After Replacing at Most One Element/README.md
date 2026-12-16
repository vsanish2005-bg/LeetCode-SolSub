# 3738. Longest Non-decreasing Subarray After Replacing at Most One Element

**Date:** 16-12-2026  
**Difficulty:** Medium  
**Topics:** Array, Dynamic Programming, Two Pointers

[LeetCode Problem](https://leetcode.com/problems/longest-non-decreasing-subarray-after-replacing-at-most-one-element/)

## Approaches

### 1. Prefix + Suffix DP
- `left[i]`: longest non-decreasing subarray ending at index `i`.
- `right[i]`: longest non-decreasing subarray starting at index `i`.
- Try each index as the replaced position. Merge both sides when `nums[i-1] <= nums[i+1]`.

**Complexity:** O(n) time, O(n) auxiliary space.

### 2. Maximal Segments
Scan maximal non-decreasing segments and retain only the previous segment length. Check whether one boundary replacement can merge two adjacent segments.

**Complexity:** O(n) time, O(1) auxiliary space.

Both files contain LeetCode Python3 submissions.
