class Solution {
    public long maxProduct(int[] nums) {
        long max = 0;
        long max2 = 0;

        for (int num: nums) {
            long value = Math.abs((long) num);

            if (value > max) {
                max2 = max;
                max = value;
            } else if (value > max2) {
                max2 = value;
            }
        }

        return max * max2 * 100000L;
    }
}
