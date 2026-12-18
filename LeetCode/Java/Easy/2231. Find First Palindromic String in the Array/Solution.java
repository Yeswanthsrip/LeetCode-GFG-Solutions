class Solution {
    public String firstPalindrome(String[] words) {
        for(String x:words){
            if(isPalindrome(x)){
                return x;
            }
        }
        return "";
    }
    boolean isPalindrome(String s){
        char ch[]=s.toCharArray();
        int i=0,j=ch.length-1;
        while(i<j){
            if(ch[i]!=ch[j])
                return false;
            i++;
            j--;
        }
        return true;
    }
}