class Solution {
    public int lengthOfLongestSubstring(String s) {
        int i=0,j=0,maxLen=1;
        HashSet<Character> set = new HashSet<>();
        if(s.length()==0) return 0;
        while(j<s.length()){
            char ch = s.charAt(j);
            if(!set.contains(ch)){
                set.add(ch);
                j++;
            }
            else{
                int len=j-i;
                maxLen=Math.max(len,maxLen);
                while(s.charAt(i)!=s.charAt(j)){
                    set.remove(s.charAt(i));
                    i++;
                }
                i++;
                j++;
            }
        }
        int len=j-i;
        maxLen=Math.max(len,maxLen);
        return maxLen;
    }
}