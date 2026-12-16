from typing import List

class Solution:
    def longestSubarray(self, nums: List[int]) -> int:
        n = len(nums)
        ans = 1
        prev = 0
        l = 0

        while l < n:
            r = l

            # Find the current maximal non-decreasing segment
            while r + 1 < n and nums[r] <= nums[r + 1]:
                r += 1

            curr = r - l + 1

            # One replacement can extend a segment by one
            ans = max(ans, min(n, curr + 1))

            # Check whether the previous and current segments can merge
            if l > 0 and (
                prev == 1
                or curr == 1
                or nums[l - 2] <= nums[l]
                or nums[l - 1] <= nums[l + 1]
            ):
                ans = max(ans, prev + curr)

            prev = curr
            l = r + 1

        return ans
