class Solution {
    public int countNumbersWithUniqueDigits(int n) {
        int count=0;
        if(n==0)return 1;
        return backtrack(n,new ArrayList<Integer>());
        //return count;

    }
    public int backtrack(int n,List<Integer>curr){
        if(curr.size()==n){
            
            return 1;
        }
        int count=1;
        for(int i=1;i<=9;i++){
            if(curr.contains(i))continue;
            
            curr.add(i);
            count+=backtrack(n,curr);
            curr.remove(curr.size()-1);
        }
        
            if( curr.size()!=0 && !curr.contains(0)){
            curr.add(0);
            count+=backtrack(n,curr);
            curr.remove(curr.size()-1);
            }

        return count;
    }
}