class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer,Integer> map=new HashMap<Integer,Integer>();
        //HashMap<Integer,Integer> map2=new HashMap<Integer,Integer>();
         for(int i=0;i<nums.length;i++){
            map.put(nums[i],i);
        }

        for(int[] oper:operations){
            int i=map.get(oper[0]);
            nums[i]=oper[1];
            map.put(oper[1],i);
        }
       
        
        return nums;
        

    }
}