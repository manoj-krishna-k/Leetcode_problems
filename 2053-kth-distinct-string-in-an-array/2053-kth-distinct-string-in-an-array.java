class Solution {
    public String kthDistinct(String[] arr, int k) {
        List<String>list=new ArrayList<>();
        List<String>dup=new ArrayList<>();

        for(String s:arr){
            if(dup.contains(s)){
                if(list.contains(s))list.remove(list.indexOf(s));
            }else{
                list.add(s);
                dup.add(s);
            }
        }
        if(k>list.size())return "";
        return list.get(k-1);
    }
}