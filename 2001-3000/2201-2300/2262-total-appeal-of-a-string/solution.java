class Solution {
    public long appealSum(String s) {
        int[] last = new int[26];
        long sum = 0;
        long ans = 0;

        for (int i = 0; i < s.length(); ++i) {
            int idx = s.charAt(i) - 'a';

            sum += i + 1 - last[idx];
            ans += sum;
            last[idx] = i + 1;
        }

        return ans;
    }
}
