class Solution {
    public boolean isPalindrome(String s) {
        int l=0;
        int r = s.length()-1;
        while(l<r){
            char lc = s.charAt(l);
            char rc = s.charAt(r);
            if(Character.isLetterOrDigit(lc)){
                if(Character.isUpperCase(lc)){
                    lc = Character.toLowerCase(lc);
                }
            }else{
                l++;
                continue;
            }
            if(Character.isLetterOrDigit(rc)){
                if(Character.isUpperCase(rc)){
                    rc = Character.toLowerCase(rc);
                }
            }else{
                r--;
                continue;
            }
            if(lc!=rc) return false;
            l++;
            r--;
        }
        return true;
    }
}
