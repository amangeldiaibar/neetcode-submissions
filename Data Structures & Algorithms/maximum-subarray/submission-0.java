class Solution {
    public int maxSubArray(int[] nums) {
        int generalMax = nums[0];
        int currentMax = nums[0];
        for(int i =1;i<nums.length;i++){
            currentMax = Math.max(nums[i],nums[i]+currentMax);
            generalMax = Math.max(generalMax,currentMax);
             // [2,4] -5
        }
        return generalMax;
    }
}
