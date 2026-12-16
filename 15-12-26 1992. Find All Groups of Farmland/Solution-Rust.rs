impl Solution {
    pub fn find_farmland(land: Vec<Vec<i32>>) -> Vec<Vec<i32>> {
        let m = land.len();
        let n = land[0].len();
        let mut result: Vec<Vec<i32>> = Vec::new();

        for r in 0..m {
            for c in 0..n {
                if land[r][c] == 0 {
                    continue;
                }

                // A top-left corner has no farmland directly above or to its left.
                if r > 0 && land[r - 1][c] == 1 {
                    continue;
                }
                if c > 0 && land[r][c - 1] == 1 {
                    continue;
                }

                let mut bottom = r;
                let mut right = c;

                while bottom + 1 < m && land[bottom + 1][c] == 1 {
                    bottom += 1;
                }

                while right + 1 < n && land[r][right + 1] == 1 {
                    right += 1;
                }

                result.push(vec![r as i32, c as i32, bottom as i32, right as i32]);
            }
        }

        result
    }
}
