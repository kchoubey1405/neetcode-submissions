class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int arr[] = new int[26];
        for(int i=0;i<s1.length();i++){
            arr[s1.charAt(i)-'a']++;
        }
        int curr[] = new int[26];
        int i = 0;
        int j = i+s1.length();
        while(j<=s2.length()){
            Arrays.fill(curr,0);
            calculateFreq(s2.substring(i,j),curr);
            if(check(arr,curr)) return true;
            i++;
            j++;
        }
        return false;
    }

    public boolean check(int arr[] , int curr[]){
        for(int i=0;i<26;i++){
            if(arr[i]!=curr[i]) return false;
        }
        return true;
    }
    public void calculateFreq(String s, int[] arr){
        for(int i=0;i<s.length();i++){
            arr[s.charAt(i)-'a']++;
        }
    }
}
