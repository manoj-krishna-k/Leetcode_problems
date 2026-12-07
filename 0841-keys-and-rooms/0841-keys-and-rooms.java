class Solution {
    public boolean canVisitAllRooms(List<List<Integer>> rooms) {
        int n=rooms.size();
        boolean visited[]=new boolean[n];
        dfs(rooms,0,visited);
        for(int i=0;i<n;i++){
            if(!visited[i])return false;
        }
        return true;
    }
    public void dfs(List<List<Integer>> rooms, int i, boolean[]visited){
        if(i<0 || i>=rooms.size())return;
        
        visited[i]=true;
        if(rooms.get(i).size()==0)return;
        for(int j=0;j<rooms.get(i).size();j++){
            if(!visited[rooms.get(i).get(j)]){
                dfs(rooms,rooms.get(i).get(j),visited);
            }

        }

    }
}
