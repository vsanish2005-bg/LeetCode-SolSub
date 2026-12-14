impl Solution {
    pub fn count_pyramids(grid: Vec<Vec<i32>>) -> i32 {
        let m = grid.len();
        let n = grid[0].len();

        if m < 3 || n < 3 {
            return 0;
        }

        let mut ans = 0;

        // Pass 1: Downward pyramids (bottom to top).
        let mut below = vec![0; n];

        for i in (0..m).rev() {
            let mut curr = vec![0; n];

            for j in 0..n {
                if grid[i][j] == 1 {
                    curr[j] = 1;

                    if j > 0 && j < n - 1 {
                        curr[j] += below[j - 1]
                            .min(below[j])
                            .min(below[j + 1]);
                    }

                    ans += curr[j] - 1;
                }
            }

            below = curr;
        }

        // Pass 2: Inverse pyramids (top to bottom).
        let mut above = vec![0; n];

        for i in 0..m {
            let mut curr = vec![0; n];

            for j in 0..n {
                if grid[i][j] == 1 {
                    curr[j] = 1;

                    if j > 0 && j < n - 1 {
                        curr[j] += above[j - 1]
                            .min(above[j])
                            .min(above[j + 1]);
                    }

                    ans += curr[j] - 1;
                }
            }

            above = curr;
        }

        ans
    }
}