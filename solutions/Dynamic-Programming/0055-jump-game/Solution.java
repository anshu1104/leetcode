 class Solution {
    public boolean canJump(int[] nums) {

        int maxReach = 0;
        int a = nums.length;

        for (int i = 0; i < a; i++) {

            // agar current index tak pahunch hi nahi sakte
            if (i > maxReach) {
                return false;
            }

            // max reachable index update karo
            maxReach = Math.max(maxReach, i + nums[i]);

            // agar last index tak pahunch gaye
            if (maxReach >= a - 1) {
                return true;
            }
        }

        return true;
    }
}
