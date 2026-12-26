import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int[] state = new int[101];

        for (int bulb : bulbs) {
            state[bulb] ^= 1;
        }

        List<Integer> result = new ArrayList<>();
        for (int bulb = 1; bulb <= 100; bulb++) {
            if (state[bulb] == 1) {
                result.add(bulb);
            }
        }

        return result;
    }
}
