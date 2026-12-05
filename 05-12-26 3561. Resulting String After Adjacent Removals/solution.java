class Solution {
    public String resultingString(String s) {
        char[] stack = new char[s.length()];
        int size = 0;

        for (int i = 0; i < s.length(); i++) {
            char current = s.charAt(i);

            if (size > 0) {
                int diff = Math.abs(current - stack[size - 1]);

                if (diff == 1 || diff == 25) {
                    size--;
                    continue;
                }
            }

            stack[size++] = current;
        }

        return new String(stack, 0, size);
    }
}
