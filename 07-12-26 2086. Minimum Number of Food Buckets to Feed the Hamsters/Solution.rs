impl Solution {
    pub fn minimum_buckets(hamsters: String) -> i32 {
        let bytes = hamsters.as_bytes();
        let n = bytes.len();
        let mut buckets = 0;
        let mut i = 0;

        while i < n {
            if bytes[i] != b'H' {
                i += 1;
                continue;
            }

            // Prefer the right cell: it may also feed the next hamster.
            if i + 1 < n && bytes[i + 1] == b'.' {
                buckets += 1;
                i += 3; // Skip the bucket cell and the hamster it also feeds.
            } else if i > 0 && bytes[i - 1] == b'.' {
                // The right cell is unavailable, so use the left cell.
                buckets += 1;
                i += 1;
            } else {
                return -1;
            }
        }

        buckets
    }
}
