class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];

        for (int i = 0; i < n; i++) {
            int v = lights[i];
            if (v > 0) {
                int left = Math.max(0, i - v);
                int right = Math.min(n, i + v + 1);
                diff[left]++;
                diff[right]--;
            }
        }

        int lit = 0;
        int ans = 0;
        int i = 0;
        int idx = 0;

        while (i < n) {
            while (idx <= i) {
                lit += diff[idx];
                idx++;
            }
            if (lit > 0) {
                i++;
            } else {
                ans++;
                i += 3;
            }
        }

        return ans;
    }
}