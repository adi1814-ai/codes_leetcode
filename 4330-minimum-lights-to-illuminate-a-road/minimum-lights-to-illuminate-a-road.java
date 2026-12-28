class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];

        for (int i = 0; i < n; i++) {
            int v = lights[i];
            if (v > 0) {
                int left = Math.max(0, i - v);
                int right = Math.min(n - 1, i + v);
                diff[left] += 1;
                diff[right + 1] -= 1;
            }
        }

        int added = 0;
        int cov = 0;

        for (int i = 0; i < n; i++) {
            cov += diff[i];
            if (cov == 0) {
                added++;
                int end = Math.min(n - 1, i + 2);
                cov += 1;
                diff[end + 1] -= 1;
            }
        }

        return added;
    }
}