class Solution {
    public long extremumRatioSum(int[] nums) {
        
        long totalCount = nums.length;

        int count = 1;

        for(int i = 1; i < nums.length; i++){
            if(nums[i - 1] == nums[i]) totalCount += count++;
            else count = 1;
        }

        return totalCount;
    }
}