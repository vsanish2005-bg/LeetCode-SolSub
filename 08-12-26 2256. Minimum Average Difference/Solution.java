class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long total = 0;

        for (int num : nums) {
            total += num;
        }

        long leftSum = 0;
        long minDiff = Long.MAX_VALUE;
        int answer = 0;

        for (int i = 0; i < n; i++) {
            leftSum += nums[i];
            long rightSum = total - leftSum;

            long avgDiff;
            if (i == n - 1) {
                avgDiff = Math.abs(leftSum / n);
            } else {
                long leftAvg = leftSum / (i + 1);
                long rightAvg = rightSum / (n - i - 1);
                avgDiff = Math.abs(leftAvg - rightAvg);
            }

            if (avgDiff < minDiff) {
                minDiff = avgDiff;
                answer = i;
            }
        }

        return answer;
    }
}
