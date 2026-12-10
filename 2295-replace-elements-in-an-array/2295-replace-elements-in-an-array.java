class Solution {
    public int[] arrayChange(int[] nums, int[][] op) {
        int n = nums.length, m = op.length;
        HashMap<Integer, Integer> map = new HashMap<>();

        for(int i=0;i<n;i++) {
            map.put(nums[i], i);
        }

        for(int[] a: op) {
            int idx = map.get(a[0]);
            map.remove(a[0]);
            map.put(a[1], idx);
        }

        for(int val: map.keySet()) {
            nums[map.get(val)] = val;
        }

        return nums;
    }
}