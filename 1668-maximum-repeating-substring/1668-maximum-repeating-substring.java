class Solution {
    public int maxRepeating(String sequence, String word) {
        String temp=word;
        
        while(sequence.contains(temp)){
            
            temp+=word;
        }
        return temp.length()/word.length()-1;
    }
}