class Solution {
    public int longestSquareStreak(int[] nums) {

        HashSet<Long> hs = new HashSet<>();
        for (int num : nums) {
            hs.add((long)num);
        }

        int ans = 1;
        for (int num : nums) {

            long curr = num;
            int len = 1;

            while (hs.contains(curr * curr)) {
                curr = curr * curr;
                len++;
            }

            ans = Math.max(ans, len);
        }

        if (ans >= 2) return ans;
        return -1;
    }
}