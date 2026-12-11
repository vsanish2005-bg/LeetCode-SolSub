class Solution:
    def canMakeSubsequence(self, s: str, t: str) -> bool:
        n, m = len(s), len(t)

        if n > m:
            return False

        # prefix[i] = earliest index in t where s[i] can be matched
        # while matching s from left to right.
        prefix = [-1] * n
        k = 0

        for i in range(n):
            while k < m and s[i] != t[k]:
                k += 1

            if k == m:
                break

            prefix[i] = k
            k += 1

        # suffix[i] = latest index in t where s[i] can be matched
        # while matching s from right to left.
        suffix = [-1] * n
        k = m - 1

        for i in range(n - 1, -1, -1):
            while k >= 0 and s[i] != t[k]:
                k -= 1

            if k < 0:
                break

            suffix[i] = k
            k -= 1

        # Try each position in s as the character to replace.
        for i in range(n):
            left = -1 if i == 0 else prefix[i - 1]
            right = m if i == n - 1 else suffix[i + 1]

            # The prefix and suffix must both be matchable,
            # with at least one unused position between them.
            if (i == 0 or left != -1) and (i == n - 1 or right != -1):
                if left + 1 < right:
                    return True

        return False
