class Solution {
    public String reorganizeString(String s) {
        int freq[] = new int[26];
        int maxFreq = 0;
        char maxChar = 0;
        for(char c:s.toCharArray()){
            freq[c-'a']++;
            if(freq[c-'a']>maxFreq){
                maxFreq = freq[c-'a'];
                maxChar = c;
            }
        }
        int n = s.length();
        if(maxFreq>(n+1)/2) return "";
        char[] result = new char[n];
        int index = 0;
        while(freq[maxChar-'a']>0){
            result[index] = maxChar;
            index+=2;
            freq[maxChar-'a']--;
        }
        for(int i=0;i<26;i++){
            while(freq[i]>0){
               if(index>=n){
                index=1;
               }
               result[index] = (char)(i+'a');
               index+=2;
               freq[i]--;
            }
        }
        return new String(result);
    }
}