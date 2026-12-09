class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        // mask[c] stores every character that c can be replaced with.
        int[] mask = new int[26];

        // A character can always remain unchanged.
        for (int i = 0; i < 26; i++) {
            mask[i] = 1 << i;
        }

        // Replacements are directional: old -> new.
        for (char[] mapping : mappings) {
            int oldChar = mapping[0] - 'a';
            int newChar = mapping[1] - 'a';
            mask[oldChar] |= (1 << newChar);
        }

        int n = s.length();
        int m = sub.length();

        // Try every possible starting position.
        for (int start = 0; start <= n - m; start++) {
            boolean match = true;

            for (int j = 0; j < m; j++) {
                int source = s.charAt(start + j) - 'a';
                int target = sub.charAt(j) - 'a';

                if ((mask[source] & (1 << target)) == 0) {
                    match = false;
                    break;
                }
            }

            if (match) {
                return true;
            }
        }

        return false;
    }
}
