class MinStack {
    long min = Long.MAX_VALUE;
    Stack<Long> stack;

    public MinStack() {
        stack = new Stack<>();
    }
    
    public void push(int val) {
        if(stack.isEmpty()){
            stack.push((long)val);
            min = val;
            return;
        }
        if(val<min){
            long newVal = 2L*val - min;
            min =  val;
            stack.push((long)newVal);
        }else{
            stack.push((long)val);
        }
    }
    
    public void pop() {
        long val = stack.pop();
        if(val<min){
            min = 2*min - val;
        }
    }
    
    public int top() {
        long val = stack.peek();
        if(val<min){
            return (int)min;
        }
        return (int)val;
    }
    
    public int getMin() {
        return (int)min;
    }
}
