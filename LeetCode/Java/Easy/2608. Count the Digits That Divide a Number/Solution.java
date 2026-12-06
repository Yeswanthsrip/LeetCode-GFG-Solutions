class Solution {
    public int countDigits(int num) {
        int la=0;
        int n=num;
        while(n>0){
            int x=n%10;
            n=n/10;
            if(num%x==0)
                la++;
        }
        return la;
    }
}