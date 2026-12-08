class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        Stack<Integer> stack = new Stack<>();
        for(int i:asteroids){
            if(i<0){
                int val = Math.abs(i);
                
                while(!stack.isEmpty() && stack.peek() > 0 && val>stack.peek()){
                    stack.pop();
                }
                if(!stack.isEmpty() && val==stack.peek()){
                    stack.pop();
                    continue;
                }
                if(!stack.isEmpty() && val<stack.peek()){
                    continue;
                }else{
                    stack.push(i);
                }
            }else{
                stack.push(i);
            }
        }
       int[] result = new int[stack.size()];
    for (int i = result.length - 1; i >= 0; i--) {
        result[i] = stack.pop();
    }
    return result;
    }
}