from typing import List

class Solution:
    def toggleLightBulbs(self, bulbs: List[int]) -> List[int]:
        state = [0] * 101

        for bulb in bulbs:
            state[bulb] ^= 1

        result = []
        for bulb in range(1, 101):
            if state[bulb] == 1:
                result.append(bulb)

        return result
