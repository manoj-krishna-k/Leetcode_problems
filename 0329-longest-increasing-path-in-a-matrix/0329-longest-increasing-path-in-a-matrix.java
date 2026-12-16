class Solution {
    public int dp[][];
    public int longestIncreasingPath(int[][] matrix) {
        int m=matrix.length;
        int n=matrix[0].length;
        dp=new int[m][n];
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                dp[i][j]=Integer.MIN_VALUE;
            }
        }
        boolean[][] visited=new boolean[m][n];
        int ans=0;
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                int max=dfs(matrix,i,j,visited);
                ans=Math.max(ans,max);
            }
        }
        return ans;
    }
    public int dfs(int[][] matrix,int i,int j,boolean[][] visited){
        int m=matrix.length;
        int n=matrix[0].length;
        if(i<0 || j<0 || i>=m || j>=n || visited[i][j])return 0;
        if(dp[i][j]!=Integer.MIN_VALUE)return dp[i][j];
        visited[i][j]=true;
        
        
        int a=0,b=0,c=0,d=0;
        if(i+1<m && matrix[i][j]<matrix[i+1][j])a=dfs(matrix,i+1,j,visited);
        if(i-1>=0 && matrix[i][j]<matrix[i-1][j])b=dfs(matrix,i-1,j,visited);
        if(j-1>=0 && matrix[i][j]<matrix[i][j-1])c=dfs(matrix,i,j-1,visited);
        if(j+1<n && matrix[i][j]<matrix[i][j+1])d=dfs(matrix,i,j+1,visited);
        
        visited[i][j]=false;
        int max=1+Math.max(Math.max(a,b),Math.max(c,d));
        dp[i][j]=max;
        return max;
    }
}