class Solution {
    public int xorOperation(int n, int start) {
        int a[]=new int[n];
        for(int i=0;i<n;i++){
            a[i]=start+2*i;
        }
        int la=0;
        for(int x:a){
            la ^=x;
        }
        return la;
    }
}