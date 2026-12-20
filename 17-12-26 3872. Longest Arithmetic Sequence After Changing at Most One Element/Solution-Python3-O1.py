class Solution:
    def longestArithmetic(self, nums: List[int]) -> int:
        n = len(nums)

        # pre[i] = [length, difference] of the longest
        # arithmetic subarray ending at index i.
        pre = [[1, 0] for _ in range(n)]
        ans = 1

        for i in range(1, n):
            d = nums[i] - nums[i - 1]

            if i > 1 and pre[i - 1][1] == d:
                pre[i] = [pre[i - 1][0] + 1, d]
            else:
                pre[i] = [2, d]

            ans = max(ans, pre[i][0])

        # If the whole array is already arithmetic, no edit is needed.
        if ans == n:
            return n

        # One element outside the best existing run can always be
        # replaced to extend that run by one.
        ans += 1

        # suf[i] = [length, difference] of the longest
        # arithmetic subarray starting at index i.
        suf = [[1, 0] for _ in range(n)]

        for i in range(n - 2, -1, -1):
            d = nums[i + 1] - nums[i]

            if i < n - 2 and suf[i + 1][1] == d:
                suf[i] = [suf[i + 1][0] + 1, d]
            else:
                suf[i] = [2, d]

        # Treat each interior index as the element to replace.
        for i in range(1, n - 1):
            neighbor_diff = nums[i + 1] - nums[i - 1]

            # The replacement is the midpoint of its two neighbors.
            # It must be an integer.
            if neighbor_diff % 2 != 0:
                continue

            d = neighbor_diff // 2

            # Extend the arithmetic run from the left.
            if pre[i - 1][1] == d:
                ans = max(ans, pre[i - 1][0] + 2)

            # Extend the arithmetic run from the right.
            if suf[i + 1][1] == d:
                ans = max(ans, suf[i + 1][0] + 2)

            # Join compatible arithmetic runs on both sides.
            if pre[i - 1][1] == d and suf[i + 1][1] == d:
                ans = max(
                    ans,
                    pre[i - 1][0] + 1 + suf[i + 1][0]
                )

        return ans
