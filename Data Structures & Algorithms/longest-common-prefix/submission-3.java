class Solution {
    public String longestCommonPrefix(String[] strs) {
        int index = 0;
        for(char c:strs[0].toCharArray()){
            for(int i=1;i<strs.length;i++){
                if(strs[i].length()<=index || c!=strs[i].charAt(index)){
                    return strs[0].substring(0,index);
                }
            }
            index++;
        }
        return strs[0].substring(0,index);
    }
    
}