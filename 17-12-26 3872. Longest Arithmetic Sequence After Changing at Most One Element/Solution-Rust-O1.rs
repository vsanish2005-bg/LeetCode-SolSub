impl Solution {
    pub fn longest_arithmetic(nums: Vec<i32>) -> i32 {
        let n = nums.len();

        // Each entry stores [length, common_difference].
        let mut pre = vec![[1_i32, 0_i32]; n];
        let mut suf = vec![[1_i32, 0_i32]; n];

        let mut ans = 1_i32;

        // Longest arithmetic subarray ending at each index.
        for i in 1..n {
            let d = nums[i] - nums[i - 1];

            if i > 1 && pre[i - 1][1] == d {
                pre[i][0] = pre[i - 1][0] + 1;
            } else {
                pre[i][0] = 2;
            }

            pre[i][1] = d;
            ans = ans.max(pre[i][0]);
        }

        if ans == n as i32 {
            return ans;
        }

        // Replacing an element just outside an existing run
        // can always extend that run by one.
        ans += 1;

        // Longest arithmetic subarray starting at each index.
        for i in (0..n - 1).rev() {
            let d = nums[i + 1] - nums[i];

            if i < n - 2 && suf[i + 1][1] == d {
                suf[i][0] = suf[i + 1][0] + 1;
            } else {
                suf[i][0] = 2;
            }

            suf[i][1] = d;
        }

        // Try replacing each interior element.
        for i in 1..n - 1 {
            let neighbor_diff = nums[i + 1] - nums[i - 1];

            // The replacement must be an integer midpoint.
            if neighbor_diff % 2 != 0 {
                continue;
            }

            let d = neighbor_diff / 2;

            // Extend from the left.
            if pre[i - 1][1] == d {
                ans = ans.max(pre[i - 1][0] + 2);
            }

            // Extend from the right.
            if suf[i + 1][1] == d {
                ans = ans.max(suf[i + 1][0] + 2);
            }

            // Join both arithmetic runs through the replaced element.
            if pre[i - 1][1] == d && suf[i + 1][1] == d {
                ans = ans.max(pre[i - 1][0] + 1 + suf[i + 1][0]);
            }
        }

        ans
    }
}
