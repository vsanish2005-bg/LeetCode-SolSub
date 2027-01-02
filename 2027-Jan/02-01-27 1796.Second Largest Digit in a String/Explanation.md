# 1796. Second Largest Digit in a String

**Problem:** [LeetCode – Second Largest Digit in a String](https://leetcode.com/problems/second-largest-digit-in-a-string/)

## Approach: One-Pass Tracking

We need the second-largest **distinct** digit present in the string. We can solve this in one traversal by maintaining two values:

- `first_max`: the largest digit seen so far.
- `second_max`: the second-largest distinct digit seen so far.

Both are initialized to `-1`, which is also the required result when no second distinct digit exists.

## Algorithm

1. Traverse each character in the string.
2. Ignore characters that are not digits.
3. Convert a digit character to its integer value.
4. If the digit is greater than `first_max`, move the old `first_max` into `second_max`, then update `first_max`.
5. Otherwise, if the digit is strictly between `second_max` and `first_max), update `second_max`.
6. Return `second_max`.

The strict comparison prevents duplicate occurrences of the largest digit from being treated as the second-largest distinct digit.

## Example

For `s = "dfa12321afd"`, the distinct digits are `1, 2, 3`.

- After processing the digits, `first_max = 3`.
- `second_max = 2`.

Therefore, the answer is `2`.

## Complexity Analysis

- **Time:** `O(n)` — each character is visited once.
- **Space:** `O(1)` — only two tracking variables are used.

## Key Takeaway

This is a one-pass maximum-tracking pattern. When a new maximum appears, the previous maximum automatically becomes the second maximum. Keeping the values distinct is essential.
