impl Solution {
    pub fn match_replacement(s: String, sub: String, mappings: Vec<Vec<char>>) -> bool {
        // mask[c] stores every character that c can be replaced with.
        let mut mask = [0u32; 26];

        // A character can always remain unchanged.
        for i in 0..26 {
            mask[i] = 1u32 << i;
        }

        // Replacements are directional: old -> new.
        for mapping in mappings {
            let old_char = (mapping[0] as u8 - b'a') as usize;
            let new_char = (mapping[1] as u8 - b'a') as usize;
            mask[old_char] |= 1u32 << new_char;
        }

        let s = s.as_bytes();
        let sub = sub.as_bytes();

        let n = s.len();
        let m = sub.len();

        // Try every possible starting position.
        for start in 0..=n - m {
            let mut matched = true;

            for j in 0..m {
                let source = (s[start + j] - b'a') as usize;
                let target = (sub[j] - b'a') as usize;

                if (mask[source] & (1u32 << target)) == 0 {
                    matched = false;
                    break;
                }
            }

            if matched {
                return true;
            }
        }

        false
    }
}
