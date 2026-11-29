class Solution {
    public void recursive(List<Integer> asteroids,int i){
        if(asteroids.size()==0){
            asteroids.add(i);
            return;
        }
        int j=asteroids.get(asteroids.size()-1);
        if(i<0 && j>0){
            
            if(Math.abs(i)>Math.abs(j)){
                asteroids.remove(asteroids.size()-1);
                recursive(asteroids,i);
            }else if(Math.abs(i)<Math.abs(j)){
                return;
            }
            else{
                asteroids.remove(asteroids.size()-1);
                return;
            }
        }
        else{
            asteroids.add(i);

        }
    }
    public int[] asteroidCollision(int[] asteroids) {
        List<Integer>list=new ArrayList<>();
        for(int i:asteroids){
            recursive(list,i);
        }
        
        int[] res=new int[list.size()];
        for(int i=0;i<list.size();i++)res[i]=list.get(i);
        return res;
    }
}