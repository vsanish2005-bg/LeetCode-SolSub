impl Solution {
    pub fn minimum_average_difference(nums: Vec<i32>) -> i32 {
        let n = nums.len();
        let total: i64 = nums.iter().map(|&x| x as i64).sum();

        let mut left_sum: i64 = 0;
        let mut min_diff: i64 = i64::MAX;
        let mut answer: usize = 0;

        for i in 0..n {
            left_sum += nums[i] as i64;
            let right_sum = total - left_sum;

            let avg_diff: i64;
            if i == n - 1 {
                avg_diff = (left_sum / n as i64).abs();
            } else {
                let left_avg = left_sum / (i as i64 + 1);
                let right_avg = right_sum / (n as i64 - i as i64 - 1);
                avg_diff = (left_avg - right_avg).abs();
            }

            if avg_diff < min_diff {
                min_diff = avg_diff;
                answer = i;
            }
        }

        answer as i32
    }
}
