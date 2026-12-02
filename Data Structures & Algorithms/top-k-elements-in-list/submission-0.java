class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer,Integer> map = new HashMap<>();
        for(int i=0;i<nums.length;i++){
            map.put(nums[i],map.getOrDefault(nums[i],0)+1);
        }
        List<Integer>[] bucket = new ArrayList[nums.length+1];
        for(Map.Entry<Integer,Integer> me:map.entrySet()){
            if(bucket[me.getValue()]==null){
                bucket[me.getValue()] = new ArrayList<>();
            }
            bucket[me.getValue()].add(me.getKey());
        }
        int[] result = new int[k];
        int index=0;
        for(int i=nums.length;i>=1;i--){
            if(bucket[i]==null) continue;
            for(int num:bucket[i]){
                result[index++] = num;
                if(index==k) return result;
            }
            
        }
        return result;
    }
}
