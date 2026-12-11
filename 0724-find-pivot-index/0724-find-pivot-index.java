class Solution {
    public int pivotIndex(int[] nums) {
        int n = nums.length;
        int[] pre = new int[n];

        pre[0] = nums[0];
        for(int i=1;i<n;i++) {
            pre[i] = pre[i-1] + nums[i];
        }

        int l = 0, r = 0;

        for(int i=0;i<n;i++) {
            l = (i-1 < 0 ) ? 0 : pre[i-1];
            r = (i == n-1) ? 0 : pre[n-1] - pre[i];

            if(l == r) {
                return i;
            }
        }

        return -1;
    }
}