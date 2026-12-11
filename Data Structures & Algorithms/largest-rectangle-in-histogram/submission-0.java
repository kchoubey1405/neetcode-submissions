class Solution {
    public int largestRectangleArea(int[] heights) {
        Stack<Integer> stack = new Stack<>();
        int maxArea = 0;
        int n = heights.length;
        for(int i=0;i<=heights.length;i++){
            while(!stack.isEmpty() && (i==n || heights[stack.peek()]>=heights[i])){
               int h = heights[stack.peek()];
                stack.pop();
                int w = stack.isEmpty()?i:i-stack.peek()-1;
                maxArea = Math.max(maxArea,h*w);
            }
            
            stack.push(i);
        }
        return maxArea;
    }
}
