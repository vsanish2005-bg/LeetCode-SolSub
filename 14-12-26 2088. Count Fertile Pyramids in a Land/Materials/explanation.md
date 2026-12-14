# 2088. Count Fertile Pyramids in a Land — Explanation

LeetCode: https://leetcode.com/problems/count-fertile-pyramids-in-a-land/

## Core observations

- Every cell in a valid pyramid must be fertile (`1`).
- The smallest pyramid has height 2: one apex and three cells immediately beneath it.
- We must count both downward and inverse pyramids.
- Rechecking every triangle independently repeats work. DP lets each cell reuse information from the adjacent row.
- A pyramid of height `h` contains `1 + 3 + 5 + ... + (2h - 1) = h²` cells.

## DP state

For either orientation, define:

`dp[i][j] = maximum total height of a pyramid whose apex is (i, j)`

A fertile cell starts with height 1; an infertile cell has height 0.

For a downward pyramid, an interior fertile cell depends on the three positions directly below it:

- `(i + 1, j - 1)`
- `(i + 1, j)`
- `(i + 1, j + 1)`

Thus:

`dp[i][j] = 1 + min(below[j - 1], below[j], below[j + 1])`

For an inverse pyramid, use the three positions directly above:

`dp[i][j] = 1 + min(above[j - 1], above[j], above[j + 1])`

If the current cell is zero, its DP value stays zero. For a fertile edge-column cell, its DP value is 1: it cannot be an apex of a multi-level pyramid, but it can still support another apex.

## Why MIN?

All three supporting positions are required. The shortest supported height among the three limits the height of the current pyramid.

If any supporting position is zero, the minimum is zero, so the current cell's height remains 1. It cannot form a pyramid of height 2.

## Counting

A cell with DP height `H` contributes pyramids of heights 2 through `H`. Therefore its contribution is:

`H - 1`

A DP value of 1 contributes zero; a DP value of 3 contributes two pyramids (heights 2 and 3).

## Two passes

### Downward pyramids
1. Traverse rows from bottom to top.
2. Keep the previous processed row in `below`.
3. Compute the current row in `curr`.
4. Add `curr[j] - 1` for every fertile cell.
5. Assign `below = curr`.

### Inverse pyramids
1. Reset the rolling row.
2. Traverse rows from top to bottom.
3. Keep the previous processed row in `above`.
4. Apply the inverse recurrence and accumulate `curr[j] - 1`.

The DP row is reset because the dependency direction changes. The accumulated answer from the first pass is retained.

## Why rolling rows are enough

Every state depends only on three cells in the immediately adjacent row. The complete DP matrix is unnecessary: the previous row and the current row are sufficient.

## Complexity

Let `m` be the number of rows and `n` the number of columns.

- **Time:** O(m × n). Each cell is processed once per orientation.
- **Auxiliary space:** O(n). Only row-sized arrays are retained.

## Implementation note

Use total pyramid height as the DP state. Initializing fertile cells to 1 and infertile cells to 0 ensures that a zero supporting cell blocks extension. Count `dp - 1`, not `dp`, so single cells are never counted as pyramids.
