class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;

        long[] prefixNums = new long[n + 1];
        long[] prefixCost = new long[n + 1];

        for (int i = 0; i < n; i++) {
            prefixNums[i + 1] = prefixNums[i] + nums[i];
            prefixCost[i + 1] = prefixCost[i] + cost[i];
        }

        long[] dp = new long[n + 1];
        int[] hull = new int[n + 1];
        int head = 0, tail = 0;

        // State 0: partitioning an empty prefix costs zero.
        hull[tail++] = 0;

        for (int i = 1; i <= n; i++) {
            long querySlope = prefixNums[i] + k;

            // Remove front candidates that cannot beat the next point
            // for this or any future (increasing) query slope.
            while (tail - head >= 2) {
                int a = hull[head];
                int b = hull[head + 1];

                if (dp[b] - dp[a] <= querySlope * (prefixCost[b] - prefixCost[a])) {
                    head++;
                } else {
                    break;
                }
            }

            int j = hull[head];
            dp[i] = dp[j]
                    + prefixNums[i] * (prefixCost[i] - prefixCost[j])
                    + (long) k * (prefixCost[n] - prefixCost[j]);

            // Maintain the lower convex hull by removing redundant
            // points from the back. Cross multiplication avoids division.
            while (tail - head >= 2) {
                int a = hull[tail - 2];
                int b = hull[tail - 1];

                long left = (dp[b] - dp[a]) * (prefixCost[i] - prefixCost[b]);
                long right = (dp[i] - dp[b]) * (prefixCost[b] - prefixCost[a]);

                if (left >= right) {
                    tail--;
                } else {
                    break;
                }
            }

            hull[tail++] = i;
        }

        return dp[n];
    }
}
