import java.util.HashSet;
import java.util.Set;

class Solution {
    private String s1;
    private String s2;
    private int m;
    private int n;
    private Set<String> failed;

    public boolean possiblyEquals(String s1, String s2) {
        this.s1 = s1;
        this.s2 = s2;
        this.m = s1.length();
        this.n = s2.length();
        this.failed = new HashSet<>();

        return dfs(0, 0, 0);
    }

    // diff = wildcard characters from s1 - wildcard characters from s2.
    private boolean dfs(int i, int j, int diff) {
        String state = i + "#" + j + "#" + diff;

        if (failed.contains(state)) {
            return false;
        }

        if (i == m && j == n) {
            return diff == 0;
        }

        // Parse every valid prefix of up to three consecutive digits in s1.
        if (i < m && Character.isDigit(s1.charAt(i))) {
            int value = 0;

            for (int k = i; k < m && k - i < 3
                    && Character.isDigit(s1.charAt(k)); k++) {
                value = value * 10 + (s1.charAt(k) - '0');

                if (dfs(k + 1, j, diff + value)) {
                    return true;
                }
            }
        }

        // Parse every valid prefix of up to three consecutive digits in s2.
        if (j < n && Character.isDigit(s2.charAt(j))) {
            int value = 0;

            for (int k = j; k < n && k - j < 3
                    && Character.isDigit(s2.charAt(k)); k++) {
                value = value * 10 + (s2.charAt(k) - '0');

                if (dfs(i, k + 1, diff - value)) {
                    return true;
                }
            }
        }

        // Consume a literal from the side that is behind.
        if (diff > 0 && j < n && Character.isLetter(s2.charAt(j))) {
            if (dfs(i, j + 1, diff - 1)) {
                return true;
            }
        } else if (diff < 0 && i < m && Character.isLetter(s1.charAt(i))) {
            if (dfs(i + 1, j, diff + 1)) {
                return true;
            }
        } else if (diff == 0 && i < m && j < n
                && Character.isLetter(s1.charAt(i))
                && Character.isLetter(s2.charAt(j))
                && s1.charAt(i) == s2.charAt(j)) {
            if (dfs(i + 1, j + 1, 0)) {
                return true;
            }
        }

        failed.add(state);
        return false;
    }
}
