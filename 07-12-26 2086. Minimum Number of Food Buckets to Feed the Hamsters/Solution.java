class Solution {
    public int minimumBuckets(String hamsters) {
        int n = hamsters.length();
        int buckets = 0;
        int i = 0;

        while (i < n) {
            if (hamsters.charAt(i) != 'H') {
                i++;
                continue;
            }

            // Prefer the right cell: it may also feed the next hamster.
            if (i + 1 < n && hamsters.charAt(i + 1) == '.') {
                buckets++;
                i += 3; // Skip the bucket cell and the hamster it also feeds.
            } else if (i > 0 && hamsters.charAt(i - 1) == '.') {
                // The right cell is unavailable, so use the left cell.
                buckets++;
                i++;
            } else {
                return -1;
            }
        }

        return buckets;
    }
}
