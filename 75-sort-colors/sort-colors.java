class Solution {
    public void sortColors(int[] nums) {
        int s = 0 , e = nums.length - 1 , m = 0;
        while(m <= e) {
            if(nums[m] == 0) {
                int t = nums[m];
                nums[m] = nums[s];
                nums[s] = t;
                s++;
                m++;
            } else if(nums[m] == 1) {
                m++;
            } else {
                int t = nums[e];
                nums[e] = nums[m];
                nums[m] = t;
                e--;
            }
        }
    }
}