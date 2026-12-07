# LeetCode 2086 — Minimum Number of Food Buckets to Feed the Hamsters

**Difficulty:** Medium  
**Pattern:** Greedy, String  
**Optimal complexity:** `O(n)` time, `O(1)` auxiliary space

## 1. Problem in plain language

A row is represented by a string:

- `H` means a hamster occupies that position.
- `.` means the position is empty.

You may place a food bucket only in an empty position. Every hamster must have a bucket immediately to its left or right. Return the fewest buckets needed, or `-1` if feeding every hamster is impossible.

The string length can be as large as `10^5`, so we need a linear-time solution.

## 2. Key observation

Process hamsters from left to right. When we reach an unfed hamster:

1. **Try the right cell first.** If it is empty, put a bucket there. This can feed the current hamster and, if the next position contains a hamster, that hamster too.
2. Otherwise, **use the left cell** if it is empty.
3. If neither neighbor is empty, feeding this hamster is impossible; return `-1`.

Why prefer the right? A bucket to the right can potentially serve two adjacent hamsters (`H.H`), while a bucket to the left cannot help a hamster we have not processed yet.

## 3. Walkthroughs

### Example A: `H..H`

- At index `0`, the right cell (`1`) is empty. Place a bucket there.
- The bucket at index `1` cannot feed the hamster at index `3`.
- At index `3`, the right side is outside the row, but index `2` is empty. Place a second bucket.

Answer: `2`.

### Example B: `.H.H.`

- At index `1`, place a bucket at index `2`.
- That same bucket feeds the hamster at index `3`.
- No second bucket is needed.

Answer: `1`.

### Example C: `.HHH.`

The middle hamster has hamsters on both sides, so neither adjacent position is empty. No legal bucket placement can feed it.

Answer: `-1`.

## 4. Why the greedy choice is optimal

Consider the first hamster encountered that is not already covered by a bucket placed earlier.

- If its right neighbor is empty, placing a bucket there is at least as good as placing one on its left: it feeds the current hamster and may also feed the next hamster.
- If the right neighbor is not empty but the left neighbor is empty, the left position is the only available choice.
- If neither neighbor is empty, no solution exists.

Thus, each greedy placement is never worse than an alternative placement for the first unfed hamster. Repeating this choice from left to right produces a minimum-size placement.

## 5. Complexity

Let `n` be the length of the string.

- **Time:** `O(n)` — the index moves only forward; each position is processed at most a constant number of times.
- **Auxiliary space:** `O(1)` — only the index and bucket counter are maintained. The input string is not modified or copied.

## 6. Important edge cases

| Input | Output | Reason |
|---|---:|---|
| `"H"` | `-1` | No adjacent empty cell |
| `"."` | `0` | No hamster needs feeding |
| `"HH"` | `-1` | Neither hamster has an empty neighbor |
| `"H."` | `1` | Only the right cell is available |
| `".H"` | `1` | Only the left cell is available |
| `"H.H"` | `1` | One middle bucket feeds both |
| `"H..H"` | `2` | The hamsters cannot share one bucket |
| `".HHH."` | `-1` | The middle hamster cannot be fed |

## 7. Submission notes

- Python method: `minimumBuckets(self, hamsters: str) -> int`
- Java method: `minimumBuckets(String hamsters)`
- Rust method: `minimum_buckets(hamsters: String) -> i32`
- The Rust implementation reads the string as bytes; this is safe because the problem guarantees only ASCII characters `H` and `.`.

Official problem: https://leetcode.com/problems/minimum-number-of-food-buckets-to-feed-the-hamsters/
