class Solution {
    public int minElement(int[] nums) {
        HashSet<Integer> set = new HashSet<>();

        for (int i = 0; i < nums.length; i++) {
            int num = nums[i];
            int sum = 0;

            while (num > 0) {
                sum += num % 10;
                num /= 10;
            }

            set.add(sum);
        }

        int min = Integer.MAX_VALUE;

        for (int val : set) {
            min = Math.min(min, val);
        }

        return min;
    }
}