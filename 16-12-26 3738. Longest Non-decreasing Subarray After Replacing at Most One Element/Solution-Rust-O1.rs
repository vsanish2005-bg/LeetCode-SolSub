impl Solution {
    pub fn longest_subarray(nums: Vec<i32>) -> i32 {
        let n = nums.len();
        let mut answer = 1usize;

        let mut previous_length = 0usize;
        let mut left = 0usize;

        while left < n {
            let mut right = left;

            // Find the current maximal non-decreasing segment.
            while right + 1 < n && nums[right] <= nums[right + 1] {
                right += 1;
            }

            let current_length = right - left + 1;

            // One replacement can extend this segment by one.
            answer = answer.max((current_length + 1).min(n));

            // Try merging the previous and current segments.
            if left > 0 && (
                previous_length == 1
                || current_length == 1
                || nums[left - 2] <= nums[left]
                || nums[left - 1] <= nums[left + 1]
            ) {
                answer = answer.max(previous_length + current_length);
            }

            previous_length = current_length;
            left = right + 1;
        }

        answer as i32
    }
}
