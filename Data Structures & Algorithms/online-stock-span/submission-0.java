class StockSpanner {
    Stack<List<Integer>> stack;
    List<Integer> list;

    public StockSpanner() {
        stack = new Stack<>();
    }
    
    public int next(int price) {
        list = new ArrayList<>();
        list.add(price);
        int count=1;
        while(!stack.isEmpty() && price>=stack.peek().get(0)){
            for(int i:stack.pop()){
                list.add(i);
                count++;
            }
        }
        stack.push(list);
        return count;
    }
}

/**
 * Your StockSpanner object will be instantiated and called as such:
 * StockSpanner obj = new StockSpanner();
 * int param_1 = obj.next(price);
 */