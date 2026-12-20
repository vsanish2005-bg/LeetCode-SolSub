# 3872. Longest Arithmetic Sequence After Changing at Most One Element

**Date:** 17-12-2026 | **Difficulty:** Medium

[LeetCode Problem](https://leetcode.com/problems/longest-arithmetic-sequence-after-changing-at-most-one-element/)

## Files

1. [Python3 optimal solution](./Solution-Python3-O1.py)
2. [Java optimal solution](./Solution-Java-O1.java)
3. [Rust optimal solution](./Solution-Rust-O1.rs)
4. [Progressive explanation: Brute Force to Optimal](./explanation.md)

## Approach

Prefix/suffix preprocessing and enumeration of the replaced index. The replacement value is forced by the midpoint of its neighbors. We check whether the left run, right run, or both can be extended.

- **Time complexity:** O(n)
- **Space complexity:** O(n)
