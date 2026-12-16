class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;

        int[] pre = new int[n];
        int[] suf = new int[n];
        pre[0] = 1;
        suf[n-1] = 1;

        for(int i=1;i<n;i++) {
            if(nums[i-1] <= nums[i]) {
                pre[i] = 1 + pre[i-1];
            } else {
                pre[i] = 1;
            }
        }

        for(int i=n-2;i>=0;i--) {
            if(nums[i+1] >= nums[i]) {
                suf[i] = 1 + suf[i+1];
            } else {
                suf[i] = 1;
            }
        }

        int ans = 1;

        for(int i=0;i<n;i++) {
            int l = i - 1 < 0 ? 0 : pre[i-1];
            int r = i + 1 >= n ? 0 : suf[i+1];

            ans = Math.max(ans, Math.max(l+1, r+1));

            if(i > 0 && i < n-1 && nums[i-1] <= nums[i+1]) {
                ans = Math.max(ans, l+r+1);
            }
        }

        return ans;
    }
}