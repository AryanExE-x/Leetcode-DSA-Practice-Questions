class Solution {
    static int[] dp;
    public int nthfibo(int n){
        if(n==0 || n==1) return n;
        if(dp[n]!=0) return dp[n]; //extra (if exits in dp array return that number only)
        int ans= nthfibo(n-1)+nthfibo(n-2);
        dp[n]=ans; //extra (if not in dp array then after computing the ans store it in the array for that specific index) 
        return ans;
    }

    public int fib(int n) {
        dp = new int[n+1]; //from index 0 to n eg. (fibo(6)-> dp[6])
        return nthfibo(n);
    }
}