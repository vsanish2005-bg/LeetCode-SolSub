class Solution:
    def countPyramids(self, grid: List[List[int]]) -> int:
        m, n = len(grid), len(grid[0])

        # A height-2 pyramid needs 2 rows and 3 columns.
        if m < 2 or n < 3:
            return 0

        ans = 0

        # Pass 1: Downward pyramids (bottom to top).
        below = [0] * n

        for i in range(m - 1, -1, -1):
            curr = [0] * n

            for j in range(n):
                if grid[i][j] == 1:
                    curr[j] = 1

                    if 0 < j < n - 1:
                        curr[j] += min(
                            below[j - 1],
                            below[j],
                            below[j + 1]
                        )

                    ans += curr[j] - 1

            below = curr

        # Pass 2: Inverse pyramids (top to bottom).
        above = [0] * n

        for i in range(m):
            curr = [0] * n

            for j in range(n):
                if grid[i][j] == 1:
                    curr[j] = 1

                    if 0 < j < n - 1:
                        curr[j] += min(
                            above[j - 1],
                            above[j],
                            above[j + 1]
                        )

                    ans += curr[j] - 1

            above = curr

        return ans