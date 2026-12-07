class Solution {
    public boolean exist(char[][] board, String word) {
        int pos=0;
        int m=board.length;
        int n=board[0].length;

        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(dfs(board,word,pos,new boolean[m][n],i,j))return true;
            }
        }
        return false;
    }
    public boolean dfs(char[][] board, String word, int pos,boolean[][] visited,int i,int j){
        if(pos==word.length())return true;
        if(i<0 || i>=board.length || j>=board[0].length|| j<0)return false;
        
        if(visited[i][j] || board[i][j]!=word.charAt(pos))return false;
        visited[i][j]=true;
        pos++;
        if(dfs(board,word,pos,visited,i-1,j)||dfs(board,word,pos,visited,i+1,j)||dfs(board,word,pos,visited,i,j-1)||dfs(board,word,pos,visited,i,j+1))return true;
        visited[i][j]=false;
        return false;

    }
}