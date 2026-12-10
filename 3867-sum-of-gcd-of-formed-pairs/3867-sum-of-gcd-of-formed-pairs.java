class Solution {
    public long gcd(long a,long b){
        while(b!=0){
        long temp=b;
        
        b=a%b;
        a=temp;
        }
        return a;
    }
    public long gcdSum(int[] nums) {
        int n=nums.length;
        long[] prefixGcd=new long[n];
        long[] maxx=new long[n];
        prefixGcd[0]=maxx[0]=nums[0];

        for(int i=1;i<n;i++){
            maxx[i]=Math.max(maxx[i-1],nums[i]);
            prefixGcd[i]=gcd(nums[i],maxx[i]);
        }

        Arrays.sort(prefixGcd);
        int i=0;
        int j=n-1;
        long sum=0;
        while(i<j){
            sum+=gcd(prefixGcd[i],prefixGcd[j]);
            i++;
            j--;
        }
        return sum;
    }
}