class TimeMap {
    Map<String, ArrayList<TimestampValue>> map;
    public TimeMap() {
        map = new HashMap<>();
    }
    
    public void set(String key, String value, int timestamp) {
        if(!map.containsKey(key)){
            map.put(key, new ArrayList<TimestampValue>());
        }
        ArrayList<TimestampValue> list = map.get(key);
        list.add(new TimestampValue(timestamp,value));
        map.put(key,list);
    }
    
    public String get(String key, int timestamp) {
        if(!map.containsKey(key)) return "";
        ArrayList<TimestampValue> list = map.get(key);
        int left = 0;
        int right = list.size()-1;
        String ans = "";
        while(left<=right){
            int mid = left +(right-left)/2;
            if(list.get(mid)!=null && list.get(mid).timestamp<=timestamp){
                ans = list.get(mid).value;
                left = mid+1;
            }else{
                right = mid-1;
            }
        }
        return ans;
    }
}
class TimestampValue{
    public int timestamp;
    public String value;
    public TimestampValue(int timestamp , String value){
        this.timestamp = timestamp;
        this.value = value;
    }
}
