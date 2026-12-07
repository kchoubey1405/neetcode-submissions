class Solution {
    public String minWindow(String s, String t) {
        int[] arr=new int[256];
        for(int i=0;i<t.length();i++){
            arr[t.charAt(i)-'A']++;
        }
        int count = 0;
        String minWindowSubstring = "";
        int minWindowLength = Integer.MAX_VALUE;
        int start = 0;
        int minStart = 0;
        for(int i=0;i<s.length();i++){
            if(arr[s.charAt(i)-'A']>0) count++;
            arr[s.charAt(i)-'A']--;
            while(count==t.length()){
                if(i-start+1<minWindowLength){
                    minWindowLength = i-start+1;
                    minStart = start;
                }
                arr[s.charAt(start)-'A']++;
                if(arr[s.charAt(start)-'A']>0){
                    count--;
                }
                start++;
            }
        }
        return minWindowLength!=Integer.MAX_VALUE?s.substring(minStart,minStart+minWindowLength):"";
    }
}
