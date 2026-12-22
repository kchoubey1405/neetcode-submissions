class Solution {
    public boolean makesquare(int[] matchsticks) {
        int[] sides = new int[4];
        Arrays.sort(matchsticks);
        int sum = 0;
        for(int i:matchsticks){
            sum+=i;
        }
        if(sum%4!=0) return false;
        if(makesquare(matchsticks,sides,matchsticks.length-1,sum/4)){
            return true;
        }
        return false;
    }
    public boolean makesquare(int[] matchsticks, int[] sides , int ind, int target) {
        if(ind<0) return true;
        int curr = matchsticks[ind];
        for(int i=0;i<4;i++){
            if(sides[i] + curr > target) continue;
            sides[i]+=curr;
            if(makesquare(matchsticks,sides,ind-1,target)){
                return true;
            }
            sides[i]-=curr;
        }
        return false;
    }
}