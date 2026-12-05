# 3561. Resulting String After Adjacent Removals

**Date:** 05-12-2026  
**Difficulty:** Medium  
**Topics:** String, Stack, Simulation

## Problem in simple words

We are given a string containing only lowercase English letters. Repeatedly find the **leftmost adjacent pair** whose letters are next to each other in the alphabet, in either order, and remove both letters.

The alphabet is circular, so `a` and `z` are also considered consecutive.

Continue until no removable adjacent pair remains. Return the remaining string.

## 1. Understanding the alphabet

The lowercase English alphabet contains 26 letters. We can map each letter to a number from 0 to 25:

| Letter | Value |
|---|---:|
| a | 0 |
| b | 1 |
| c | 2 |
| ... | ... |
| y | 24 |
| z | 25 |

For two letters with numeric values `x` and `y`, they are consecutive when:

```
abs(x - y) == 1
or
abs(x - y) == 25
```

The difference of 25 handles the circular boundary: `a` and `z`.

We do not actually need to convert every character and store its numeric value. We can compare the character codes directly.

## 2. Initial / straightforward approach

A direct simulation could repeatedly scan the current string from left to right, remove the first valid adjacent pair, and restart the scan.

This follows the problem statement literally, but removing characters and repeatedly scanning the changing string can take **O(n²)** time in the worst case.

For a string of length up to 100,000, repeatedly rescanning is unnecessarily expensive.

## 3. Optimal approach: Stack

A stack is useful because we only need to compare the current character with the most recently surviving character.

Process the string from left to right:

1. If the stack is empty, push the current character.
2. Otherwise, compare the current character with the stack's top.
3. If their character-code difference is 1 or 25, they are consecutive. Pop the stack top and do not push the current character. Both characters are removed.
4. If they are not consecutive, push the current character.
5. After processing all characters, the stack contains the resulting string.

### Why does this handle newly adjacent characters?

Suppose the stack contains `a` and `d`, and the next character is `c`.

- `d` and `c` are consecutive, so both disappear.
- Popping `d` exposes `a` as the new stack top.
- The next input character is compared with `a`.

The stack therefore keeps the surviving prefix reduced. We never need to move characters or restart a scan.

## 4. Dry run

Input: `s = "adcb"`

| Current character | Comparison | Action | Stack after action |
|---|---|---|---|
| a | Stack empty | Push a | a |
| d | `abs(d-a) = 3` | Push d | ad |
| c | `abs(c-d) = 1` | Remove d and c | a |
| b | `abs(b-a) = 1` | Remove a and b | empty |

Result: `""`

### Circular boundary example

Input: `s = "zadb"`

- `z` and `a` differ by 25, so they are removed.
- `d` and `b` differ by 2, so neither is removed.

Result: `"db"`

## 5. Complexity analysis

Let `n` be the length of the input string.

- **Time: O(n).** Each character is pushed at most once and popped at most once. Every stack comparison takes constant time.
- **Auxiliary space: O(n).** In the worst case, no pair is removable and the stack stores all characters.

## 6. Important implementation details

- The comparison must be made against the **top of the stack**, not merely the previous character in the original input. Earlier removals can make non-neighboring original characters adjacent.
- When a pair is found, remove the stack top and skip pushing the current character. This removes both characters.
- Check both differences: 1 and 25.
- The final stack is already in the correct left-to-right order, so joining it produces the answer.

## 7. Language notes

### Python
- `ord(char)` returns the character's Unicode code point.
- A Python list can be used as a stack with `append()` and `pop()`.
- `stack[-1]` accesses the top element.
- `"".join(stack)` creates the resulting string.

### Java
- A character's numeric value can be used directly in subtraction.
- A `char[]` plus a `size` variable works as a compact stack.
- Decrementing `size` removes the top logically; no shifting is required.
- `new String(stack, 0, size)` creates a string from the surviving prefix.

### Rust practice
- `s.as_bytes()` gives byte values. This is safe for this problem because the input contains only lowercase English letters, which are single-byte ASCII characters.
- `Vec<u8>` can act as a stack with `push()`, `pop()`, and `last()`.
- `u8::abs_diff()` calculates the non-negative difference between two byte values.
- `String::from_utf8(stack)` converts the remaining lowercase ASCII bytes back into a string.

## Final takeaway

The central insight is to maintain a **reduced prefix** using a stack. Every new character can only interact with the most recent surviving character. The circular alphabet adds one extra valid difference, 25, alongside the ordinary difference of 1.
