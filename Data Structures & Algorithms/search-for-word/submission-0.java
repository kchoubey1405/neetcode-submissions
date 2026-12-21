class Solution {
    public boolean exist(char[][] board, String word) {
        int[] r = {0,0,-1,1};
        int[] c = {-1,1,0,0};
        boolean visited[][] = new boolean[board.length][board[0].length];
        for(int i=0;i<board.length;i++){
            for(int j=0;j<board[0].length;j++){
                if(board[i][j]==word.charAt(0)){
                    if(exist(board,word,i,j,r,c,0,visited)){
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public boolean exist(char[][] board, String word , int i , int j , int r[] , int[] c,int ind,boolean visited[][]) {
        if(ind==word.length()) return true;
        if(i>=board.length || i<0 || j<0 || j>=board[0].length || visited[i][j] || board[i][j]!=word.charAt(ind)) return false;
        visited[i][j] = true;
        for(int x=0;x<4;x++){
            int row = r[x]+i;
            int col = c[x]+j;
            if(exist(board,word,row,col,r,c,ind+1,visited)){
                visited[i][j] = false;
                return true;
            }
        }
        visited[i][j] = false;
        return false;
    }
}
