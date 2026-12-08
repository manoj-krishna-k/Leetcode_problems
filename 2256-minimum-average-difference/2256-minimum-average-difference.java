class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n=nums.length;
        
        if(n==0 || n==1)return 0;
        long[] prefix=new long[n];
        prefix[0]=nums[0];

        for(int i=1;i<n;i++){
            prefix[i]=prefix[i-1]+nums[i];
        }
        long[] suffix=new long[n];
        suffix[n-1]=0;
        for(int i=n-2;i>=0;i--){
            suffix[i]=suffix[i+1]+nums[i+1];
            //System.out.print(suffix[i]+" ");
        }
        long res=Integer.MAX_VALUE;
        int index=0;
        for(int i=0;i<n;i++){
            long sum=0;
            if(n-1-i<=0)sum=(prefix[i]/(i+1));
            else{
                sum=Math.abs(prefix[i]/(i+1)-suffix[i]/(n-1-i));

                
            }
            //System.out.println(suffix[i]+" "+ prefix[i]+" "+sum);
           if(res>sum && i<=Integer.MAX_VALUE){
            res=sum;
            index=i;
           }
        }
        return index;

    }
}