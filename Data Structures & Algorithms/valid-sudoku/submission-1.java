class Solution {
    public boolean isValidSudoku(char[][] board) {
        int m = board.length;
        int n = board[0].length;
        boolean[][] row = new boolean[m][n];
        boolean[][] col = new boolean[m][n];
        boolean[][] box = new boolean[9][9];
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(board[i][j]=='.') continue;
                int r = (i/3)*3+(j/3);
                int num = board[i][j]-'0';
                num = num-1;
                if(row[num][i] || col[num][j] || box[num][r]) return false;
                row[num][i] = true;
                col[num][j] = true;
                box[num][r] = true;
            }
        }
        return true;
    }
}
