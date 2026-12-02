class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> set = new HashSet<>();
        for(int i:nums){
            set.add(i);
        }
        int maxCount = 0;
        for(int i:set){
            if(!set.contains(i-1)){
                int temp = i;
                int count = 1;
                while(set.contains(temp+1)){
                    count++;
                    temp+=1;
                }
                maxCount = Math.max(maxCount,count);
            }
        }
        return maxCount;
    }
}
