class Solution {
    public int largestInteger(int[] nums, int k) {

        int a = nums.length;

        HashMap<Integer, Integer> ans = new HashMap<>();

        for (int i = 0; i <= a - k; i++) {

            HashSet<Integer> set = new HashSet<>();

            for (int j = i; j < i + k; j++) {
                set.add(nums[j]);
            }

            for (int num : set) {
                ans.put(num, ans.getOrDefault(num, 0) + 1);
            }
        }

        int max = -1;

        for (Map.Entry<Integer, Integer> entry : ans.entrySet()) {
            if (entry.getValue() == 1) {
                max = Math.max(max, entry.getKey());
            }
        }

        return max;
    }
}