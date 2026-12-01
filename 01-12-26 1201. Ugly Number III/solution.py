from math import gcd

class Solution:
    def nthUglyNumber(self, n: int, a: int, b: int, c: int) -> int:
        low, high = 1, n * min(a, b, c)

        def lcm_cap(x: int, y: int) -> int:
            reduced = x // gcd(x, y)
            return high + 1 if reduced > high // y else reduced * y

        ab = lcm_cap(a, b)
        ac = lcm_cap(a, c)
        bc = lcm_cap(b, c)
        abc = lcm_cap(ab, c)

        def count_divisible(x: int) -> int:
            return (x // a + x // b + x // c
                    - x // ab - x // ac - x // bc
                    + x // abc)

        while low < high:
            mid = low + (high - low) // 2
            if count_divisible(mid) >= n:
                high = mid
            else:
                low = mid + 1
        return low
