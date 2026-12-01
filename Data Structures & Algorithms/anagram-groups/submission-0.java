class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        List<List<String>> result = new ArrayList<>();
        Map<String,List<String>> map = new HashMap<>();
        for(int i=0;i<strs.length;i++){
            String key = createKey(strs[i]);
                map.putIfAbsent(key,new ArrayList<>());
                map.get(key).add(strs[i]);
        }
        for(Map.Entry<String,List<String>> me:map.entrySet()){
            result.add(me.getValue());
        }
        return result;
        
    }

    public String createKey(String s){
        int arr[] = new int[26];
        StringBuilder sb = new StringBuilder();
        for(char c:s.toCharArray()){
            arr[c-'a']++;
        }
        for(int i=0;i<26;i++){
            if(arr[i]>0){
                sb.append((char)(i+'a')).append(arr[i]);
            }
        }
        return sb.toString();
    }
}