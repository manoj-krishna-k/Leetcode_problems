class Solution {
    public int minDeletion(String s, int k) {
        Map<Character,Integer>map=new HashMap<>();
        for(char c:s.toCharArray()){
            map.put(c,map.getOrDefault(c,0)+1);

        }
        ArrayList<Integer>list=new ArrayList<>(map.values());
        Collections.sort(list,Comparator.reverseOrder());
        int ans=list.stream().skip(k).mapToInt(x->x).sum();
        return ans;
    }
}