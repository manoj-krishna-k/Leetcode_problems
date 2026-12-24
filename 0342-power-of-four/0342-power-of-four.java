class Solution {
    public boolean isPowerOfFour(int n) {
        int i=0;
        while(true){
            if(Math.pow(4,i)==n){
                return true;
            }
            if(Math.pow(4,i)>n)return false;
            i++;
        }
    }
}