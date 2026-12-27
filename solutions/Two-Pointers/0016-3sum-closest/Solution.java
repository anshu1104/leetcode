 class Solution {
    public int threeSumClosest(int[] nums, int target) {

        Arrays.sort(nums);

        int closestSum = nums[0] + nums[1] + nums[2];

        for (int i = 0; i < nums.length - 2; i++) {

            int left = i + 1;
            int right = nums.length - 1;

            while (left < right) {

                int sum = nums[i] + nums[left] + nums[right];

                // agar current sum zyada close hai
                if (Math.abs(target - sum) < Math.abs(target - closestSum)) {
                    closestSum = sum;
                }

                if (sum == target) {
                    return sum; // perfect match
                }
                else if (sum < target) {
                    left++; // sum badhao
                }
                else {
                    right--; // sum ghatao
                }
            }
        }

        return closestSum;
    }
}
