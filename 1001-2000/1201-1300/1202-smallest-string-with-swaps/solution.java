class Solution {
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();
        int[] parent = new int[n];
        int[] size = new int[n];

        for (int i = 0; i < n; ++i) {
            parent[i] = i;
            size[i] = 1;
        }

        for (List<Integer> pair : pairs) {
            int first = find(parent, pair.get(0));
            int second = find(parent, pair.get(1));

            if (first == second)
                continue;

            if (size[first] < size[second]) {
                int temp = first;
                first = second;
                second = temp;
            }

            parent[second] = first;
            size[first] += size[second];
        }

        int[][] freq = new int[n][26];

        for (int i = 0; i < n; ++i)
            ++freq[find(parent, i)][s.charAt(i) - 'a'];

        StringBuilder ans = new StringBuilder(n);

        for (int i = 0; i < n; ++i) {
            int root = find(parent, i);

            for (int ch = 0; ch < 26; ++ch) {
                if (freq[root][ch] > 0) {
                    ans.append((char) ('a' + ch));
                    --freq[root][ch];
                    break;
                }
            }
        }

        return ans.toString();
    }

    private int find(int[] parent, int node) {
        while (parent[node] != node) {
            parent[node] = parent[parent[node]];
            node = parent[node];
        }

        return node;
    }
}
