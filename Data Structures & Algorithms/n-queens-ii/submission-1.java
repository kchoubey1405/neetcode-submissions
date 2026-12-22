class Solution {
    int count = 0;
    public int totalNQueens(int n) {
        int[] leftRow = new int[n];
        int[] upperDiagonal = new int[2*n-1];
        int[] lowerDiagonal = new int[2*n-1];
        char[][] board = new char[n][n];
        for(int i=0;i<n;i++){
            Arrays.fill(board[i],'.');
        }
        solve(0,board,leftRow,upperDiagonal,lowerDiagonal,n);
        return count;
    }
    public void solve(int col,char[][] board,int[] leftRow,int[] upperDiagonal,int[] lowerDiagonal,int n){
        if(col==n){
            count++;
            return;
        }
        for(int row=0;row<n;row++){
            if(leftRow[row]==0 && upperDiagonal[n-1 + col-row]==0 && lowerDiagonal[row+col]==0){
                board[row][col]='Q';
                leftRow[row]=1;
                upperDiagonal[n-1 + col-row]=1;
                lowerDiagonal[row+col]=1;
                solve(col+1,board,leftRow,upperDiagonal,lowerDiagonal,n);
                board[row][col]='.';
                leftRow[row]=0;
                upperDiagonal[n-1 + col-row]=0;
                lowerDiagonal[row+col]=0;
            }
        }
    }
}