class Solution {
    public String resultingString(String s) {
        char[] stack = new char[s.length()];
        int size = 0;

        for (int i = 0; i < s.length(); ++i) {
            char ch = s.charAt(i);

            if (size > 0) {
                int diff = Math.abs(stack[size - 1] - ch);

                if (diff == 1 || diff == 25) {
                    --size;
                    continue;
                }
            }

            stack[size++] = ch;
        }

        return new String(stack, 0, size);
    }
}
