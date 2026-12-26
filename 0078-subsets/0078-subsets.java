class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        int n = nums.length;
        int m = (1<<n); //2 raised to n
        List<List<Integer>> ans = new ArrayList<>();
        for(int i=0;i<m;i++){ //loop from 0 to (2^n)- 1
            List<Integer> a = new ArrayList<>();
            for(int j=0;j<n;j++){ //every number i will have j bits
                if((i>>j)%2==1) a.add(nums[j]); //check every jth bit if its set, then add nums[j] in the array a

            }
            ans.add(a);
        }
        return ans;
    }
}