class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;

        // pre[i][0] = length, pre[i][1] = common difference.
        int[][] pre = new int[n][2];
        int[][] suf = new int[n][2];

        for (int i = 0; i < n; i++) {
            pre[i][0] = 1;
            suf[i][0] = 1;
        }

        int ans = 1;

        // Longest arithmetic subarray ending at each index.
        for (int i = 1; i < n; i++) {
            int d = nums[i] - nums[i - 1];

            if (i > 1 && pre[i - 1][1] == d) {
                pre[i][0] = pre[i - 1][0] + 1;
            } else {
                pre[i][0] = 2;
            }

            pre[i][1] = d;
            ans = Math.max(ans, pre[i][0]);
        }

        if (ans == n) {
            return n;
        }

        // We can always replace one element just outside an existing
        // arithmetic run and extend that run by one.
        ans++;

        // Longest arithmetic subarray starting at each index.
        for (int i = n - 2; i >= 0; i--) {
            int d = nums[i + 1] - nums[i];

            if (i < n - 2 && suf[i + 1][1] == d) {
                suf[i][0] = suf[i + 1][0] + 1;
            } else {
                suf[i][0] = 2;
            }

            suf[i][1] = d;
        }

        // Try replacing each interior element.
        for (int i = 1; i < n - 1; i++) {
            int neighborDiff = nums[i + 1] - nums[i - 1];

            // The replacement must be an integer midpoint.
            if (neighborDiff % 2 != 0) {
                continue;
            }

            int d = neighborDiff / 2;

            // Extend from the left.
            if (pre[i - 1][1] == d) {
                ans = Math.max(ans, pre[i - 1][0] + 2);
            }

            // Extend from the right.
            if (suf[i + 1][1] == d) {
                ans = Math.max(ans, suf[i + 1][0] + 2);
            }

            // Join both sides through the replaced element.
            if (pre[i - 1][1] == d && suf[i + 1][1] == d) {
                ans = Math.max(
                    ans,
                    pre[i - 1][0] + 1 + suf[i + 1][0]
                );
            }
        }

        return ans;
    }
}
