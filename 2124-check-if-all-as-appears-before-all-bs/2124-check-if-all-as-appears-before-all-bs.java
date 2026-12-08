class Solution {
    public boolean checkString(String s) {
        boolean yes=false;
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)=='b')yes=true;
            else if(yes && s.charAt(i)=='a')return false;
        }
        return true;
    }
}