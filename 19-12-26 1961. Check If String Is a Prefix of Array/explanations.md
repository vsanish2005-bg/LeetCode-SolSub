# 1961. Check If String Is a Prefix of Array

**Problem:** [Check If String Is a Prefix of Array](https://leetcode.com/problems/check-if-string-is-a-prefix-of-array/)

## Problem intuition

We are given a string `s` and an array of strings `words`.

We need to determine whether `s` can be formed by concatenating **one or more complete words from the beginning of the array**, without changing their order.

The word *complete* is important. Matching only part of the final word is not allowed.

For example:

```text
s = "iloveleetcode"
words = ["i", "love", "leetcode", "apples"]

Concatenation:
"i" + "love" + "leetcode" = "iloveleetcode"

Answer: true
```

But:

```text
s = "iloveleet"
words = ["i", "love", "leetcode"]

The target ends in the middle of "leetcode".
We cannot use only part of that word.

Answer: false
```

---

## Approach 1: Character-by-character checking (Java)

### Idea

Traverse the words in order. For every character in the current word, compare it with the next unprocessed character in `s`.

- `i` tracks the next character position in `s`.
- `j` tracks the current character position in the current word.
- If the characters match, increment `i`.
- If they do not match, return `false`.
- After finishing an entire word, check whether all of `s` has been consumed. If yes, return `true`.

### Java implementation

See `Java_CharacterByCharacter.java`.

### Dry run

```text
s = "iloveleetcode"
words = ["i", "love", "leetcode"]

Word "i":
i -> i matches
i = 1

Word "love":
l -> l matches
o -> o matches
v -> v matches
e -> e matches
i = 5

Word "leetcode":
All remaining characters match.
i = 13 = s.length()

Return true.
```

### Why check only after a complete word?

Suppose:

```text
s = "abc"
words = ["ab", "cde"]
```

The first word matches two characters. The second word starts with the remaining character, but the target ends before the second word is complete.

The algorithm must return `false`, not `true`. The character-by-character implementation naturally handles this because it checks the complete current word and rejects a character once `i` reaches the end of `s`.

### Complexity

Let `n = s.length()`.

- **Time:** O(n) for successful character comparisons, with early termination on a mismatch. A mismatch can also be detected while checking the next word.
- **Auxiliary space:** O(1).

---

## Approach 2: Word-by-word checking (Python)

### Idea

Instead of comparing individual characters ourselves, check whether each complete word matches the target string at the current position.

Python's `str.startswith(prefix, start)` checks whether a string begins with a given prefix at a specified starting index.

We maintain a pointer `i`:

1. Start at index 0.
2. Check whether the complete current word matches `s` starting at index `i`.
3. If not, return `False`.
4. Otherwise, move `i` forward by the length of the word.
5. If `i` reaches the length of `s`, return `True`.

### Python implementation

See `Python_WordByWord.py`.

### Dry run

```python
s = "iloveleetcode"
words = ["i", "love", "leetcode"]
```

| Word | Starting index | New index |
|---|---:|---:|
| "i" | 0 | 1 |
| "love" | 1 | 5 |
| "leetcode" | 5 | 13 |

Since the final index equals `len(s)`, return `True`.

### Why is this approach valid?

Every successful `startswith` check confirms that an entire word matches at the exact position where the previous word ended. Therefore, the words are matched in their original order, with no gaps or partial final words.

### Complexity

- **Time:** O(n) across successful matching, plus the work needed to detect a mismatch.
- **Auxiliary space:** O(1).

This avoids constructing a new concatenated string at every iteration.

---

## Approach 3: Python one-liner using itertools.accumulate

### Implementation

See `Python_Accumulate.py`.

```python
from itertools import accumulate

return s in accumulate(words)
```

### What does accumulate do?

`accumulate()` is available in Python's `itertools` module.

By default, it applies the `+` operation cumulatively and yields each intermediate result.

For integers:

```python
nums = [1, 2, 3, 4]

list(accumulate(nums))
# [1, 3, 6, 10]
```

The operation is running addition:

```text
1
1 + 2 = 3
3 + 3 = 6
6 + 4 = 10
```

For strings, `+` performs concatenation instead:

```python
words = ["i", "love", "leetcode"]

list(accumulate(words))
# ["i", "ilove", "iloveleetcode"]
```

The accumulated values represent concatenations of the first one, first two, first three, and so on, words.

### How does the membership check work?

```python
s in accumulate(words)
```

The `in` operator checks each accumulated value until it finds an exact match or the iterator is exhausted.

If `s` appears as one of these accumulated values, it means that `s` is formed by a complete prefix of the words array.

Importantly, it does not match an arbitrary substring of an accumulated value.

### Why not call list()?

`accumulate()` returns an iterator. The membership operation can consume it directly.

Using `list(accumulate(words))` would unnecessarily materialize every intermediate string, even if an early match exists.

### Complexity and trade-off

The one-liner is concise and expressive, but it is not necessarily the most efficient implementation.

Repeated string concatenation creates new strings and can copy previously accumulated characters. In the worst case, this can take O(n²) character-copying work, where n is the total length of the concatenated words.

The word-by-word pointer approach avoids repeatedly rebuilding the accumulated prefix and provides O(n) matching work.

---

## Comparison

| Approach | Main operation | Advantage |
|---|---|---|
| Character-by-character | Compare individual characters | Makes the matching process explicit |
| Word-by-word | `startswith()` with an index | Efficient and easy to reason about |
| `accumulate()` | Running string concatenation | Very concise and demonstrates iterator usage |

## Final takeaway

The central condition is not merely that `s` matches the beginning of the fully concatenated words.

It must match the concatenation of **some complete prefix of the words array**.

That distinction is what makes the boundary check essential in every correct approach.
