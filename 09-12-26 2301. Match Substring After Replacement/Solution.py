from typing import List

class Solution:
    def matchReplacement(self, s: str, sub: str, mappings: List[List[str]]) -> bool:
        # mask[c] stores every character that c can be replaced with.
        mask = [0] * 26

        # A character can always remain unchanged.
        for i in range(26):
            mask[i] = 1 << i

        # Replacements are directional: old -> new.
        for old, new in mappings:
            mask[ord(old) - ord('a')] |= 1 << (ord(new) - ord('a'))

        n, m = len(s), len(sub)

        # Try every possible starting position.
        for start in range(n - m + 1):
            for j in range(m):
                source = ord(s[start + j]) - ord('a')
                target = ord(sub[j]) - ord('a')

                if not (mask[source] & (1 << target)):
                    break
            else:
                return True

        return False
