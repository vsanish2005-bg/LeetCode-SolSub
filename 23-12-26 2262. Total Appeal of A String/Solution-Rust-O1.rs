impl Solution {
    pub fn appeal_sum(s: String) -> i64 {
        let bytes = s.as_bytes();
        let n = bytes.len();
        let mut last = [-1_isize; 26];
        let mut answer = 0_i64;

        for i in 0..n {
            let c = (bytes[i] - b'a') as usize;
            let previous = last[c];
            let left_choices = i as isize - previous;
            let right_choices = (n - i) as i64;
            answer += left_choices as i64 * right_choices;
            last[c] = i as isize;
        }

        answer
    }
}