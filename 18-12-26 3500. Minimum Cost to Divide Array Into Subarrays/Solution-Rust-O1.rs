impl Solution {
    pub fn minimum_cost(nums: Vec<i32>, cost: Vec<i32>, k: i32) -> i64 {
        let n = nums.len();

        let mut prefix_nums = vec![0_i64; n + 1];
        let mut prefix_cost = vec![0_i64; n + 1];

        for i in 0..n {
            prefix_nums[i + 1] = prefix_nums[i] + nums[i] as i64;
            prefix_cost[i + 1] = prefix_cost[i] + cost[i] as i64;
        }

        let mut dp = vec![0_i64; n + 1];

        // Indices of candidate DP states on the lower convex hull.
        let mut hull: Vec<usize> = Vec::with_capacity(n + 1);
        let mut head = 0_usize;
        hull.push(0);

        for i in 1..=n {
            let query_slope = prefix_nums[i] + k as i64;

            // Query slopes and prefix-cost coordinates are increasing.
            while hull.len() - head >= 2 {
                let a = hull[head];
                let b = hull[head + 1];

                if dp[b] - dp[a] <= query_slope * (prefix_cost[b] - prefix_cost[a]) {
                    head += 1;
                } else {
                    break;
                }
            }

            let j = hull[head];
            dp[i] = dp[j]
                + prefix_nums[i] * (prefix_cost[i] - prefix_cost[j])
                + k as i64 * (prefix_cost[n] - prefix_cost[j]);

            // Remove redundant points from the back of the lower hull.
            while hull.len() - head >= 2 {
                let a = hull[hull.len() - 2];
                let b = hull[hull.len() - 1];

                let left = (dp[b] - dp[a]) * (prefix_cost[i] - prefix_cost[b]);
                let right = (dp[i] - dp[b]) * (prefix_cost[b] - prefix_cost[a]);

                if left >= right {
                    hull.pop();
                } else {
                    break;
                }
            }

            hull.push(i);
        }

        dp[n]
    }
}
