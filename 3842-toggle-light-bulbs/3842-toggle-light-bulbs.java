class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer>result=new ArrayList<>();
        for(int x:bulbs){
            if(result.contains(x)){
                result.remove(result.indexOf(x));
            }else{
                result.add(x);
            }
        }
        Collections.sort(result);
        return result;
    }
}