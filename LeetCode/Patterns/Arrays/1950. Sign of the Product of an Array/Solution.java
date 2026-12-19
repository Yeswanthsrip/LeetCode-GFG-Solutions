class Solution {
    public int arraySign(int[] nums) {
        int la=0;
        for(int x:nums){
            if(x<0)
                la++;
            if(x==0)
                return 0;
        }
        return (la%2==0)?1:-1;
    }
}