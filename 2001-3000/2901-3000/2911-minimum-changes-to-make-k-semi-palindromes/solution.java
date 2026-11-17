class Solution {
    public int minimumChanges(String s, int k) {
        int n = s.length();
        int inf = 1_000_000;
        char[] text = s.toCharArray();
        int[][] cost = new int[n][n];

        for (int left = 0; left < n; ++left) {
            for (int right = left + 1; right < n; ++right) {
                int size = right - left + 1;
                cost[left][right] = inf;

                for (int gap = 1; gap < size; ++gap) {
                    if (size % gap != 0)
                        continue;

                    cost[left][right] = Math.min(
                        cost[left][right],
                        getCost(text, left, right, gap)
                    );
                }
            }
        }

        int[][] dp = new int[k + 1][n + 1];

        for (int[] row : dp)
            Arrays.fill(row, inf);

        dp[0][0] = 0;

        for (int part = 1; part <= k; ++part) {
            for (int end = part * 2; end <= n; ++end) {
                for (int start = (part - 1) * 2; start <= end - 2; ++start)
                    dp[part][end] = Math.min(
                        dp[part][end],
                        dp[part - 1][start] + cost[start][end - 1]
                    );
            }
        }

        return dp[k][n];
    }

    private int getCost(char[] text, int left, int right, int gap) {
        int ans = 0;

        for (int off = 0; off < gap; ++off) {
            int first = left + off;
            int last = right - gap + 1 + off;

            while (first < last) {
                if (text[first] != text[last])
                    ++ans;

                first += gap;
                last -= gap;
            }
        }

        return ans;
    }
}
