class Solution {
        List<List<String>> result = new ArrayList<>();
    public static boolean isSafe(char [][]board,int row,int col,int n){
        for(int i=0;i<col;i++){
            if(board[row][i]=='Q'){
                return false;
            }
        }
        for(int i=row,j=col;i>=0&&j>=0;i--,j--){
            if(board[i][j]=='Q'){
                return false;
            }
        }
        for(int i=row,j=col;i<n&&j>=0;i++,j--){
            if(board[i][j]=='Q')return false;
        }
        return true;
    }
    public void solve(char[][]board,int col,int n) {
        if(col==n){
            List<String>temp=new ArrayList<>();
            for(int i=0;i<n;i++){
                temp.add(new String(board[i]));
            }
            result.add(temp);
            return;
        }

        for(int row=0;row<n;row++){
            if(isSafe(board,row,col,n)){
                board[row][col]='Q';
                solve(board,col+1,n);
                board[row][col]='.';
            }

        }
    }
    public List<List<String>> solveNQueens(int n) {

        char[][] board = new char[n][n];

        for (int i = 0; i < n; i++) {
            Arrays.fill(board[i], '.');
        }

        solve(board, 0, n);

        return result;
    }
}
