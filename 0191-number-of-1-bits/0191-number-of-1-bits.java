class Solution {
    public int hammingWeight(int n) {
        int count =0;
        for(int i=0;i<31;i++){ //logn
            if((n>>i)%2 !=0) //check number of set bits
                count++;
        }
        return count;
    }
}