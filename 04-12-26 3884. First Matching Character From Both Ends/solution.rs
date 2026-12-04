impl Solution {
    pub fn first_matching_index(s: String) -> i32 {
        let chars = s.as_bytes();
        let mut left: usize = 0;
        let mut right: usize = chars.len() - 1;

        while left <= right {
            if chars[left] == chars[right] {
                return left as i32;
            }

            left += 1;
            right -= 1;
        }

        -1
    }
}
