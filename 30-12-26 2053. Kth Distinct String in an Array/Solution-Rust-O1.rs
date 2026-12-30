use std::collections::HashMap;

impl Solution {
    pub fn kth_distinct(arr: Vec<String>, k: i32) -> String {
        let mut freq: HashMap<&str, usize> = HashMap::new();

        for s in &arr {
            *freq.entry(s.as_str()).or_insert(0) += 1;
        }

        let mut remaining = k;

        for s in &arr {
            if freq[s.as_str()] == 1 {
                remaining -= 1;

                if remaining == 0 {
                    return s.clone();
                }
            }
        }

        String::new()
    }
}