class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;
        long[] pref = new long[n + 1];
        long[] csum = new long[n + 1];
        long[] dp = new long[n + 1];

        for (int i = 0; i < n; ++i) {
            pref[i + 1] = pref[i] + nums[i];
            csum[i + 1] = csum[i] + cost[i];
        }

        for (int i = n - 1; i >= 0; --i) {
            dp[i] = Long.MAX_VALUE;

            for (int end = i + 1; end <= n; ++end) {
                long curr = pref[end] * (csum[end] - csum[i])
                    + (long) k * (csum[n] - csum[i])
                    + dp[end];

                dp[i] = Math.min(dp[i], curr);
            }
        }

        return dp[0];
    }
}
