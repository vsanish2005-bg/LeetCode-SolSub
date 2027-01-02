class Solution {
    public int secondHighest(String s) {
        int firstMax = -1;
        int secondMax = -1;

        for (char c : s.toCharArray()) {
            if (Character.isDigit(c)) {
                int digit = c - '0';

                if (digit > firstMax) {
                    secondMax = firstMax;
                    firstMax = digit;
                } else if (secondMax < digit && digit < firstMax) {
                    secondMax = digit;
                }
            }
        }

        return secondMax;
    }
}
