class Solution {
    public int minCost(int[] cost, int idx, int n, int[] dp) {
        if(idx >= n) {
            return 0;
        }

        if(dp[idx] != -1) {
            return dp[idx];
        }

        int s1 = cost[idx] + minCost(cost, idx+1, n, dp);
        int s2 = cost[idx] + minCost(cost, idx+2, n, dp);

        return dp[idx] = Math.min(s1, s2);
    }
    public int minCostClimbingStairs(int[] cost) {
        int n = cost.length;
        int[] dp = new int[n];
        Arrays.fill(dp, -1);

        int s1 = minCost(cost, 0, n, dp);
        int s2 = minCost(cost, 1, n, dp);

        return Math.min(s1, s2);
    }
}