class Solution {
    public int[] arrayChange(int[] nums, int[][] op) {
        int n = nums.length, m = op.length;
        HashMap<Integer, Integer> map = new HashMap<>();

        for(int i=0;i<n;i++) {
            map.put(nums[i], i);
        }

        for(int i=0;i<m;i++) {
            int val = op[i][0];
            int idx = map.get(val);
            map.remove(val);
            map.put(op[i][1], idx);
        }

        for(int val: map.keySet()) {
            nums[map.get(val)] = val;
        }

        return nums;
    }
}