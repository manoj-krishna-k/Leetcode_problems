class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int i=0;
        String temp="";

        while(i<words.length){
            temp+=words[i];
            if(temp.equals(s))return true;
            i++;
        }
        return false;
    }
}