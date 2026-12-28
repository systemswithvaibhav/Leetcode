class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];

        // 1. Mark all ranges covered by existing working bulbs
        for (int i = 0; i < n; i++) {
            int v = lights[i];
            if (v > 0) {
                int left = Math.max(0, i - v);
                int right = Math.min(n - 1, i + v);
                diff[left]++;
                diff[right + 1]--;
            }
        }

        // 2. Build prefix sum to determine which positions are already lit
        boolean[] lit = new boolean[n];
        int curr = 0;
        for (int i = 0; i < n; i++) {
            curr += diff[i];
            lit[i] = curr > 0;
        }

        // 3. Greedily cover each unlit position by placing a bulb at i + 1 (covers i, i+1, i+2)
        int added = 0;
        int i = 0;
        while (i < n) {
            if (lit[i]) {
                i++;
            } else {
                added++;
                i += 3;
            }
        }

        return added;
    }
}