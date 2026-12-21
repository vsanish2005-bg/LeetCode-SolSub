use std::collections::HashSet;

impl Solution {
    pub fn possibly_equals(s1: String, s2: String) -> bool {
        let a: Vec<char> = s1.chars().collect();
        let b: Vec<char> = s2.chars().collect();
        let mut failed: HashSet<(usize, usize, i32)> = HashSet::new();

        Self::dfs(&a, &b, 0, 0, 0, &mut failed)
    }

    // diff = wildcard characters contributed by s1 - those from s2.
    fn dfs(
        a: &[char],
        b: &[char],
        i: usize,
        j: usize,
        diff: i32,
        failed: &mut HashSet<(usize, usize, i32)>,
    ) -> bool {
        let state = (i, j, diff);

        if failed.contains(&state) {
            return false;
        }

        if i == a.len() && j == b.len() {
            return diff == 0;
        }

        // Try every prefix of up to three consecutive digits in a.
        if i < a.len() && a[i].is_ascii_digit() {
            let mut value = 0_i32;
            let mut k = i;

            while k < a.len() && k - i < 3 && a[k].is_ascii_digit() {
                value = value * 10 + (a[k] as i32 - '0' as i32);

                if Self::dfs(a, b, k + 1, j, diff + value, failed) {
                    return true;
                }
                k += 1;
            }
        }

        // Try every prefix of up to three consecutive digits in b.
        if j < b.len() && b[j].is_ascii_digit() {
            let mut value = 0_i32;
            let mut k = j;

            while k < b.len() && k - j < 3 && b[k].is_ascii_digit() {
                value = value * 10 + (b[k] as i32 - '0' as i32);

                if Self::dfs(a, b, i, k + 1, diff - value, failed) {
                    return true;
                }
                k += 1;
            }
        }

        // Consume a literal from the side that is behind.
        if diff > 0 && j < b.len() && b[j].is_ascii_alphabetic() {
            if Self::dfs(a, b, i, j + 1, diff - 1, failed) {
                return true;
            }
        } else if diff < 0 && i < a.len() && a[i].is_ascii_alphabetic() {
            if Self::dfs(a, b, i + 1, j, diff + 1, failed) {
                return true;
            }
        } else if diff == 0
            && i < a.len()
            && j < b.len()
            && a[i].is_ascii_alphabetic()
            && b[j].is_ascii_alphabetic()
            && a[i] == b[j]
        {
            if Self::dfs(a, b, i + 1, j + 1, 0, failed) {
                return true;
            }
        }

        failed.insert(state);
        false
    }
}
