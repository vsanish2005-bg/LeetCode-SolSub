# 2262. Total Appeal of A String

**Date:** 23-12-2026  
**Difficulty:** Hard  
**Topics:** String, Hash Table, Dynamic Programming, Contribution Counting  
**Optimized complexity:** O(n) time, O(1) auxiliary space (26 lowercase English letters)

## 1. Problem

The appeal of a string is the number of distinct characters in it. Return the sum of the appeal values of every non-empty substring of `s`.

Example: `s = "abbca"`.

The appeal values grouped by substring length are:
- Length 1: 1 + 1 + 1 + 1 + 1 = 5
- Length 2: 2 + 1 + 2 + 2 = 7
- Length 3: 2 + 2 + 3 = 7
- Length 4: 3 + 3 = 6
- Length 5: 3

Total = **28**.

## 2. Basic idea

A substring's appeal increases by one for each distinct character it contains. Repeated occurrences of a character do not increase its appeal.

The challenge is that there are O(n²) substrings. We should avoid explicitly constructing and evaluating all of them.

The key question is:

**How many substrings can one occurrence of a character contribute to, without counting that character twice in any substring?**

We assign each character's contribution in a substring to its **first occurrence inside that substring**.

## 3. Brute force approach

### Method A: Rebuild a set for every substring

1. Choose every possible left endpoint.
2. Choose every possible right endpoint.
3. Build a set of characters in that substring.
4. Add the set's size to the answer.

- Time: O(n³) in the straightforward implementation, because there are O(n²) substrings and building/counting a substring can take O(n).
- Extra space: O(|Σ|) for the set.

**Disadvantages**
- Repeatedly scans the same characters.
- Too slow for large strings (n can be up to 10⁵).

### Method B: Extend each starting position incrementally

For each left endpoint, move the right endpoint forward while maintaining a set. When a character is new to that set, increase the current appeal by one.

- Time: O(n²) expected, because each of the O(n²) endpoint pairs is processed once and set operations are expected O(1).
- Extra space: O(|Σ|).

**Advantages**
- Avoids rebuilding the set for every substring.
- Much better than the straightforward O(n³) method.

**Disadvantages**
- Still visits Θ(n²) substrings.
- Cannot handle the maximum input size efficiently.

## 4. Optimal approach A: Contribution counting

Instead of asking, "What is the appeal of every substring?", ask:

**"For each index i, how many substrings count s[i] as a distinct character?"**

Let:
- `i` = current character's index.
- `prev` = most recent index before `i` where the same character appeared; use -1 if it has never appeared.
- `n` = string length.

For `s[i]` to be the first occurrence of its character inside a substring:

1. The substring's left endpoint can be any index from `prev + 1` through `i`.  
   Number of choices = `i - prev`.
2. The substring's right endpoint can be any index from `i` through `n - 1`.  
   Number of choices = `n - i`.

Therefore, the number of substrings receiving a contribution from this occurrence is:

`(i - prev) * (n - i)`

Each such substring gets exactly one unit of appeal from this character occurrence.

So:

`answer = Σ ((i - prev[s[i]]) * (n - i))`

After calculating the contribution, update the last-seen index of the current character to `i`.

### Dry run: "abbca"

Here, n = 5.

| i | Character | Previous index | Left choices | Right choices | Contribution |
|---:|:---:|---:|---:|---:|---:|
| 0 | a | -1 | 1 | 5 | 5 |
| 1 | b | -1 | 2 | 4 | 8 |
| 2 | b | 1 | 1 | 3 | 3 |
| 3 | c | -1 | 4 | 2 | 8 |
| 4 | a | 0 | 4 | 1 | 4 |

Total = 5 + 8 + 3 + 8 + 4 = **28**.

### Why this does not double-count

Consider any particular substring and any character inside it. Only the first occurrence of that character within the substring satisfies the left-boundary condition. Later occurrences have a previous equal character inside the substring, so they are not counted for that substring.

Thus every distinct character contributes exactly once to each substring that contains it.

### Complexity

- Time: O(n) — one traversal of the string.
- Extra space: O(26) = O(1) — last-seen positions for the lowercase English alphabet.

## 5. Optimal approach B: Incremental / DP-style method

We can also group substrings by their ending index.

Let `endingSum` be the sum of the appeals of all substrings that end at the current index.

When we process character `s[i]`, let `prev` be its previous occurrence.

Exactly `i - prev` substrings ending at i gain one new distinct character:
- Their starting indices are `prev + 1, prev + 2, ..., i`.
- Any substring starting at or before `prev` already contains this character.
- Any substring starting after `prev` does not contain it yet.

Therefore:

`endingSum += i - prev`

Then add `endingSum` to the global answer, because it represents the appeal sum of every substring ending at i. Finally update the last-seen index.

- Time: O(n)
- Extra space: O(26) = O(1)

**Advantages**
- Also optimal and one-pass.
- The running value has a useful DP interpretation: total appeal of substrings ending at the current position.

**Disadvantages**
- The meaning of `endingSum` can be less intuitive at first.
- It groups by substring endings, whereas contribution counting directly explains how many substrings each character occurrence contributes to.

Both optimal approaches produce the same answer. The implementations in this folder use **contribution counting**.

## 6. Important implementation details

- Initialize every last-seen position to -1. This makes the first occurrence work with the same formula.
- Use the previous index before updating it.
- The answer can exceed a 32-bit integer. Use 64-bit accumulation and return types where required.
- The problem guarantees lowercase English letters, so a fixed array of length 26 is sufficient.

## 7. Optimized implementations

- Java: `Solution-Java-O1.java`
- Python3: `Solution-Python3-O1.py`
- Rust: `Solution-Rust-O1.rs`

## 8. Takeaway

This problem is a classic **contribution-counting** pattern.

Whenever a problem asks for the sum of a property over all subarrays or substrings, consider reversing the viewpoint:
- Instead of calculating the property for every range,
- Calculate how many ranges each element or character contributes to.

That change of viewpoint can turn an O(n²) enumeration into an O(n) solution.

## References

- [LeetCode problem and editorial](https://leetcode.com/problems/total-appeal-of-a-string/editorial/)
