 class Solution {
    public int searchInsert(int[] nums, int target) {

        int low = 0;
        int high = nums.length - 1;

        while (low <= high) {

            int mid = low + (high - low) / 2;

            if (nums[mid] == target) {
                return mid;   // target found
            }
            else if (nums[mid] < target) {
                low = mid + 1;   // move right
            }
            else {
                high = mid - 1;  // move left
            }
        }

        // target not found → insertion position
        return low;
    }
}
