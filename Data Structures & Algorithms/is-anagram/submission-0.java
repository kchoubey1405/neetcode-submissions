class Solution {
    public boolean isAnagram(String s, String t) {
        int m = s.length();
        int n = t.length();
        if(m!=n) return false;
        int[] c = new int[26];
        for(int i=0;i<m;i++){
            c[s.charAt(i)-'a']++;
            c[t.charAt(i)-'a']--;
        }
        for(int i:c){
            if(i!=0) return false;
        }
    return true;
    }
}
