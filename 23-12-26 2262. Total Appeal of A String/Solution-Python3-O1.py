class Solution:
    def appealSum(self, s: str) -> int:
        n = len(s)
        last = [-1] * 26
        answer = 0

        for i, ch in enumerate(s):
            c = ord(ch) - ord('a')
            answer += (i - last[c]) * (n - i)
            last[c] = i

        return answer