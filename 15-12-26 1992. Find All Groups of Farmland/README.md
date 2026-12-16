# 1992. Find All Groups of Farmland

**Solved on:** 15.12.26

LeetCode: https://leetcode.com/problems/find-all-groups-of-farmland/

## Solutions
- [Java](./Solution-Java.java)
- [Python3](./Solution-Python3.py)
- [Rust](./Solution-Rust.rs)
- [Approach and explanation](./Materials/explanation.md)

**Approach:** Grid traversal using the rectangular farmland guarantee. Identify each rectangle's top-left corner, then find its bottom and right boundaries.

**Complexity:** O(m × n) time and O(1) auxiliary space, excluding the output.
