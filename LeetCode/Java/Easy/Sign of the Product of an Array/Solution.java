class Solution {
    public int arraySign(int[] nums) {
        long la=1;
        for(int x:nums){
            la *=x;
            System.out.println(la);
        }
        System.out.println(la);
        return (la>0)?1:(la<0)?-1:0;
    }
}