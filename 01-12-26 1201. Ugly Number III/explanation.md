# 1201. Ugly Number III

**Date:** 01-12-2026  
**Techniques:** Binary Search on Answer · Inclusion-Exclusion · GCD/LCM · Overflow-safe arithmetic

## Problem idea

An ugly number here is a positive integer divisible by at least one of `a`, `b`, or `c`. Return the `n`th such number in increasing order.

For `n = 10, a = 2, b = 3, c = 5`, the qualifying values begin:
`2, 3, 4, 5, 6, 8, 9, 10, 12, 14`. Answer: **14**.

## 1. Why not generate all multiples?

Generating and sorting multiples can require O(n) memory and O(n log n) time. Since n can be as large as 10^9, that is infeasible.

Instead, count how many qualifying values are at most a candidate x. This count can be computed in constant time.

## 2. Count multiples

The number of positive multiples of `a` not exceeding `x` is `x // a`.

Adding the counts for a, b, and c double-counts values divisible by more than one divisor. Inclusion-exclusion corrects this.

A value divisible by both a and b is a multiple of LCM(a,b). Therefore:

```
F(x) = x//a + x//b + x//c
       - x//lcm(a,b) - x//lcm(a,c) - x//lcm(b,c)
       + x//lcm(a,b,c)
```

Pairwise overlaps are subtracted; the triple overlap is added back once.

### Check the count

For a=2, b=3, c=5 and x=10:

- Individual counts: 5 + 3 + 2
- Pairwise overlaps: 1 + 1 + 0
- Triple overlap: 0

So `F(10) = 5 + 3 + 2 - 1 - 1 - 0 + 0 = 8`.

The eight values are `2, 3, 4, 5, 6, 8, 9, 10`.

## 3. Binary search on the answer

We need the smallest x such that `F(x) >= n`.

F(x) is monotonically non-decreasing: increasing x never removes a previously counted number. Therefore binary search applies.

Bounds:

- `low = 1`
- `high = n * min(a,b,c)`

The upper bound is valid because the first n multiples of the smallest divisor are all qualifying numbers.

Use lower-bound binary search:

```python
while low < high:
    mid = low + (high - low) // 2
    if F(mid) >= n:
        high = mid
    else:
        low = mid + 1
return low
```

If the count is already at least n, the answer may be mid or smaller, so move the upper bound left. Otherwise, move the lower bound right.

For the example, `F(10)=8`, `F(12)=9`, and `F(14)=10`; hence the smallest valid x is 14.

## 4. Capped LCM

The search upper bound can reach 10^18. An LCM may be larger than this bound, but its contribution is always zero because every midpoint is at most high.

Thus, if an LCM exceeds high, store `high + 1` instead. For every searched x, `x // (high+1) = 0`, exactly like division by the true larger LCM.

Use:

```
lcm(a,b) = (a / gcd(a,b)) * b
```

Before multiplying, check whether `reduced > limit // b`. If true, return the sentinel. This prevents overflow in Java.

The triple LCM can be obtained as `lcm(lcm(a,b),c)`; the sentinel remains safe because any capped value already exceeds the search limit.

## 5. Complexity

Let `H = n * min(a,b,c)` and `M = max(a,b,c)`.

- GCD/LCM preprocessing: O(log M)
- One count evaluation: O(1)
- Binary search: O(log H)
- Auxiliary space: O(1)

Total time: **O(log M + log H)**. Auxiliary space: **O(1)**.

## 6. Implementation notes

- Python uses `math.gcd` and integer `//` division.
- Java uses `long` for bounds, midpoints, LCMs, and the count. Cast before multiplying to avoid int overflow.
- The final answer fits the required int return type under the problem constraints.
- LCMs are calculated once, outside the binary-search loop.

## Key takeaway

Transform “find the nth qualifying number” into “count qualifying numbers up to x”, then binary-search for the first x whose count reaches n. Inclusion-exclusion handles duplicates; capped LCM keeps arithmetic safe.
