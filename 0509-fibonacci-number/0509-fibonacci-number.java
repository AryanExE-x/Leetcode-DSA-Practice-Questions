class Solution {
    static int[] dp;

    public int nthfibo(int n){
        if(n==0 || n==1) return n;
        if(dp[n]!=0) return dp[n]; //extra
        int ans= nthfibo(n-1)+nthfibo(n-2);
        dp[n]=ans; //extra 
        return ans;
    }

    public int fib(int n) {
        dp = new int[n+1]; //from index 0 to n
        return nthfibo(n);
    }
}