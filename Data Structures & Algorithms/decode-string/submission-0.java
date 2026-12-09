class Solution {
    public String decodeString(String s) {
        Stack<Integer> countStack = new Stack<>();
        Stack<StringBuilder> stringStack = new Stack<>();
        StringBuilder currString= new StringBuilder();
        int num=0;
        for(char c:s.toCharArray()){
            if(c>= '0' && c<='9'){
                num = num*10 + (int)(c-'0');
            }else if(c=='['){
                countStack.push(num);
                num=0;
                stringStack.push(currString);
                currString = new StringBuilder();
            }else if(c==']'){
                int repeat = countStack.pop();
                StringBuilder temp = currString;
                currString = stringStack.pop();
                while(repeat-- >0){
                    currString.append(temp);
                }
            }else{
                currString.append(c);
            }
        }
        return currString.toString();
    }
}