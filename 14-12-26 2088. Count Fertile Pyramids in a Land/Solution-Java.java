class Solution {
    public int countPyramids(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;

        if (m < 3 || n < 3) {
            return 0;
        }

        int ans = 0;

        // Pass 1: Downward pyramids (bottom to top).
        int[] below = new int[n];

        for (int i = m - 1; i >= 0; i--) {
            int[] curr = new int[n];

            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 1) {
                    curr[j] = 1;

                    if (j > 0 && j < n - 1) {
                        curr[j] += Math.min(
                            below[j - 1],
                            Math.min(below[j], below[j + 1])
                        );
                    }

                    ans += curr[j] - 1;
                }
            }

            below = curr;
        }

        // Pass 2: Inverse pyramids (top to bottom).
        int[] above = new int[n];

        for (int i = 0; i < m; i++) {
            int[] curr = new int[n];

            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 1) {
                    curr[j] = 1;

                    if (j > 0 && j < n - 1) {
                        curr[j] += Math.min(
                            above[j - 1],
                            Math.min(above[j], above[j + 1])
                        );
                    }

                    ans += curr[j] - 1;
                }
            }

            above = curr;
        }

        return ans;
    }
}