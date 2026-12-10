class Solution {
    public int majorityElement(int[] nums) {
        // HashMap<Integer , Integer> c = new HashMap<>();
        // int m = nums.length / 2;
        // for(int num : nums) {
        //     int cu = c.getOrDefault(num , 0) + 1;
        //     c.put(num , cu);
        //     if(cu > m) {
        //         return num;
        //     }
        // }
        // return -1;
        int cnd = 0;
        int count = 0;
        for(int num : nums) {
            if(count == 0) {
                cnd = num;
                count = 1;
            } else if(cnd == num) {
                count++;
            } else {
                count--;
            }
        }
        return cnd;
    }
}