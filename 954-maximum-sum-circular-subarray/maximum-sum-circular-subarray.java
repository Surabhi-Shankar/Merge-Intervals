class Solution {
    public int maxSubarraySumCircular(int[] nums) {
        int totalsum = 0;
        int cm = 0 , maxs = nums[0] , cmin = 0 , mins = nums[0];
        for(int num : nums) {
            cm = Math.max(num , cm + num);
            maxs = Math.max(cm , maxs);
            cmin = Math.min(num , cmin + num);
            mins = Math.min(cmin , mins);
            totalsum += num;
        }
        if(maxs < 0) {
            return maxs;
        }
        return Math.max(maxs , totalsum - mins);
    }
}