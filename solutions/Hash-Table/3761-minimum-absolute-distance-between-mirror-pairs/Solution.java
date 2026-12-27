import java.util.*;

class Solution {

    public int minMirrorPairDistance(int[] nums) {
        HashMap<Integer, Integer> map = new HashMap<>();
        int minDist = Integer.MAX_VALUE;

        for (int i = 0; i < nums.length; i++) {
              int rev = reverse(nums[i]);

            // check if current is someone's reverse
            if (map.containsKey(nums[i])) {
                int prevIndex = map.get(nums[i]);
                minDist = Math.min(minDist, i - prevIndex);
            }

            // store reverse
            // int rev = reverse(nums[i]);
            map.put(rev, i);
        }

        return minDist == Integer.MAX_VALUE ? -1 : minDist;
    }

    private int reverse(int x) {
        int rev = 0;
        while (x > 0) {
            rev = rev * 10 + (x % 10);
            x /= 10;
        }
        return rev;
    }
}