# 2104. Sum of Subarray Ranges

**Date:** 20-12-2026  
**Difficulty:** Medium  
**Topics:** Array, Stack, Monotonic Stack  
**Optimized complexity:** O(n) time, O(n) auxiliary space

## 1. Problem

For every non-empty contiguous subarray, calculate its range:

`maximum - minimum`

Return the sum of these ranges.

Example: `nums = [1, 2, 3]` gives ranges `0, 0, 0, 1, 1, 2`, so the answer is `4`.

## 2. Everyday analogy

Imagine every consecutive group of people in a line. For each group, find the tallest and shortest person, calculate their height difference, and add all those differences.

## 3. Brute force

Fix each starting index and extend the ending index. Maintain the current minimum and maximum as the subarray grows, then add `current_max - current_min`.

There are n(n+1)/2 subarrays, and each extension updates the extrema in O(1).

- Time: O(n²)
- Extra space: O(1)

## 4. Split the problem

For every subarray:

`range = maximum - minimum`

Therefore:

`answer = sum(all subarray maximums) - sum(all subarray minimums)`

We can calculate these two totals independently, reusing one monotonic stack sequentially.

## 5. Contribution counting

Instead of visiting every subarray, calculate how many subarrays use index i as their maximum (or minimum).

Let:
- L = nearest valid boundary index to the left of i.
- R = nearest valid boundary index to the right of i.

The number of subarrays in which i is the selected extremum is:

`(i - L) * (R - i)`

There are `i-L` choices for the starting position and `R-i` choices for the ending position. Each pair creates one subarray containing i and staying within its boundaries.

Contribution of index i:

`nums[i] * (i - L) * (R - i)`

Sum these contributions once for maximums and once for minimums, then subtract.

## 6. Monotonic-stack boundaries

A monotonic stack keeps candidate values in sorted order. When a new value makes older candidates impossible as the nearest boundary, pop them. Each index is pushed once and popped at most once per pass.

**For maximum contributions**
- Previous strictly greater: scan left to right; pop while `nums[stack[-1]] <= nums[i]`.
- Next greater-or-equal: scan right to left; pop while `nums[stack[-1]] < nums[i]`.

**For minimum contributions**
- Previous strictly smaller: scan left to right; pop while `nums[stack[-1]] >= nums[i]`.
- Next smaller-or-equal: scan right to left; pop while `nums[stack[-1]] > nums[i]`.

One side is strict and the other non-strict. This tie-breaking ensures duplicate values do not cause a subarray to be counted more than once.

## 7. Why reuse one stack twice?

We do not need maximum and minimum stacks simultaneously:
1. Use the stack for the two maximum-boundary passes and calculate the maximum total.
2. Clear/reuse it for the two minimum-boundary passes and calculate the minimum total.

This is exactly the same stack storage reused for two separate calculations.

## 8. Complexity

There are four linear boundary passes and two linear contribution sums.

- Time: O(n)
- Auxiliary space: O(n)

Each index is pushed once and popped at most once in each pass, so all stack operations are O(n) in total.

## 9. Edge cases

- One element: its only range is 0.
- All equal values: every range is 0; correct strict/non-strict tie handling matters.
- Increasing/decreasing arrays: boundaries may frequently be the array edges.
- Negative values: the method still works.
- Large values: use 64-bit accumulation to avoid overflow.

## 10. Optimized implementations

- Python3: `Solution-Python3-O1.py`
- Java: `Solution-Java-O1.java`
- Rust: `Solution-Rust-O1.rs`

All implementations reuse one stack sequentially for maximum and minimum calculations.
