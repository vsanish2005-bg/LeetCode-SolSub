from typing import List

class Solution:
    def minimumAverageDifference(self, nums: List[int]) -> int:
        n = len(nums)
        total = sum(nums)

        left_sum = 0
        min_diff = float('inf')
        answer = 0

        for i in range(n):
            left_sum += nums[i]
            right_sum = total - left_sum

            if i == n - 1:
                avg_diff = abs(left_sum // n)
            else:
                left_avg = left_sum // (i + 1)
                right_avg = right_sum // (n - i - 1)
                avg_diff = abs(left_avg - right_avg)

            if avg_diff < min_diff:
                min_diff = avg_diff
                answer = i

        return answer
