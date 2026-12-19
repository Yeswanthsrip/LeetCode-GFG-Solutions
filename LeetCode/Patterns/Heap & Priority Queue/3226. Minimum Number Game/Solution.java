class Solution {
    public int[] numberGame(int[] nums) {
        Arrays.sort(nums);
        int la[]=new int[nums.length];
        for(int i=0;i<nums.length;i=i+2){
            la[i]=nums[i+1];
            la[i+1]=nums[i];
        }
        return la;
    }
}