class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        boolean[][] allowed = new boolean[128][128];

        for (char[] map : mappings)
            allowed[map[0]][map[1]] = true;

        int n = s.length();
        int m = sub.length();

        for (int i = 0; i + m <= n; ++i) {
            int j = 0;

            while (j < m) {
                char old = sub.charAt(j);
                char next = s.charAt(i + j);

                if (old != next && !allowed[old][next])
                    break;

                ++j;
            }

            if (j == m)
                return true;
        }

        return false;
    }
}
