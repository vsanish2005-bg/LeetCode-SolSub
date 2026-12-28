class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];

        for (int i = 0; i < n; i++) {
            int v = lights[i];

            if (v > 0) {
                diff[Math.max(0, i - v)]++;
                diff[Math.min(n, i + v + 1)]--;
            }
        }

        diff[n]++;

        int isLit = 0;
        int segLen = 0;
        int ans = 0;

        for (int d : diff) {
            isLit += d;

            if (isLit > 0) {
                ans += (segLen + 2) / 3;
                segLen = 0;
            } else {
                segLen++;
            }
        }

        return ans;
    }
}
