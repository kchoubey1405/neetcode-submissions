class Solution {
    Node root;
    public Solution() {
        root = new Node(false);
    }
    public void insert(String word) {
        Node node=root;
        for(char c:word.toCharArray()){
            if(node.links[c-'a']==null){
                node.links[c-'a'] = new Node(false);
            }
            node = node.links[c-'a'];
        }
        node.flag=true;
    }
    public List<String> findWords(char[][] board, String[] words) {
        for(String w:words){
            insert(w);
        }
        int r = board.length;
        int c = board[0].length;
        List<String> result = new ArrayList<>();
        boolean[][] visited = new boolean[r][c];
        for(int i=0;i<r;i++){
            for(int j=0;j<c;j++){
                dfs(board , i,j,root,"",visited,result);
            }
        }
        return result;
    }

    public void dfs(char[][] board, int r, int c, Node root, String word,boolean visited[][],List<String> result){
        if(r<0 || r>=board.length || c<0 || c>=board[0].length || root.links[board[r][c]-'a']==null || visited[r][c]) return;
        visited[r][c]=true;
        root  = root.links[board[r][c]-'a'];
        word+=board[r][c];
        if(root.flag && !result.contains(word)){ // we can use set to handle duplicate and avoid contains method call
            result.add(word);
        }
        dfs(board , r,c-1,root,word,visited,result);
        dfs(board , r,c+1,root,word,visited,result);
        dfs(board , r+1,c,root,word,visited,result);
        dfs(board , r-1,c,root,word,visited,result);
        visited[r][c]=false;
    }
}
class Node{
    Node[] links;
    boolean flag=false;
    Node(boolean flag){
        this.links = new Node[26];
        this.flag=flag;
    }
}
