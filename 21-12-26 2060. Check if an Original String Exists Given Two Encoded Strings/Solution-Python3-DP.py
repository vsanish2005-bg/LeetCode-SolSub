from typing import Dict, Tuple


class Solution:
    def possiblyEquals(self, s1: str, s2: str) -> bool:
        m, n = len(s1), len(s2)
        failed: set[Tuple[int, int, int]] = set()

        def dfs(i: int, j: int, diff: int) -> bool:
            """
            diff = wildcard characters contributed by s1
                   minus wildcard characters contributed by s2.
            """
            state = (i, j, diff)

            if state in failed:
                return False

            if i == m and j == n:
                return diff == 0

            # A number in s1 contributes wildcard characters.
            if i < m and s1[i].isdigit():
                value = 0
                k = i
                while k < m and s1[k].isdigit() and k - i < 3:
                    value = value * 10 + int(s1[k])
                    if dfs(k + 1, j, diff + value):
                        return True
                    k += 1

            # A number in s2 contributes wildcard characters in the
            # opposite direction.
            if j < n and s2[j].isdigit():
                value = 0
                k = j
                while k < n and s2[k].isdigit() and k - j < 3:
                    value = value * 10 + int(s2[k])
                    if dfs(i, k + 1, diff - value):
                        return True
                    k += 1

            # s1 has extra wildcard positions: consume a literal from s2.
            if diff > 0 and j < n and s2[j].isalpha():
                if dfs(i, j + 1, diff - 1):
                    return True

            # s2 has extra wildcard positions: consume a literal from s1.
            elif diff < 0 and i < m and s1[i].isalpha():
                if dfs(i + 1, j, diff + 1):
                    return True

            # Both sides are aligned, so literal characters must match.
            elif (
                diff == 0
                and i < m
                and j < n
                and s1[i].isalpha()
                and s2[j].isalpha()
                and s1[i] == s2[j]
            ):
                if dfs(i + 1, j + 1, 0):
                    return True

            failed.add(state)
            return False

        return dfs(0, 0, 0)
