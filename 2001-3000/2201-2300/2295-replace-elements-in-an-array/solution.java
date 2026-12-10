class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        Map<Integer, Integer> index = new HashMap<>();

        for (int i = 0; i < nums.length; ++i)
            index.put(nums[i], i);

        for (int[] op : operations) {
            int pos = index.remove(op[0]);
            nums[pos] = op[1];
            index.put(op[1], pos);
        }

        return nums;
    }
}
