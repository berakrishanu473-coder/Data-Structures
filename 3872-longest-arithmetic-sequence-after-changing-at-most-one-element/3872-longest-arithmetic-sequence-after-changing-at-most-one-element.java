class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        int[] L = new int[n];
        int[] R = new int[n];

        if(n <= 2) return n;

        L[0] = 1;
        int d1 = nums[1] - nums[0];
        R[n - 1] = 1;
        int d2 = nums[n - 1] - nums[n - 2];

        for (int i = 1; i < n; i++) {
            if (d1 == (nums[i] - nums[i - 1])) {
                L[i] = 1 + L[i - 1];
            } else {
                L[i] = 2;
                d1 = nums[i] - nums[i - 1];
            }
        }

        for (int i = n - 2; i >= 0; i--) {
            if (d2 == (nums[i + 1] - nums[i])) {
                R[i] = 1 + R[i + 1];
            } else {
                R[i] = 2;
                d2 = nums[i + 1] - nums[i];
            }
        }

        int max = 1;

        for (int i = 0; i < n; i++) {
            int l = i <= 0 ? 0 : L[i - 1];
            int r = i >= n - 1 ? 0 : R[i + 1];

            max = Math.max(max, Math.max(l + 1, r + 1));

            if (i > 0 && i < n - 1) {
                int val = (nums[i + 1] - nums[i - 1]);
                if (val % 2 == 0) {
                    int d = val / 2;

                    int left = 1;
                    int right = 1;

                    if (i > 1 && d == nums[i - 1] - nums[i - 2]) {
                        left = l;
                    }

                    if (i < n - 2 && d == nums[i + 2] - nums[i + 1]) {
                        right = r;
                    }

                    max = Math.max(max, left + right + 1);
                }
            }
        }

        return max;
    }
}