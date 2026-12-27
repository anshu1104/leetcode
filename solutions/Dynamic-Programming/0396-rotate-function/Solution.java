class Solution {
    public int maxRotateFunction(int[] nums) {
        int n = nums.length;

        int totalSum = 0;
        int curr = 0;

        // Step 1: find total sum and F(0)
        for (int i = 0; i < n; i++) {
            totalSum += nums[i];
            curr += i * nums[i];
        }

        int max = curr;

        // Step 2: simulate rotation effect
        for (int i = n - 1; i > 0; i--) {
            curr = curr + totalSum - n * nums[i];
            max = Math.max(max, curr);
        }

        return max;
    }
}