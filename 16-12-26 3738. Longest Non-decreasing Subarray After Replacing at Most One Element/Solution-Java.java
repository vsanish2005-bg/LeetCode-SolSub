class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;

        int[] left = new int[n];
        int[] right = new int[n];

        java.util.Arrays.fill(left, 1);
        java.util.Arrays.fill(right, 1);

        // Longest non-decreasing subarray ending at each index.
        for (int i = 1; i < n; i++) {
            if (nums[i - 1] <= nums[i]) {
                left[i] = left[i - 1] + 1;
            }
        }

        // Longest non-decreasing subarray starting at each index.
        for (int i = n - 2; i >= 0; i--) {
            if (nums[i] <= nums[i + 1]) {
                right[i] = right[i + 1] + 1;
            }
        }

        // The array may already be non-decreasing.
        int answer = 1;
        for (int len : left) {
            answer = Math.max(answer, len);
        }

        // Try using each index as the one replaced element.
        for (int i = 0; i < n; i++) {
            int a = (i > 0) ? left[i - 1] : 0;
            int b = (i < n - 1) ? right[i + 1] : 0;

            if (i > 0 && i < n - 1 && nums[i - 1] > nums[i + 1]) {
                // The two sides cannot be joined; extend either side.
                answer = Math.max(answer, Math.max(a + 1, b + 1));
            } else {
                // A replacement value can connect both sides.
                answer = Math.max(answer, a + b + 1);
            }
        }

        return answer;
    }
}
