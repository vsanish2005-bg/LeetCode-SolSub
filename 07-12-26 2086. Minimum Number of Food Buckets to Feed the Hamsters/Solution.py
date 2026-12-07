class Solution:
    def minimumBuckets(self, hamsters: str) -> int:
        n = len(hamsters)
        buckets = 0
        i = 0

        while i < n:
            if hamsters[i] != 'H':
                i += 1
                continue

            # Prefer the right cell: it may also feed the next hamster.
            if i + 1 < n and hamsters[i + 1] == '.':
                buckets += 1
                i += 3  # Skip the bucket cell and the hamster it also feeds.
            elif i > 0 and hamsters[i - 1] == '.':
                # The right cell is unavailable, so use the left cell.
                buckets += 1
                i += 1
            else:
                return -1

        return buckets
