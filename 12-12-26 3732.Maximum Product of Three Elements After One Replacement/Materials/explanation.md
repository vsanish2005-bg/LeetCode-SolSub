# 3732. Maximum Product of Three Elements After One Replacement

**Date:** 12-12-26  
**Difficulty:** Medium  
**Topics:** Array, Greedy, Math  
**Problem:** https://leetcode.com/problems/maximum-product-of-three-elements-after-one-replacement/

## Problem understanding

We are given an integer array `nums`. We must replace exactly one element with an integer in the range `[-100000, 100000]`, then maximize the product of three elements at distinct indices.

The replacement can be positive or negative, and this freedom is the key to the solution.

## Key observation

Choose any two original elements, `a` and `b`. We can use the replacement as the third selected element, choosing either `100000` or `-100000` so that the final product is non-negative.

Thus, the best product for this pair is:

```text
abs(a) * abs(b) * 100000
```

Therefore, we only need the **two largest absolute values** in the original array. We do not need to track their signs separately.

## Why this is optimal

Let `A` and `B` be the two largest absolute values in the array, and let `M = 100000`.

- If the selected triple includes the replaced element, the other two values have absolute product at most `A * B`, and the replacement's absolute value is at most `M`.
- If the selected triple does not include the replaced element, all three values are original values. Their absolute product cannot exceed `M * A * B`, since every original value is within the allowed replacement range.

So no result can exceed `A * B * M`. We can achieve this bound by selecting the two largest-absolute-value elements and using a third index for the replacement, choosing its sign to make the product non-negative. The array has at least three elements, so a third index exists.

Hence:

```text
Answer = largest_absolute_value
       * second_largest_absolute_value
       * 100000
```

## One-pass approach

Maintain two variables:

- `first`: largest absolute value seen so far.
- `second`: second-largest absolute value seen so far.

For each number:

1. Calculate its absolute value.
2. If it is greater than or equal to `first`, move `first` into `second` and update `first`.
3. Otherwise, if it is greater than `second`, update `second`.

Finally, return `first * second * 100000`.

Using `>=` in the first comparison correctly handles duplicate maximum absolute values.

## Example

```text
nums = [-5, 7, 0]
absolute values = [5, 7, 0]
first = 7
second = 5
```

Replace the zero with `-100000`:

```text
(-5) * 7 * (-100000) = 3500000
```

Output: `3500000`.

## Zero edge case

For `nums = [0, 10, 0]`, the two largest absolute values are `10` and `0`. The formula gives zero. At least one zero remains in every possible selected triple after only one replacement, so a positive product is impossible.

## Complexity analysis

For an array of length `n`:

- **Time complexity: O(n)** — one traversal.
- **Auxiliary space complexity: O(1)** — only two variables are maintained.

Sorting and two pointers are unnecessary.

## Final takeaway

The replacement operation lets us choose the sign and maximum magnitude of the third element. So we only need to find the two largest absolute values in one pass and multiply them by `100000`.
