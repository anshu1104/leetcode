class Solution {
    List<List<Integer>> ans = new ArrayList<>();

    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums);
        BT(nums, new ArrayList<>(), 0);
        return ans;
    }

    void BT(int[] nums, List<Integer> temp, int start) {
        ans.add(new ArrayList<>(temp));

        for (int i = start; i < nums.length; i++) {
            if (i > start && nums[i] == nums[i - 1]) {
                continue;
            }

            temp.add(nums[i]);
            BT(nums, temp, i + 1);
            temp.remove(temp.size() - 1);
        }
    }
}