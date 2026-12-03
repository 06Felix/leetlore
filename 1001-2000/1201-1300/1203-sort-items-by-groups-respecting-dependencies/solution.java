class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        int[] belong = group.clone();
        int total = m;

        for (int i = 0; i < n; ++i)
            if (belong[i] == -1)
                belong[i] = total++;

        List<List<Integer>> items = new ArrayList<>();
        List<List<Integer>> groups = new ArrayList<>();

        for (int i = 0; i < n; ++i)
            items.add(new ArrayList<>());

        for (int i = 0; i < total; ++i)
            groups.add(new ArrayList<>());

        int[] itemDeg = new int[n];
        int[] grpDeg = new int[total];

        for (int i = 0; i < n; ++i) {
            for (int prev : beforeItems.get(i)) {
                items.get(prev).add(i);
                ++itemDeg[i];

                if (belong[prev] != belong[i]) {
                    groups.get(belong[prev]).add(belong[i]);
                    ++grpDeg[belong[i]];
                }
            }
        }

        int[] itemOrd = topo(items, itemDeg);
        int[] grpOrd = topo(groups, grpDeg);

        if (itemOrd.length != n || grpOrd.length != total)
            return new int[0];

        List<List<Integer>> bucket = new ArrayList<>();

        for (int i = 0; i < total; ++i)
            bucket.add(new ArrayList<>());

        for (int item : itemOrd)
            bucket.get(belong[item]).add(item);

        int[] ans = new int[n];
        int pos = 0;

        for (int grp : grpOrd)
            for (int item : bucket.get(grp))
                ans[pos++] = item;

        return ans;
    }

    private int[] topo(List<List<Integer>> adj, int[] degree) {
        int n = degree.length;
        int[] order = new int[n];
        int[] queue = new int[n];
        int head = 0;
        int tail = 0;
        int count = 0;

        for (int i = 0; i < n; ++i)
            if (degree[i] == 0)
                queue[tail++] = i;

        while (head < tail) {
            int node = queue[head++];
            order[count++] = node;

            for (int next : adj.get(node)) {
                --degree[next];

                if (degree[next] == 0)
                    queue[tail++] = next;
            }
        }

        return count == n ? order : new int[0];
    }
}
