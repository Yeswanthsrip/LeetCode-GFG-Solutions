class Solution {
    public int sumOfMultiples(int n) {
        int la=0;
        for(int i=1;i<=n;i++){
            if(i%3==0 || i%5==0 || i%7==0){
                la +=i;
            }
        }
        return la;
    }
}