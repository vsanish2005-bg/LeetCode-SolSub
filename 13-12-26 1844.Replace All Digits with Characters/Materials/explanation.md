# 1844. Replace All Digits with Characters

**Date:** 13-12-26  
**Difficulty:** Easy  
**Topics:** String, Simulation  
**Problem:** https://leetcode.com/problems/replace-all-digits-with-characters/

## Problem understanding

We are given a string containing lowercase English letters and digits in alternating positions:

- Even indices contain letters.
- Odd indices contain digits.

For every digit at index `i`, replace it with the letter obtained by shifting the previous character `s[i - 1]` forward by the numeric value of that digit.

The problem guarantees that the shifted character does not go beyond `'z'`.

## Key observation

We only need to process the odd indices because the input guarantees that every odd index contains a digit and every even index contains a letter.

Therefore, the loop starts at index `1` and advances by `2`:

```text
1, 3, 5, 7, ...
```

For every such index:

1. Read the previous character at `i - 1`.
2. Convert the current digit character into its integer value.
3. Add the digit value to the previous character's character code.
4. Convert the resulting code back into a character.

No modulo operation is required because the problem guarantees that the result never exceeds `'z'`.

## Example walkthrough

Input: `"a1c1e1"`

| Index | Original | Operation | Result |
|---:|:---:|---|:---:|
| 0 | a | Keep | a |
| 1 | 1 | a + 1 | b |
| 2 | c | Keep | c |
| 3 | 1 | c + 1 | d |
| 4 | e | Keep | e |
| 5 | 1 | e + 1 | f |

Output: `"abcdef"`

## Approach and language notes

### Python 3

Python strings are immutable, so convert the string into a mutable list of characters.

- `list(s)` creates the character list.
- `ord()` converts a character into its Unicode code point.
- `int()` converts the digit character into an integer.
- `chr()` converts the resulting code point back into a character.
- `''.join(arr)` builds the final string.

### Java

Java strings are immutable, so convert the input into a character array using `toCharArray()`.

```java
arr[i] = (char) (arr[i - 1] + (arr[i] - '0'));
```

- `arr[i] - '0'` converts the digit character into its numeric value (for example, `'7' - '0' = 7`).
- Java promotes `char` operands to `int` during arithmetic.
- The addition produces an `int`, so `(char)` explicitly converts it back into a character.
- `new String(arr)` creates the resulting string.

### Rust

Rust strings use UTF-8 encoding and do not support ordinary integer indexing. Convert the string into a mutable vector of characters:

```rust
let mut chars: Vec<char> = s.chars().collect();
```

- `let` declares a variable; `mut` allows the vector to be modified.
- `chars()` returns an iterator over Unicode characters.
- `collect()` gathers iterator items into the requested collection, here `Vec<char>`.
- `len()` returns the vector's number of elements.
- `step_by(2)` advances the index iterator by two positions.
- `to_digit(10)` converts a decimal digit character into an integer wrapped in `Option`.
- `unwrap()` extracts the value from `Some(value)`. It panics on `None`; the problem guarantees the processed characters are digits.
- `as u8` and `as char` perform the character-code conversions used for this restricted lowercase-English input.
- `into_iter().collect()` consumes the vector and collects its characters into the returned `String`.

The Rust character arithmetic is safe here because the input contains lowercase English letters, the shift is a decimal digit, and the problem guarantees that the result does not exceed `'z'`.

## Why no extra condition is needed

The input format guarantees the alternating pattern: even indices contain letters and odd indices contain digits. Iterating from index `1` with a step of `2` visits every digit position directly.

## Complexity analysis

Let `n` be the length of the input string.

- **Time complexity: O(n)** — converting the input to a mutable character collection takes linear time, and approximately half of its positions are processed.
- **Auxiliary space complexity: O(n)** — the mutable character collection stores the characters.

## Final takeaway

Use the input constraints to simplify traversal. Since digits are guaranteed to occupy odd indices, process only those positions and shift each digit's preceding character by the digit's numeric value.
