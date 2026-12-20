class Solution {
    public long subArrayRanges(int[] nums) {
        int n = nums.length;
        long[] left = new long[n], right = new long[n];
        int[] stack = new int[n];
        int top;
        long sumMax = 0L, sumMin = 0L;

        // Maximums: previous strictly greater.
        top = -1;
        for (int i = 0; i < n; i++) {
            while (top >= 0 && nums[stack[top]] <= nums[i]) top--;
            left[i] = top >= 0 ? stack[top] : -1;
            stack[++top] = i;
        }

        // Maximums: next greater-or-equal.
        top = -1;
        for (int i = n - 1; i >= 0; i--) {
            while (top >= 0 && nums[stack[top]] < nums[i]) top--;
            right[i] = top >= 0 ? stack[top] : n;
            stack[++top] = i;
        }
        for (int i = 0; i < n; i++)
            sumMax += (long) nums[i] * (i - left[i]) * (right[i] - i);

        // Minimums: previous strictly smaller.
        top = -1;
        for (int i = 0; i < n; i++) {
            while (top >= 0 && nums[stack[top]] >= nums[i]) top--;
            left[i] = top >= 0 ? stack[top] : -1;
            stack[++top] = i;
        }

        // Minimums: next smaller-or-equal.
        top = -1;
        for (int i = n - 1; i >= 0; i--) {
            while (top >= 0 && nums[stack[top]] > nums[i]) top--;
            right[i] = top >= 0 ? stack[top] : n;
            stack[++top] = i;
        }
        for (int i = 0; i < n; i++)
            sumMin += (long) nums[i] * (i - left[i]) * (right[i] - i);

        return sumMax - sumMin;
    }
}