class Solution {
    static int[] dp;
    public int minCostClimbingStairs(int[] cost) {
        int n=cost.length;
        dp = new int[n];
        Arrays.fill(dp,-1); //mark
        return Math.min(minCost(0,cost),minCost(1,cost));
    }
    private int minCost(int i,int[] cost){ //i-> 0 to n-1. i.e dp=size[n]
        if(i>=cost.length) return 0;
        if(dp[i]!=-1) return dp[i];
        int ans=cost[i]+Math.min(minCost(i+1,cost),minCost(i+2,cost));
        dp[i]=ans;
        return ans;
    }
}