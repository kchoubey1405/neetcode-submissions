class Solution {
    public int maxArea(int[] heights) {
        int left = 0;
        int right = heights.length-1;
        int max = 0;
        while(left<right){
            int w = right-left;
            if(heights[left]<heights[right]){             
                int h = heights[left];
                max = Math.max(max, h*w);
                left++;
            }else{
                int h = heights[right];
                max = Math.max(max, h*w);
                right--;
            }
        }
        return max;
    }
}
