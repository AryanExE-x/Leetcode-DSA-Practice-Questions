class Solution {
    public int nthfibo(int n){
        if(n==0 || n==1) return n;
        int ans= nthfibo(n-1)+nthfibo(n-2);
        return ans;
    }

    public int fib(int n) {
        return nthfibo(n);
    }
}