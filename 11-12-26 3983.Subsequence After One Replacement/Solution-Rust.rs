impl Solution {
    pub fn can_make_subsequence(s: String, t: String) -> bool {
        let s = s.as_bytes();
        let t = t.as_bytes();

        let n = s.len();
        let m = t.len();

        if n > m {
            return false;
        }

        // prefix[i] = earliest index in t where s[i] can be matched.
        let mut prefix = vec![-1_i32; n];
        let mut k = 0_usize;

        for i in 0..n {
            while k < m && s[i] != t[k] {
                k += 1;
            }

            if k == m {
                break;
            }

            prefix[i] = k as i32;
            k += 1;
        }

        // suffix[i] = latest index in t where s[i] can be matched.
        let mut suffix = vec![-1_i32; n];
        let mut k = m as i32 - 1;

        for i in (0..n).rev() {
            while k >= 0 && s[i] != t[k as usize] {
                k -= 1;
            }

            if k < 0 {
                break;
            }

            suffix[i] = k;
            k -= 1;
        }

        // Try every index in s as the replacement position.
        for i in 0..n {
            let left = if i == 0 { -1 } else { prefix[i - 1] };
            let right = if i == n - 1 {
                m as i32
            } else {
                suffix[i + 1]
            };

            let prefix_matched = i == 0 || left != -1;
            let suffix_matched = i == n - 1 || right != -1;

            // At least one unused position must remain between them.
            if prefix_matched && suffix_matched && left + 1 < right {
                return true;
            }
        }

        false
    }
}
