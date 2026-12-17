class Solution {
    public int differenceOfSum(int[] nums) {
        int x=0,y=0;
        for(int z:nums){
            x +=z;
            while(z!=0){
                int t=z%10;
                y +=t;
                z=z/10;
            }
        }
        int la=x-y;
        return la;
    }
}