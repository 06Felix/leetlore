class Solution {
    public int[] findSubtreeSizes(int[] parent, String s) {
        int n = parent.length;
        int[] head = new int[n];
        int[] next = new int[n];
        int[] last = new int[26];
        int[] prev = new int[n];
        int[] par = parent.clone();
        int[] order = new int[n];
        int[] stack = new int[n * 2];

        Arrays.fill(head, -1);
        Arrays.fill(last, -1);

        for (int i = 1; i < n; ++i) {
            next[i] = head[parent[i]];
            head[parent[i]] = i;
        }

        int top = 0;
        int pos = 0;
        stack[top++] = 0;

        while (top > 0) {
            int node = stack[--top];

            if (node < 0) {
                node = ~node;
                last[s.charAt(node) - 'a'] = prev[node];
                continue;
            }

            int idx = s.charAt(node) - 'a';
            prev[node] = last[idx];

            if (prev[node] != -1)
                par[node] = prev[node];

            last[idx] = node;
            order[pos++] = node;
            stack[top++] = ~node;

            for (int child = head[node]; child != -1; child = next[child])
                stack[top++] = child;
        }

        int[] ans = new int[n];
        Arrays.fill(ans, 1);

        for (int i = n - 1; i > 0; --i)
            ans[par[order[i]]] += ans[order[i]];

        return ans;
    }
}
