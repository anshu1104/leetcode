class Solution {
    public boolean isGood(int[] nums) {
        Arrays.sort(nums);
       int a = nums.length-1;
       if(nums[a] != a || nums[a - 1] != a) {
            return false;
        }
        for(int i = 0; i < a-1 ; i++) {
            if(nums[i] != i + 1) {
                return false;
            }
        }
        return true;
    }
}