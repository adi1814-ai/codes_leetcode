class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;
        long[] prefNums = new long[n + 1];
        long[] prefCost = new long[n + 1];

        for (int i = 0; i < n; i++) {
            prefNums[i + 1] = prefNums[i] + nums[i];
            prefCost[i + 1] = prefCost[i] + cost[i];
        }

        long totalCost = prefCost[n];
        long[] dp = new long[n + 1];
        dp[n] = 0L;

        for (int i = n - 1; i >= 0; i--) {
            long suffixPenalty = (long) k * (totalCost - prefCost[i]);
            long best = Long.MAX_VALUE;

            for (int j = i; j < n; j++) {
                long subCost = prefCost[j + 1] - prefCost[i];
                long cur = prefNums[j + 1] * subCost + suffixPenalty + dp[j + 1];
                if (cur < best) {
                    best = cur;
                }
            }
            dp[i] = best;
        }

        return dp[0];
    }
}