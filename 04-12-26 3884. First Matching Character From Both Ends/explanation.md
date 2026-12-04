# 3884. First Matching Character From Both Ends

**Date:** 04-12-2026  
**Difficulty:** Easy  
**Topics:** Strings, Two Pointers

## Problem

Given a lowercase English string `s` of length `n`, return the smallest index `i` such that `s[i] == s[n - i - 1]`. Return `-1` if no such index exists.

## 1. Initial thought process: direct scan

Check each index from left to right and compare it with its mirrored position:

```python
for i in range(len(s)):
    if s[i] == s[len(s) - 1 - i]:
        return i
return -1
```

This is O(n) time and O(1) auxiliary space. Because indices are checked in increasing order, the first match is already the smallest index. A `min()` call is unnecessary.

## 2. Two-pointer approach

Start with `left = 0` and `right = n - 1`. Compare the characters at those positions. If they match, return `left`. Otherwise, move inward by incrementing `left` and decrementing `right`.

Continue while `left <= right`. The equality case is important: for an odd-length string, the pointers meet at the middle character.

## 3. Key observation: odd-length strings always match

For odd `n`, the pointers eventually meet at `left = right = n // 2`. Both positions refer to the same character, so they must match.

Therefore:
- Every odd-length string has a valid answer.
- The matching index is found no later than the middle.
- An even-length string may have no matching mirrored pair and return `-1`.

## 4. Walkthrough

Input: `s = "abcacbd"`

| left | right | Compared | Result |
|---:|---:|---|---|
| 0 | 6 | a and d | Different |
| 1 | 5 | b and b | Match |

Return `1`.

Input: `s = "abc"`

| left | right | Compared | Result |
|---:|---:|---|---|
| 0 | 2 | a and c | Different |
| 1 | 1 | b and b | Match |

Return `1`.

Input: `s = "abcdab"`

The mirrored pairs are a/b, b/a, and c/d. None match, so the pointers cross and the answer is `-1`.

## 5. Complexity

- **Time:** O(n). At most half the mirrored pairs are checked.
- **Auxiliary space:** O(1). Only pointer variables are used.

The direct scan and two-pointer solution are both O(n). The two-pointer version makes the symmetry explicit.

## 6. Language basics used

### Python 3
- `def` declares a function or method.
- `s: str` is a type annotation for the parameter.
- `-> int` indicates the return type.
- Variables such as `left` and `right` are assigned without an explicit type declaration.
- `s[index]` accesses a character.

### Java
- `public int firstMatchingIndex(String s)` declares a method.
- `int` is the return type and is also used for the pointer variables.
- `String s` declares the parameter and its type.
- `s.length()` gets the string length.
- `s.charAt(index)` accesses a character.

### Rust
- `pub fn first_matching_index(s: String) -> i32` declares a public function that takes an owned `String` and returns a 32-bit signed integer.
- `let` declares a variable; `mut` makes it mutable.
- `usize` is the unsigned integer type commonly used for indexing.
- Rust strings cannot be indexed directly with `s[index]`. The input is guaranteed to contain lowercase English letters, so `as_bytes()` provides byte indices that correspond to these characters.
- `left as i32` converts the index to the required return type.
- The problem guarantees a non-empty string, so initializing `right` to `chars.len() - 1` is safe.

## Final takeaway

Compare mirrored characters while moving two pointers inward. Return the first matching left index. Odd-length strings always match at or before the center; even-length strings may return `-1`.
