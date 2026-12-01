class Solution {
    private long gcd(long a, long b) {
        while (b != 0) {
            long t = b;
            b = a % b;
            a = t;
        }
        return a;
    }

    // Returns limit + 1 when the true LCM exceeds limit.
    private long lcmCap(long a, long b, long limit) {
        if (a > limit) return limit + 1;
        long reduced = a / gcd(a, b);
        if (reduced > limit / b) return limit + 1;
        return reduced * b;
    }

    public int nthUglyNumber(int n, int a, int b, int c) {
        long low = 1L;
        long high = (long) n * Math.min(a, Math.min(b, c));

        long ab = lcmCap(a, b, high);
        long ac = lcmCap(a, c, high);
        long bc = lcmCap(b, c, high);
        long abc = lcmCap(ab, c, high);

        while (low < high) {
            long mid = low + (high - low) / 2;
            long count = mid / a + mid / b + mid / c
                       - mid / ab - mid / ac - mid / bc
                       + mid / abc;

            if (count >= n) high = mid;
            else low = mid + 1;
        }
        return (int) low;
    }
}
