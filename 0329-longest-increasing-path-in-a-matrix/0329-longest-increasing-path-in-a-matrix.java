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
                int max=dfs(matrix,i,j,visited,0);
                ans=Math.max(ans,max);
            }
        }
        return ans;
    }
    public int dfs(int[][] matrix,int i,int j,boolean[][] visited,int count){
        int m=matrix.length;
        int n=matrix[0].length;
        if(i<0 || j<0 || i>=m || j>=n || visited[i][j])return count;
        if(dp[i][j]!=Integer.MIN_VALUE)return count+dp[i][j];
        visited[i][j]=true;
        
        
        int a=count+1,b=count+1,c=count+1,d=count+1;
        if(i+1<m && matrix[i][j]<matrix[i+1][j])a=dfs(matrix,i+1,j,visited,count+1);
        if(i-1>=0 && matrix[i][j]<matrix[i-1][j])b=dfs(matrix,i-1,j,visited,count+1);
        if(j-1>=0 && matrix[i][j]<matrix[i][j-1])c=dfs(matrix,i,j-1,visited,count+1);
        if(j+1<n && matrix[i][j]<matrix[i][j+1])d=dfs(matrix,i,j+1,visited,count+1);
        
        visited[i][j]=false;
        int max=Math.max(Math.max(a,b),Math.max(c,d));
        dp[i][j]=max-count;
        return max;
    }
}