# Approach — Find All Groups of Farmland

**Problem:** [1992. Find All Groups of Farmland](https://leetcode.com/problems/find-all-groups-of-farmland/)

**Solved on:** 15.12.26

## Key observation

Every farmland group is an axis-aligned rectangle. Its top-left cell is the only cell in that rectangle whose upper neighbour and left neighbour are not farmland (or lie outside the grid).

For a cell `(r, c)`, it is a top-left corner when:

- `land[r][c] == 1`
- `r == 0` or `land[r - 1][c] == 0`
- `c == 0` or `land[r][c - 1] == 0`

The scan proceeds row by row, from left to right. If the cell above or to the left is farmland, the current cell cannot be the top-left corner of a new rectangle.

## Finding the bottom-right corner

Once a top-left corner `(r, c)` is found:

1. Move down in column `c` while the next cell is `1`. This finds the bottom row.
2. Move right in row `r` while the next cell is `1`. This finds the rightmost column.
3. Append `[r, c, bottom, right]` to the answer.

The rectangular-group guarantee ensures these two boundaries determine the rectangle's bottom-right corner.

## Why BFS is unnecessary

BFS or DFS can explore connected components, but this problem gives stronger structure: every group is rectangular and groups are not adjacent horizontally or vertically. We can use that structure to identify each group directly without a queue, recursion, or visited matrix.

## Complexity

Let the grid have `m` rows and `n` columns.

- **Time:** O(m × n). The grid is scanned once; the boundary walks across distinct rectangles do not increase the overall work beyond the grid size.
- **Auxiliary space:** O(1), excluding the output list.
