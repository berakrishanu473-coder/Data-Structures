class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long mad = Integer.MAX_VALUE;
        int mai = -1;
        long[] pre = new long[n];
        pre[0] = nums[0];

        for(int i=1;i<n;i++) {
            pre[i] = nums[i] + pre[i-1];
        }

        for(int i=0;i<n;i++) {
            long val = (n - i - 1) != 0 ? Math.abs((pre[i] / (i+1)) - ((pre[n-1] - pre[i]) / (n - i - 1))) :
                                         Math.abs((pre[i] / (i+1)) - 0);

            if(val < mad) {
                mad = val;
                mai = i;
            }
        }

        return mai;
    }
}