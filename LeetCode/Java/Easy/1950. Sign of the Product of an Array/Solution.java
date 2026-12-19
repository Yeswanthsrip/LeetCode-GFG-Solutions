class Solution {
    public int arraySign(int[] nums) {
        int la=1;
        for(int x:nums){
            la *=x;
        }
        return (la>0)?1:(la<0)?-1:0;
    }
}