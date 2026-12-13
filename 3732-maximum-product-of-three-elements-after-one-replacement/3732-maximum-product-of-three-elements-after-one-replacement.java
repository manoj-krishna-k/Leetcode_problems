class Solution {
    public long maxProduct(int[] nums) {
    long first=Integer.MIN_VALUE;
        long second=Integer.MIN_VALUE;
        for(int i=0;i<nums.length;i++){
            if(Math.abs((long)nums[i])>first){
                
                second=first;
                first=Math.abs((long)nums[i]);
            }else if(Math.abs((long)nums[i])>second){
                second=Math.abs((long)nums[i]);
            }
        }
        return (long)100000*first*second;

    }
}