class Solution {
    public boolean checkRecord(String s) {
        int abs=0;
        int i=0;
        while(i<s.length()){
            char c=s.charAt(i);
            if(c=='A')abs++;
            if(c=='L'){
                int count=1;
                while(i+1<s.length() && s.charAt(i+1)=='L'){
                    count++;
                    i++;
                }
                if(count>=3)return false;
                
            }
            i++;
        }
        return abs<2;
    }
}