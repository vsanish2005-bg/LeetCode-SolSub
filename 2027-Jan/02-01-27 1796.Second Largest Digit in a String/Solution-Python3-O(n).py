class Solution:
    def secondHighest(self, s: str) -> int:
        first_max, second_max = -1, -1

        for c in s:
            if c.isdigit():
                digit = int(c)

                if digit > first_max:
                    second_max = first_max
                    first_max = digit
                elif second_max < digit < first_max:
                    second_max = digit

        return second_max
