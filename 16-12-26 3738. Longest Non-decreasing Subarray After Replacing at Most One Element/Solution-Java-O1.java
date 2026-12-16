class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;
        int answer = 1;

        int previousLength = 0;
        int left = 0;

        while (left < n) {
            int right = left;

            // Find the current maximal non-decreasing segment.
            while (right + 1 < n && nums[right] <= nums[right + 1]) {
                right++;
            }

            int currentLength = right - left + 1;

            // One replacement can extend this segment by one.
            answer = Math.max(answer, Math.min(n, currentLength + 1));

            // Try merging the previous and current segments.
            if (left > 0 && (
                    previousLength == 1
                    || currentLength == 1
                    || nums[left - 2] <= nums[left]
                    || nums[left - 1] <= nums[left + 1]
            )) {
                answer = Math.max(answer, previousLength + currentLength);
            }

            previousLength = currentLength;
            left = right + 1;
        }

        return answer;
    }
}
