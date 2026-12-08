class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long total = 0;

        for (int num : nums)
            total += num;

        long sum = 0;
        long best = Long.MAX_VALUE;
        int ans = 0;

        for (int i = 0; i < n; ++i) {
            sum += nums[i];

            long left = sum / (i + 1);
            long right = i == n - 1 ? 0 : (total - sum) / (n - i - 1);
            long diff = Math.abs(left - right);

            if (diff < best) {
                best = diff;
                ans = i;
            }
        }

        return ans;
    }
}
