class Solution {
    public boolean judgeCircle(String moves) {
        int a=0,b=0;
        char ch[]=moves.toCharArray();
        for(char x:ch){
            if(x=='U')
                a++;
            else if(x=='D')
                a--;
            else if(x=='L')
                b++;
            else
                b--;
        }
        boolean la;
        if(a==0 && b==0)
            la=true;
        else
            la=false;
        return la;
    }
}