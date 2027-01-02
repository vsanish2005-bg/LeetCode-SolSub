impl Solution {
    pub fn second_highest(s: String) -> i32 {
        let mut first_max = -1;
        let mut second_max = -1;

        for c in s.chars() {
            if c.is_ascii_digit() {
                let digit = c as i32 - '0' as i32;

                if digit > first_max {
                    second_max = first_max;
                    first_max = digit;
                } else if second_max < digit && digit < first_max {
                    second_max = digit;
                }
            }
        }

        second_max
    }
}
