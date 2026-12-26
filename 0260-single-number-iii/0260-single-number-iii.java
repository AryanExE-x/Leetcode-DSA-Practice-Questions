class Solution {
    public int[] singleNumber(int[] arr) {
        int xor=0;
        for(int el : arr){
            xor^=el;
        }
        int mask = (xor&(xor-1))^(xor); //rightmost set bit mask of xor
        int bucket1=0;
        int bucket2=0;
        for(int el : arr){
            if((el&mask)!=0) bucket1^=el;
            else bucket2^=el;
        }       
        int[] ans = new int[]{bucket1,bucket2};
        Arrays.sort(ans);
        return ans;
    }
}