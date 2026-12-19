from typing import List
from itertools import accumulate

class Solution:
    def isPrefixString(self, s: str, words: List[str]) -> bool:
        return s in accumulate(words)
