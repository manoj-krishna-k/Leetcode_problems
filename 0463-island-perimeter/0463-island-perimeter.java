class Solution {
    public int islandPerimeter(int[][] grid) {
        int m=grid.length;
        int n=grid[0].length;
        boolean[][] visited=new boolean[m][n];
        int[] dc={-1,1,0,0};
        int[] dr={0,0,-1,1};
        Queue<int[]>q=new ArrayDeque<>();
        int count=0;
        for(int i=0;i<m;i++)for(int j=0;j<n;j++){
            if(grid[i][j]==1){
                visited[i][j]=true;
                q.offer(new int[]{i,j});
                break;
            }
        }
        while(!q.isEmpty()){
            int[] temp=q.poll();
            int c=temp[0];
            int r=temp[1];
            for(int x=0;x<4;x++){
                int nc=c+dc[x];
                int nr=r+dr[x];
                if(nc>=0 && nr>=0 && nc<m && nr<n ){
                    
                    if(grid[nc][nr]==0){
                        count++;
                        
                    }else if(!visited[nc][nr]){
                        visited[nc][nr]=true;
                        q.offer(new int[]{nc,nr});
                    }
                }else{
                    count++;
                }
            }
        }
        return count;

    }
}