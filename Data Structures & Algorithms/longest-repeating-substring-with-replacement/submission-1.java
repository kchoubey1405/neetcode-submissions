class Solution {
    int maxFreq = 0;
    public int characterReplacement(String s, int k) {
        int[] arr = new int[26];
        int currCount = 0;
        int maxLength = 0;
        int maxFreq = 0;
        int i=0;
        for(int j=0;j<s.length();j++){
            arr[s.charAt(j)-'A']++;
            maxFreq = Math.max(maxFreq,arr[s.charAt(j)-'A']);
            while(j-i+1 - maxFreq > k){
                arr[s.charAt(i)-'A']--;
                i++;
            }
            maxLength = Math.max(maxLength , j-i+1);
        }
        return maxLength;
    }
}
