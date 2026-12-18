class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;
        long[] prefNums = new long[n + 1];
        long[] prefCost = new long[n + 1];
        for (int i = 0; i < n; i++) {
            prefNums[i + 1] = prefNums[i] + nums[i];
            prefCost[i + 1] = prefCost[i] + cost[i];
        }

        long[] sufCost = new long[n + 1];
        for (int i = n - 1; i >= 0; i--) {
            sufCost[i] = sufCost[i + 1] + cost[i];
        }

        long[] dp = new long[n + 1];
        java.util.Arrays.fill(dp, Long.MAX_VALUE / 4);
        dp[n] = 0;

        for (int i = n - 1; i >= 0; i--) {
            long minVal = Long.MAX_VALUE / 4;
            for (int r = i; r < n; r++) {
                long subCost = prefCost[r + 1] - prefCost[i];
                long term1 = (prefNums[r + 1] + k) * subCost;
                long term2 = k * sufCost[r + 1];
                long cur = term1 + term2 + dp[r + 1];
                if (cur < minVal) {
                    minVal = cur;
                }
            }
            dp[i] = minVal;
        }

        return dp[0];
    }
}