class Solution {
    private String first;
    private String second;
    private Set<Long> seen;

    public boolean possiblyEquals(String s1, String s2) {
        first = s1;
        second = s2;
        seen = new HashSet<>();

        return dfs(0, 0, 0);
    }

    private boolean dfs(int i, int j, int diff) {
        if (i == first.length() && j == second.length())
            return diff == 0;

        long key = ((long) i << 48) | ((long) j << 32) | (diff & 0xffffffffL);

        if (!seen.add(key))
            return false;

        if (diff <= 0 && i < first.length() && Character.isDigit(first.charAt(i))) {
            int num = 0;

            for (int end = i; end < first.length() && Character.isDigit(first.charAt(end)); ++end) {
                num = num * 10 + first.charAt(end) - '0';

                if (dfs(end + 1, j, diff + num))
                    return true;
            }
        }

        if (diff >= 0 && j < second.length() && Character.isDigit(second.charAt(j))) {
            int num = 0;

            for (int end = j; end < second.length() && Character.isDigit(second.charAt(end)); ++end) {
                num = num * 10 + second.charAt(end) - '0';

                if (dfs(i, end + 1, diff - num))
                    return true;
            }
        }

        if (diff > 0 && j < second.length() && Character.isLetter(second.charAt(j)))
            return dfs(i, j + 1, diff - 1);

        if (diff < 0 && i < first.length() && Character.isLetter(first.charAt(i)))
            return dfs(i + 1, j, diff + 1);

        if (diff == 0 && i < first.length() && j < second.length()
            && Character.isLetter(first.charAt(i))
            && first.charAt(i) == second.charAt(j))
            return dfs(i + 1, j + 1, 0);

        return false;
    }
}
