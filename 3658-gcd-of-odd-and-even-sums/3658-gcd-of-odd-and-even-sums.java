class Solution {
    public int gcdOfOddEvenSums(int n) {
        int oddsum=0;
        int evensum=0;

        for(int i=1;i<=n*2;i+=2){
            oddsum+=i;
            evensum+=i+1;

        }
        while(evensum!=0){
            int temp=evensum;
            evensum=oddsum%evensum;
            oddsum=temp;
        }
        return oddsum;
    }
}