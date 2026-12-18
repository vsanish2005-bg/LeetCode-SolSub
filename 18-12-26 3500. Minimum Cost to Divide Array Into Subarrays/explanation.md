# 3500. Minimum Cost to Divide Array Into Subarrays

**Date:** 18-12-2026  
**Difficulty:** Hard  
**Topics:** Dynamic Programming, Prefix Sums, Convex Hull Trick, Monotonic Queue  
**Optimized complexity:** O(n) time and O(n) space

## 1. Problem Statement

Given arrays `nums` and `cost` of equal length and an integer `k`, divide `nums` into contiguous, non-empty subarrays. If the t-th subarray is `nums[l..r]`, its cost is:

`(nums[0] + ... + nums[r] + k * t) * (cost[l] + ... + cost[r])`

Here t is 1-indexed. Minimize the sum of the costs of all subarrays.

Example:

```text
nums = [3, 1, 4]
cost = [4, 6, 6]
k = 1
Output = 110
```

An optimal split is `[3, 1] | [4]`: the first batch costs (3+1+1)*10 = 50, and the second costs (3+1+4+2)*6 = 60. Total = 110.

## 2. Everyday Intuition

Imagine splitting a line of goods into consecutive delivery batches. Each item has a handling value (`cost[i]`), while `nums` contributes to an accumulated quantity measured from the beginning of the line. Every new batch adds a fixed penalty `k` multiplied by its batch number.

The tricky detail: a batch ending at index r uses the accumulated `nums` sum from index 0 through r, even if that batch begins later. So a cut changes the batch numbering and affects the total globally.

## 3. Brute Force: Try Every Division

There are n-1 gaps between adjacent elements. Each gap is either cut or not cut, giving 2^(n-1) possible divisions. Evaluating every division is exponential and infeasible.

Prefix sums can make each chosen batch cost O(1), but cannot fix the exponential number of partitions.

## 4. Prefix Sums

Define:

- S[i] = sum of nums[0..i-1]
- C[i] = sum of cost[0..i-1]
- S[0] = C[0] = 0

A batch covering indices [j, i-1], when it is batch t, costs:

`(S[i] + k*t) * (C[i] - C[j])`

## 5. Key Observation: Charge the Penalty at Batch Starts

The extra term for batch t is:

`k * t * (C[i] - C[j])`

Every cost element in batch t has been included in the suffix of each of the first t batch starts. Therefore, instead of charging k times the batch number when a batch ends, charge each batch start j:

`k * (C[n] - C[j])`

Across all selected batch starts, this counts each cost element exactly once for every batch that precedes or contains it. This removes the need to store the number of batches as a separate DP dimension.

## 6. One-Dimensional DP

Let dp[i] be the minimum transformed cost to partition the first i elements.

Base case: dp[0] = 0.

If the last subarray starts at j and ends at i-1, its contribution is:

`S[i] * (C[i] - C[j]) + k * (C[n] - C[j])`

Thus:

`dp[i] = min over 0 <= j < i of { dp[j] + S[i]*(C[i]-C[j]) + k*(C[n]-C[j]) }`

This is correct but takes O(n^2), since each i checks every previous cut j.

## 7. Rearrange the Transition

Expand and collect terms independent of j:

`dp[i] = S[i]*C[i] + k*C[n] + min_j { dp[j] - (S[i]+k)*C[j] }`

Associate each previous state j with a point:

`P[j] = (C[j], dp[j])`

For the current i, query slope m = S[i] + k. We need the point minimizing:

`y[j] - m*x[j]`

This is a lower convex hull query: only points on the lower hull can be optimal. We have transformed the quadratic DP into a Convex Hull Trick problem.

## 8. Why a Monotonic Queue Works

The constraints have positive nums[i] and cost[i]. Therefore:

- C[j] strictly increases as j increases.
- Query slopes S[i] + k strictly increase as i increases.

Both the point x-coordinates and query slopes are monotonic. This allows a simple deque/array hull.

### 8.1 Remove obsolete candidates from the front

Let a and b be the first two hull indices. b is at least as good as a when:

`dp[b] - m*C[b] <= dp[a] - m*C[a]`

Rearrange:

`dp[b] - dp[a] <= m * (C[b] - C[a])`

If true, remove a. Since future query slopes only increase and C[b] > C[a], a cannot become optimal again.

### 8.2 Remove redundant points from the back

Let a and b be the last two hull points and i the new point. For the lower hull, if the slope from a to b is at least the slope from b to i, b is redundant:

`(dp[b]-dp[a])/(C[b]-C[a]) >= (dp[i]-dp[b])/(C[i]-C[b])`

All denominators are positive, so cross multiplication avoids floating-point division:

`(dp[b]-dp[a])*(C[i]-C[b]) >= (dp[i]-dp[b])*(C[b]-C[a])`

Remove b while this condition holds, then append i.

## 9. Algorithm

1. Build prefix sums S and C.
2. Initialize dp[0] = 0 and put index 0 into the hull.
3. For each i from 1 to n:
   - Set m = S[i] + k.
   - Pop obsolete candidates from the front.
   - Use the front candidate j to calculate dp[i].
   - Pop redundant points from the back using cross multiplication.
   - Insert i.
4. Return dp[n].

## 10. Complexity

- Prefix sums: O(n)
- All DP queries: O(n) total
- All hull insertions/removals: O(n) total
- **Time: O(n)**
- **Auxiliary space: O(n)**

Each index enters the hull once and can be removed at most once from either end.

## 11. Edge Cases and Implementation Notes

- A one-element input is handled by the initial hull point.
- Every possible last cut is represented by a DP candidate.
- Java and Rust use 64-bit integers for prefix sums, DP values, and cross products.
- Non-strict comparisons handle equal-slope/redundant points.
- The monotonic queue optimization depends on the problem's positive nums and cost constraints. If values could be negative, this exact queue approach would not necessarily apply.

## 12. Implementations

- [Java optimized solution](./Solution-Java-O1.java)
- [Python3 optimized solution](./Solution-Python3-O1.py)
- [Rust optimized solution](./Solution-Rust-O1.rs)
