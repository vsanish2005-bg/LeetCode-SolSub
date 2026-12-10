import java.util.HashMap;

class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer, Integer> pos = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            pos.put(nums[i], i);
        }

        for (int[] op : operations) {
            int old = op[0], newVal = op[1];

            int idx = pos.get(old);
            nums[idx] = newVal;

            pos.remove(old);
            pos.put(newVal, idx);
        }

        return nums;
    }
}
