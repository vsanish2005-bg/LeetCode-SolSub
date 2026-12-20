from typing import List

class Solution:
    def subArrayRanges(self, nums: List[int]) -> int:
        n = len(nums)

        def sum_of_maxima() -> int:
            left = [-1] * n
            right = [n] * n
            stack = []

            # Previous strictly greater element.
            for i in range(n):
                while stack and nums[stack[-1]] <= nums[i]:
                    stack.pop()
                if stack:
                    left[i] = stack[-1]
                stack.append(i)

            stack.clear()

            # Next greater-or-equal element.
            for i in range(n - 1, -1, -1):
                while stack and nums[stack[-1]] < nums[i]:
                    stack.pop()
                if stack:
                    right[i] = stack[-1]
                stack.append(i)

            return sum(
                nums[i] * (i - left[i]) * (right[i] - i)
                for i in range(n)
            )

        def sum_of_minima() -> int:
            left = [-1] * n
            right = [n] * n
            stack = []

            # Previous strictly smaller element.
            for i in range(n):
                while stack and nums[stack[-1]] >= nums[i]:
                    stack.pop()
                if stack:
                    left[i] = stack[-1]
                stack.append(i)

            stack.clear()

            # Next smaller-or-equal element.
            for i in range(n - 1, -1, -1):
                while stack and nums[stack[-1]] > nums[i]:
                    stack.pop()
                if stack:
                    right[i] = stack[-1]
                stack.append(i)

            return sum(
                nums[i] * (i - left[i]) * (right[i] - i)
                for i in range(n)
            )

        return sum_of_maxima() - sum_of_minima()
