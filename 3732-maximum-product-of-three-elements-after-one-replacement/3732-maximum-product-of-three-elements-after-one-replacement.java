class Solution {
    public long maxProduct(int[] nums) {
        Arrays.sort(nums);

        int n = nums.length;
        long m1 = (long) (Math.pow(10, 5) * nums[0] * nums[n-1]) * (-1);
        long m2 = (long) (Math.pow(10, 5) * nums[0] * nums[1]);
        long m3 = (long) (Math.pow(10, 5) * nums[n-2] * nums[n-1]);

        return Math.max(m1, Math.max(m2, m3));
    }
}