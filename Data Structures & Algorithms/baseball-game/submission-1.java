class Solution {
    public int calPoints(String[] operations) {
        Deque<Integer> stack = new ArrayDeque<>();
        int sum = 0;
        for(String s: operations){
            if(s.equals("+")){
                int a = stack.poll();
                int b = stack.poll();
                int c = a+b;
                stack.push(b);
                stack.push(a);
                stack.push(c);
                sum+=c;
            }else if(s.equals("D")){
                int x = stack.poll();
                stack.push(x);
                stack.push(2*x);
                sum+=2*x;
            }else if(s.equals("C")){
                sum-=stack.poll();
            }else{
                int i = Integer.parseInt(s);
                stack.push(i);
                sum+=i;
            }
        }
        return sum;
    }
}