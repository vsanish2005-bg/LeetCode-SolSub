class Solution {
    public long appealSum(String s) {
        int n = s.length();
        int[] last = new int[26];
        java.util.Arrays.fill(last, -1);

        long answer = 0L;

        for (int i = 0; i < n; i++) {
            int c = s.charAt(i) - 'a';

            // Count substrings where this is the first occurrence of c.
            answer += (long) (i - last[c]) * (n - i);

            // Update only after using the previous occurrence.
            last[c] = i;
        }

        return answer;
    }
}