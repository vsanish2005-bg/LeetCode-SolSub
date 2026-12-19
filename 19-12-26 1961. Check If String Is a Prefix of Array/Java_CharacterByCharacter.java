class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int i = 0;
        int n = s.length();

        for (String word : words) {
            for (int j = 0; j < word.length(); j++) {
                // Do not read beyond the end of s.
                if (i < n && s.charAt(i) == word.charAt(j)) {
                    i++;
                } else {
                    return false;
                }
            }

            // A match is valid only after a complete word.
            if (i == n) {
                return true;
            }
        }

        return false;
    }
}
