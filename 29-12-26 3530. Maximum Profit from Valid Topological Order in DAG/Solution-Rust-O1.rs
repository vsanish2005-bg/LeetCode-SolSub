impl Solution {
    pub fn max_profit(n: i32, edges: Vec<Vec<i32>>, score: Vec<i32>) -> i32 {
        let n = n as usize;
        let mut pre = vec![0_usize; n];

        for edge in edges {
            let u = edge[0] as usize;
            let v = edge[1] as usize;
            pre[v] |= 1 << u;
        }

        let total_masks = 1_usize << n;
        let mut dp = vec![-1_i32; total_masks];
        dp[0] = 0;

        for mask in 0..total_masks {
            if dp[mask] == -1 {
                continue;
            }

            let position = mask.count_ones() as i32 + 1;

            for i in 0..n {
                if (mask & (1 << i)) == 0 &&
                    (pre[i] & mask) == pre[i] {

                    let new_mask = mask | (1 << i);

                    dp[new_mask] = dp[new_mask].max(
                        dp[mask] + score[i] * position
                    );
                }
            }
        }

        dp[total_masks - 1]
    }
}
