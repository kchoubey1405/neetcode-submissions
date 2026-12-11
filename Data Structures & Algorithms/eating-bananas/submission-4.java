class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int left = 1;
        int right = findMax(piles);
        while(left<=right){
            int mid = left + (right-left)/2;
            long total = totalTimeToEatBanana(piles ,mid);
            if(total<=h){
                right = mid-1;
            }else{
                left = mid+1;
            }
        }
        return left;
    }

    public int findMax(int[] piles){
        int max = 0;
        for(int i:piles){
            max = Math.max(max,i);
        }
        return max;
    }
    public long totalTimeToEatBanana(int[] piles , int k){
        long total = 0;
        for(int i:piles){
            total+=(i/k) + (i % k == 0 ? 0 : 1);
        }
        return total;
    }
}
