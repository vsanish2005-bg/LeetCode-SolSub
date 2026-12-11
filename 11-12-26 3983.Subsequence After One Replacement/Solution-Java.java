class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();

        if (n > m) {
            return false;
        }

        // prefix[i] = earliest index in t where s[i] can be matched.
        int[] prefix = new int[n];
        java.util.Arrays.fill(prefix, -1);

        int k = 0;
        for (int i = 0; i < n; i++) {
            while (k < m && s.charAt(i) != t.charAt(k)) {
                k++;
            }

            if (k == m) {
                break;
            }

            prefix[i] = k;
            k++;
        }

        // suffix[i] = latest index in t where s[i] can be matched.
        int[] suffix = new int[n];
        java.util.Arrays.fill(suffix, -1);

        k = m - 1;
        for (int i = n - 1; i >= 0; i--) {
            while (k >= 0 && s.charAt(i) != t.charAt(k)) {
                k--;
            }

            if (k < 0) {
                break;
            }

            suffix[i] = k;
            k--;
        }

        // Try every index in s as the replacement position.
        for (int i = 0; i < n; i++) {
            int left = (i == 0) ? -1 : prefix[i - 1];
            int right = (i == n - 1) ? m : suffix[i + 1];

            boolean prefixMatched = (i == 0 || left != -1);
            boolean suffixMatched = (i == n - 1 || right != -1);

            // At least one unused position must remain between them.
            if (prefixMatched && suffixMatched && left + 1 < right) {
                return true;
            }
        }

        return false;
    }
}
