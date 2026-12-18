class Solution {
    public static int gcd(int a, int b){
        if(b==0) return a;
        return gcd(b,a%b);
    }

    public static long countPairs(int[] arr, int k){
        HashMap<Integer,Integer> map = new HashMap<>();

        long pairs=0;

        for(int el : arr){
            int x = gcd(el,k);

            for(int key : map.keySet()){
                if((long)x*key%k==0){
                    pairs+=map.get(key);
                }
            }

            map.put(x,map.getOrDefault(x,0)+1);
        }

        return pairs;
    }
}