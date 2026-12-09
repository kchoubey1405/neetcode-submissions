class Solution {
    public String simplifyPath(String path) {
        Stack<String> stack = new Stack<>();
        String[] str = path.split("/+");
        for(String s:str){
            if(s.isEmpty() || s.equals(".")){
                continue;
            }else if(s.equals("..")){
                if(!stack.isEmpty()){
                    stack.pop();
                }
            }else{
                stack.push(s);
            }
        }
        StringBuilder sb = new StringBuilder();
        for(String s:stack){
            if(!s.isEmpty()){
                sb.append("/").append(s);
            }
        }
        return stack.size()==0?"/":sb.toString();
    }
}