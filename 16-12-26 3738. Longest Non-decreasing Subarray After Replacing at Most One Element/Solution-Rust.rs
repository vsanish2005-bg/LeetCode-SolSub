impl Solution {
    pub fn longest_subarray(nums: Vec<i32>) -> i32 {
        let n = nums.len();

        let mut left = vec![1usize; n];
        let mut right = vec![1usize; n];

        // Longest non-decreasing subarray ending at each index.
        for i in 1..n {
            if nums[i - 1] <= nums[i] {
                left[i] = left[i - 1] + 1;
            }
        }

        // Longest non-decreasing subarray starting at each index.
        for i in (0..n.saturating_sub(1)).rev() {
            if nums[i] <= nums[i + 1] {
                right[i] = right[i + 1] + 1;
            }
        }

        // The array may already be non-decreasing.
        let mut answer = *left.iter().max().unwrap_or(&0);

        // Try using each index as the one replaced element.
        for i in 0..n {
            let a = if i > 0 { left[i - 1] } else { 0 };
            let b = if i + 1 < n { right[i + 1] } else { 0 };

            if i > 0 && i + 1 < n && nums[i - 1] > nums[i + 1] {
                // The two sides cannot be joined; extend either side.
                answer = answer.max((a + 1).max(b + 1));
            } else {
                // A replacement value can connect both sides.
                answer = answer.max(a + b + 1);
            }
        }

        answer as i32
    }
}
