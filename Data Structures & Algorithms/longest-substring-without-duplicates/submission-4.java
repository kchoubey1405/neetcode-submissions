class Solution {
    public int lengthOfLongestSubstring(String s) {
        int n = s.length();
        if(n==0 || n==1) return n;
        int maxLength =0;
        Map<Character,Integer> map = new HashMap<>();
        int start = 0;
        for(int i=0;i<n;i++){
            if(map.containsKey(s.charAt(i))){
                start = Math.max(start,map.get(s.charAt(i))+1);
            }
            map.put(s.charAt(i),i);
            maxLength = Math.max(maxLength, i-start+1);
        }
        return maxLength;
    }
}
