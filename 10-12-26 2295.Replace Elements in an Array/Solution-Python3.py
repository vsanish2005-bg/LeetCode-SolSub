class Solution:
    def arrayChange(self, nums: List[int], operations: List[List[int]]) -> List[int]:
        pos = {}

        for i, num in enumerate(nums):
            pos[num] = i

        for old, new in operations:
            idx = pos[old]
            nums[idx] = new

            del pos[old]
            pos[new] = idx

        return nums
