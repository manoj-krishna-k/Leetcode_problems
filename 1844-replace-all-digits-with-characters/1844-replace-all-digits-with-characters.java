class Solution {
    public String replaceDigits(String s) {
        String res="";
        for(char c:s.toCharArray()){
            if(Character.isLetter(c)){
                res+=c;
            }
            else{
                char ch=res.charAt(res.length()-1);
                int x=Integer.parseInt(c+"");
            res+=((char)(x+(ch)));

            }
        }
        return res;
    }
}