impl Solution {
    pub fn sub_array_ranges(nums: Vec<i32>) -> i64 {
        let n = nums.len();
        let mut left = vec![-1_isize; n];
        let mut right = vec![n as isize; n];
        let mut stack: Vec<usize> = Vec::with_capacity(n);

        // Sum of subarray maximums: previous strictly greater.
        for i in 0..n {
            while let Some(&j) = stack.last() {
                if nums[j] <= nums[i] { stack.pop(); } else { break; }
            }
            if let Some(&j) = stack.last() { left[i] = j as isize; }
            stack.push(i);
        }
        stack.clear();

        // Next greater-or-equal.
        for i in (0..n).rev() {
            while let Some(&j) = stack.last() {
                if nums[j] < nums[i] { stack.pop(); } else { break; }
            }
            if let Some(&j) = stack.last() { right[i] = j as isize; }
            stack.push(i);
        }

        let mut sum_max = 0_i64;
        for i in 0..n {
            let l = (i as isize - left[i]) as i64;
            let r = (right[i] - i as isize) as i64;
            sum_max += nums[i] as i64 * l * r;
        }

        // Reuse the same arrays and stack for subarray minimums.
        left.fill(-1);
        right.fill(n as isize);
        stack.clear();

        // Previous strictly smaller.
        for i in 0..n {
            while let Some(&j) = stack.last() {
                if nums[j] >= nums[i] { stack.pop(); } else { break; }
            }
            if let Some(&j) = stack.last() { left[i] = j as isize; }
            stack.push(i);
        }
        stack.clear();

        // Next smaller-or-equal.
        for i in (0..n).rev() {
            while let Some(&j) = stack.last() {
                if nums[j] > nums[i] { stack.pop(); } else { break; }
            }
            if let Some(&j) = stack.last() { right[i] = j as isize; }
            stack.push(i);
        }

        let mut sum_min = 0_i64;
        for i in 0..n {
            let l = (i as isize - left[i]) as i64;
            let r = (right[i] - i as isize) as i64;
            sum_min += nums[i] as i64 * l * r;
        }

        sum_max - sum_min
    }
}