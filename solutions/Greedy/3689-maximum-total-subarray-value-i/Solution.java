class Solution {
    public long maxTotalValue(int[] nums, int k) {
        // int a = nums.length;
        // int min = nums[0];
        // int max = nums[0];
        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;

        for(int num : nums){
            // if(num < min){
            //     min = num;
            // }
            // if(num > max){
            //     max = num;
            // }
            min = Math.min(min,num);
            max = Math.max(max,num);
        }
        long value= max-min;
        long ans = value * k;
        return ans;

    }
}