class Solution {
    public int countKeyChanges(String s) {
        char ch[]=s.toCharArray();
        int la=0;
        for(int i=0;i<s.length()-1;i++){
            char x=Character.toLowerCase(ch[i]);
            char y=Character.toLowerCase(ch[i+1]);
            if(x!=y)
                la++;
        }
        return la;
    }
}