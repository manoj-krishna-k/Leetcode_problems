class Solution {
    public String removeStars(String s) {
        List<Character> list= new ArrayList<>();
        for(char c:s.toCharArray()){
            if(c=='*'){
                list.remove(list.size()-1);
            }else{
                list.add(c);
            }

        }
        String res="";
        for(char c:list){
            res+=c;
        }
        return res;
    }
}