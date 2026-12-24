class Solution {
    public boolean isAlienSorted(String[] words, String order) {
        for(int i=0;i<words.length-1;i++){
            int len = Math.min(words[i].length(),words[i+1].length());
            boolean diff = false;
            for(int j=0;j<len;j++){
                if((words[i].charAt(j)!=words[i+1].charAt(j))){
                    if(order.indexOf(words[i].charAt(j))>order.indexOf(words[i+1].charAt(j))){
                        return false;
                    }
                    diff = true;
                    break;
                }
            }
            if(!diff && words[i].length()>words[i+1].length()) return false;
        }
        return true;
    }
}