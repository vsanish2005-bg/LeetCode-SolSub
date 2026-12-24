# 319. Bulb Switcher

**Date:** 24-12-2026  
**Difficulty:** Medium  
**Topics:** Math, Number Theory  
**Optimized complexity:** O(1) time, O(1) auxiliary space (fixed-width integer square root)

## 1. Problem

There are `n` bulbs, initially OFF. In round `i`, we toggle every bulb whose position is divisible by `i`. After all `n` rounds, return the number of bulbs that remain ON.

Problem: [LeetCode 319. Bulb Switcher](https://leetcode.com/problems/bulb-switcher/)

## 2. Basic idea: Count the toggles

A bulb at position `x` is toggled once for every positive divisor of `x`.

- An even number of toggles leaves the bulb OFF.
- An odd number of toggles leaves the bulb ON.

So the problem becomes:

**Which positive integers have an odd number of factors?**

## 3. Brute force approach: Simulate every round

We can create an array representing the bulbs. For each round `i`, toggle positions `i, 2i, 3i, ...`.

```python
def bulbSwitch(n: int) -> int:
    bulbs = [0] * (n + 1)

    for i in range(1, n + 1):
        for j in range(i, n + 1, i):
            bulbs[j] ^= 1

    return sum(bulbs)
```

- Time: O(n log n), because the total number of toggles is approximately n(1 + 1/2 + ... + 1/n).
- Extra space: O(n) for the bulb array.

**Disadvantages**
- Performs every toggle even though we only need the final count.
- Uses an array proportional to the input size.
- Too slow for the large constraints of this problem.

## 4. Mathematical observation: Factor pairs

Every positive divisor of a number `x` can be paired with another divisor:

`a * b = x`

For example, the factors of 12 are:

`1, 2, 3, 4, 6, 12`

They form pairs:

`(1, 12), (2, 6), (3, 4)`

Every pair contributes exactly two factors. Therefore, a number that is not a perfect square has an even number of factors.

A perfect square has one special pair in which both factors are equal.

For 16:

`(1, 16), (2, 8), (4, 4)`

The square root, 4, pairs with itself. It is counted only once, so the total number of factors is odd.

Therefore:

- Non-perfect squares have an even number of factors and their bulbs end OFF.
- Perfect squares have an odd number of factors and their bulbs end ON.

**Only perfect-square positions remain ON.**

## 5. Optimal mathematical approach

The perfect squares within the range from 1 through `n` are:

`1², 2², 3², ..., k²`

The largest valid square satisfies:

`k² <= n`

Thus:

`k = floor(sqrt(n))`

The answer is simply:

`floor(sqrt(n))`

No simulation, factor counting, or array is required.

### Dry run: n = 15

The perfect squares not exceeding 15 are:

`1, 4, 9`

There are 3 such squares.

`floor(sqrt(15)) = 3`

**Output: 3**

### Another example: n = 16

The perfect squares are:

`1, 4, 9, 16`

`floor(sqrt(16)) = 4`

**Output: 4**

## 6. Optimized implementations

### Java

```java
class Solution {
    public int bulbSwitch(int n) {
        return (int) Math.sqrt(n);
    }
}
```

### Rust

```rust
impl Solution {
    pub fn bulb_switch(n: i32) -> i32 {
        (n as f64).sqrt() as i32
    }
}
```

Both implementations use the square-root operation and truncate to the integer part. This is safe for the problem's 32-bit non-negative integer constraint.

## 7. Complexity analysis

| Approach | Time | Auxiliary space |
|---|---:|---:|
| Round-by-round simulation | O(n log n) | O(n) |
| Mathematical square root | O(1) | O(1) |

The O(1) time classification assumes the fixed-width integer input and a hardware/library square-root operation.

## 8. Key takeaway

This problem demonstrates how a small simulation can reveal a mathematical pattern.

1. Observe that each bulb is toggled once per divisor.
2. Pair factors to determine whether the divisor count is odd or even.
3. Notice that only perfect squares have an unpaired factor: their square root.
4. Count the perfect squares up to `n` using the integer part of the square root.

**Pattern to remember:** When a problem involves factors and asks about odd/even divisor counts, look for perfect squares.
