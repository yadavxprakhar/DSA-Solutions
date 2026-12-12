class Solution {
    public long maxProduct(int[] nums) {
        int maxEl = Integer.MIN_VALUE;
        int secondMaxEl = Integer.MIN_VALUE;

        for (int i = 0; i < nums.length; i++) {
            int abs = Math.abs(nums[i]);
            if (abs > maxEl) {
                secondMaxEl = maxEl;
                maxEl = abs;
            } else if (abs > secondMaxEl) {
                secondMaxEl = abs;
            }
        }

        return 1L * maxEl * secondMaxEl * 100000L;
    }
}