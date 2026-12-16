class Solution {
    public int maximumWealth(int[][] accounts) {
        int la=0;
        for(int a[]:accounts){
            int t=0;
            for(int x:a){
                t +=x;
            }
            la=Math.max(la,t);
        }
        return la;
    }
}