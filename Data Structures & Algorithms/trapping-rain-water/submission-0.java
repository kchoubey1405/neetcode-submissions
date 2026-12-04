class Solution {
    public int trap(int[] height) {
        int l = 0;
        int r = height.length-1;
        int leftMost = 0;
        int rightMost = 0;
        int total = 0;
        while(l<=r){
            if(height[l]<height[r]){
                if(height[l]>leftMost){
                    leftMost = height[l];
                }else{
                    total+=leftMost-height[l];
                }
                l++;
            }else{
                if(height[r]>rightMost){
                    rightMost = height[r];
                }else{
                    total+=rightMost-height[r];
                }
                r--;
            }
        }
        return total;
    }
}
