class Solution {
    public int firstUniqueEven(int[] nums) {
        HashMap<Integer, Integer> ans = new HashMap<>();
        for (int num : nums) {
            ans.put(num, ans.getOrDefault(num, 0) + 1);
        }
        for (int num : nums) {
            if (num % 2 == 0 && ans.get(num) == 1) {
                return num;
            }
        }

        return -1;
    }
}