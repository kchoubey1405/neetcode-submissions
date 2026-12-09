class Solution {
    public int carFleet(int target, int[] position, int[] speed) {
        int[][] arr = new int[position.length][2];
        for(int i=0;i<position.length;i++){
            arr[i][0] = position[i];
            arr[i][1] = speed[i];
        }
        Arrays.sort(arr, (a,b) -> Integer.compare(b[0],a[0]));
        double max = 0;
        int fleet=0;
        for(int i=0;i<position.length;i++){
            if(i==0){
                max = (double)(target-arr[i][0])/arr[i][1];
                fleet++;
                continue;
            }
            double t = (double)(target-arr[i][0])/arr[i][1];
            if(t>max){
                max = t;
                fleet++;
            }
        }
        return fleet;
    }
}
