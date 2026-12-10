class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        Map<Integer, Integer> indexMap = new HashMap<>();
        int n = nums.length;
        int m = operations.length;

        for (int i = 0; i < n; i++) {
            indexMap.put(nums[i], i);
        }

        for (int[] operation: operations) {
            int oldVal = operation[0];
            int newVal = operation[1];

            int index = indexMap.get(oldVal);
            nums[index] = newVal;

            indexMap.remove(oldVal);
            indexMap.put(newVal, index);
        }

        return nums;
    }
}
