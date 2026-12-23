class Solution {
    public void solve(char[][] board) {
        int m=board.length;
        int n=board[0].length;
        boolean visited[][]=new boolean[m][n];
        for(int i=0;i<m;i++){
            if(board[i][0]=='O')dfs(board,i,0,visited);
            if(board[i][n-1]=='O')dfs(board,i,n-1,visited);

        }
        for(int i=0;i<n;i++){
            if(board[0][i]=='O')dfs(board,0,i,visited);
            if(board[m-1][i]=='O')dfs(board,m-1,i,visited);
        }
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(board[i][j]=='O'&& !visited[i][j])board[i][j]='X';
            }
        }
        
    }
    public void dfs(char[][]board, int i, int j, boolean[][]visited){
        if(i<0 || i>=board.length || j<0 || j>=board[0].length || visited[i][j] || board[i][j]=='X')return;
        visited[i][j]=true;
        dfs(board,i+1,j,visited);
        dfs(board,i-1,j,visited);
        dfs(board,i,j-1,visited);
        dfs(board,i,j+1,visited);
    }
}