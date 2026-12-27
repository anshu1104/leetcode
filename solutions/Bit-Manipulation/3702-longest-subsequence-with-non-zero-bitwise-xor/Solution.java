class Solution {
    public int longestSubsequence(int[] nums) {
        int b = nums.length;
        boolean allZero = true;

        for (int i = 0; i < nums.length; i++) {
            if (nums[i] != 0) {
                allZero = false;
                break;
            }
        }
        if (allZero) return 0;
        
        if (check(nums))
            return b - 1;
        else {
            return b;
        }
        

    }

    private boolean check(int[] nums) {
        boolean checks = false;
        int a = nums.length;
        int temp = 0;
        temp = nums[0];
        for (int i = 1; i < a; i++) {
            temp = temp ^ nums[i];
        }
        if (temp == 0) {
            checks = true;
        }
        return checks;
    }

}