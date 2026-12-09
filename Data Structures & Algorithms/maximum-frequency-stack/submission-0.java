class FreqStack {
    Map<Integer,Stack<Integer>> freqStack;
    Map<Integer,Integer> map;
    int maxFreq;
    public FreqStack() {
        freqStack = new HashMap<>();
        map = new HashMap<>();
        maxFreq = 0;
    }
    
    public void push(int val) {
        int freq = map.getOrDefault(val,0)+1;
        map.put(val,map.getOrDefault(val,0)+1);
        maxFreq = Math.max(maxFreq , freq);
        freqStack.computeIfAbsent(freq, f->new Stack<>()).push(val);
    }
    
    public int pop() {
        Stack<Integer> s = freqStack.get(maxFreq);
        int top = s.pop();
        if(s.isEmpty()) maxFreq--;
        map.put(top , map.get(top)-1);
        return top;
    }
}

/**
 * Your FreqStack object will be instantiated and called as such:
 * FreqStack obj = new FreqStack();
 * obj.push(val);
 * int param_2 = obj.pop();
 */