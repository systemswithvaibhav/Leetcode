import java.util.Arrays;

class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;
        long[] preNums = new long[n + 1];
        long[] preCost = new long[n + 1];

        for (int i = 0; i < n; i++) {
            preNums[i + 1] = preNums[i] + nums[i];
            preCost[i + 1] = preCost[i] + cost[i];
        }

        long totalCost = preCost[n];
        long[] dp = new long[n + 1];
        Arrays.fill(dp, Long.MAX_VALUE);
        dp[0] = 0;

        for (int r = 1; r <= n; r++) {
            for (int l = 0; l < r; l++) {
                long subCost = preNums[r] * (preCost[r] - preCost[l])
                             + (long) k * (totalCost - preCost[l]);
                dp[r] = Math.min(dp[r], dp[l] + subCost);
            }
        }

        return dp[n];
    }
}